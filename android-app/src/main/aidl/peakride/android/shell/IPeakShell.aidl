package peakride.android.shell;

/**
 * Shell execution inside Shizuku's user service process.
 * Runs with shell (UID 2000) or root identity, never with the app's identity.
 */
interface IPeakShell {
    /** Returns "exitCode\u0000stdout\u0000stderr". */
    String exec(String command);
}
