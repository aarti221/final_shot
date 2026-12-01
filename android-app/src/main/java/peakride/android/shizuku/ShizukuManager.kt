package peakride.android.shizuku

import android.content.ComponentName
import android.content.Context
import android.content.ServiceConnection
import android.content.pm.PackageManager
import android.os.Build
import android.os.IBinder
import peakride.android.shell.IPeakShell
import peakride.android.shell.PeakShellService
import peakride.core.entitlement.CapabilityState
import rikka.shizuku.Shizuku

/** Result of a real shell process executed with Shizuku (shell/root) identity. */
data class ShellResult(val exitCode: Int, val stdout: String, val stderr: String) {
    val ok: Boolean get() = exitCode == 0
    val output: String get() = if (stdout.isNotBlank()) stdout else stderr
}

/**
 * Optional Shizuku backend. Everything here is capability-checked and fails closed:
 * if Shizuku is missing, denied or dead, every operation reports unavailable.
 * Shell commands run in Shizuku's user service process, never in the app process.
 */
object ShizukuManager {
    const val REQUEST_CODE = 1001

    private var appContext: Context? = null
    private var shellBinder: IBinder? = null

    private val shellConnection = object : ServiceConnection {
        override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
            shellBinder = service
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            shellBinder = null
        }
    }

    @Volatile
    var isAvailable: Boolean = false
        private set

    /** UID 0 means Shizuku runs as root; UID 2000 means shell/adb. */
    @Volatile
    var isRoot: Boolean = false
        private set

    /** Capability matrix built only after a verified Shizuku connection. */
    val capabilityMatrix = mutableMapOf<String, CapabilityState>()

    fun init(context: Context) {
        appContext = context.applicationContext
    }

    /** Verify binder and permission, then bind the shell user service. */
    fun verifyService(): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.N || Shizuku.isPreV11() || appContext == null) {
            reset()
            return false
        }
        return try {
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
                // Shell can write global/secure settings; kernel-level knobs are root-only.
                capabilityMatrix["settings.write"] =
                    if (isRoot) CapabilityState.SUPPORTED else CapabilityState.LIMITED
                capabilityMatrix["cpu.governor"] =
                    if (isRoot) CapabilityState.SUPPORTED else CapabilityState.REQUIRES_ROOT
                capabilityMatrix["gpu.clock"] =
                    if (isRoot) CapabilityState.SUPPORTED else CapabilityState.REQUIRES_ROOT
                capabilityMatrix["thermal.control"] =
                    if (isRoot) CapabilityState.SUPPORTED else CapabilityState.REQUIRES_ROOT
                bindShell()
            } else {
                capabilityMatrix["shizuku"] = CapabilityState.UNAVAILABLE
            }
            isAvailable
        } catch (t: Throwable) {
            reset()
            false
        }
    }

    fun requestPermission() {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N && !Shizuku.isPreV11()) {
                Shizuku.requestPermission(REQUEST_CODE)
            }
        } catch (t: Throwable) {
            // Shizuku not installed; remain unavailable.
        }
    }

    /** True only when the shell user service is connected and alive. */
    val shellReady: Boolean
        get() = shellBinder?.isBinderAlive == true

    /** Execute a command through the Shizuku user service. Null when unavailable. */
    fun run(command: String): ShellResult? {
        val binder = shellBinder
        if (!isAvailable || binder == null || !binder.isBinderAlive) return null
        return try {
            val raw = IPeakShell.Stub.asInterface(binder).exec(command)
            val parts = raw.split(PeakShellService.SEP, limit = 3)
            ShellResult(
                parts[0].toIntOrNull() ?: -1,
                parts.getOrNull(1) ?: "",
                parts.getOrNull(2) ?: ""
            )
        } catch (t: Throwable) {
            null
        }
    }

    private fun bindShell() {
        val ctx = appContext ?: return
        if (shellReady) return
        try {
            val args = Shizuku.UserServiceArgs(
                ComponentName(ctx.packageName, PeakShellService::class.java.name)
            ).daemon(false).tag("peakride-shell").version(1)
            Shizuku.bindUserService(args, shellConnection)
        } catch (t: Throwable) {
            shellBinder = null
        }
    }

    private fun reset() {
        isAvailable = false
        isRoot = false
        shellBinder = null
        capabilityMatrix.clear()
        capabilityMatrix["shizuku"] = CapabilityState.UNAVAILABLE
    }
}
