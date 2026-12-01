package peakride.android.shizuku

import android.content.pm.PackageManager
import android.os.Build
import peakride.core.entitlement.CapabilityState
import rikka.shizuku.Shizuku
import java.util.concurrent.TimeUnit

/** Result of a real shell process executed with Shizuku (shell/root) identity. */
data class ShellResult(val exitCode: Int, val stdout: String, val stderr: String) {
    val ok: Boolean get() = exitCode == 0
    val output: String get() = if (stdout.isNotBlank()) stdout else stderr
}

/**
 * Optional Shizuku backend. Everything here is capability-checked and fails closed:
 * if Shizuku is missing, denied or dead, every operation reports unavailable.
 */
object ShizukuManager {
    const val REQUEST_CODE = 1001

    @Volatile
    var isAvailable: Boolean = false
        private set

    /** UID 0 means Shizuku is running as root; UID 2000 means shell/adb. */
    @Volatile
    var isRoot: Boolean = false
        private set

    /** Capability matrix built only after a verified Shizuku connection. */
    val capabilityMatrix = mutableMapOf<String, CapabilityState>()

    /** Verify the binder and permission. Never assumes success. */
    fun verifyService(): Boolean = try {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N || Shizuku.isPreV11()) {
            reset()
            return false
        }
        val granted = Shizuku.checkSelfPermission() == PackageManager.PERMISSION_GRANTED
        val binderAlive = try { Shizuku.getBinder() != null } catch (t: Throwable) { false }
        isAvailable = granted && binderAlive
        isRoot = isAvailable && Shizuku.getUid() == 0

        capabilityMatrix.clear()
        if (isAvailable) {
            capabilityMatrix["shizuku"] = CapabilityState.SUPPORTED
            capabilityMatrix["shell.command"] = CapabilityState.SUPPORTED
            capabilityMatrix["dumpsys"] = CapabilityState.SUPPORTED
            capabilityMatrix["settings.read"] = CapabilityState.SUPPORTED
            // Shell may write secure/global settings; governor and kernel writes are root-only.
            capabilityMatrix["settings.write"] =
                if (isRoot) CapabilityState.SUPPORTED else CapabilityState.LIMITED
            capabilityMatrix["cpu.governor"] =
                if (isRoot) CapabilityState.SUPPORTED else CapabilityState.REQUIRES_ROOT
            capabilityMatrix["gpu.clock"] =
                if (isRoot) CapabilityState.SUPPORTED else CapabilityState.REQUIRES_ROOT
            capabilityMatrix["thermal.control"] =
                if (isRoot) CapabilityState.SUPPORTED else CapabilityState.REQUIRES_ROOT
        } else {
            capabilityMatrix["shizuku"] = CapabilityState.UNAVAILABLE
        }
        isAvailable
    } catch (t: Throwable) {
        reset()
        false
    }

    fun requestPermission() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N && !Shizuku.isPreV11()) {
                Shizuku.requestPermission(REQUEST_CODE)
            }
        } catch (t: Throwable) {
            // Shizuku is not installed; stay unavailable.
        }
    }

    /** Execute a command as shell (or root when available). Returns null when unavailable. */
    fun run(command: String, timeoutMs: Long = 5000L): ShellResult? {
        if (!isAvailable) return null
        return try {
            val process = Shizuku.newProcess(arrayOf("sh", "-c", command), null, null)
            val exited = process.waitFor(timeoutMs, TimeUnit.MILLISECONDS)
            if (!exited) {
                process.destroyForcibly()
                return ShellResult(-1, "", "Command timed out")
            }
            val stdout = process.inputStream.bufferedReader().use { it.readText() }
            val stderr = process.errorStream.bufferedReader().use { it.readText() }
            ShellResult(process.exitValue(), stdout, stderr)
        } catch (t: Throwable) {
            null
        }
    }

    private fun reset() {
        isAvailable = false
        isRoot = false
        capabilityMatrix.clear()
        capabilityMatrix["shizuku"] = CapabilityState.UNAVAILABLE
    }
}
