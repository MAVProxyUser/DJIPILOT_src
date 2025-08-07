package com.facebook.stetho.dumpapp.plugins;

import com.facebook.stetho.common.ExceptionUtil;
import com.facebook.stetho.dumpapp.DumpException;
import com.facebook.stetho.dumpapp.DumperContext;
import com.facebook.stetho.dumpapp.DumperPlugin;
import java.io.PrintStream;
import java.lang.reflect.Constructor;
import java.util.Iterator;

public class CrashDumperPlugin implements DumperPlugin {
    static class ThrowRunnable implements Runnable {
        private final Throwable mThrowable;

        public ThrowRunnable(Throwable throwable0) {
        }

        @Override
        public void run() {
            ExceptionUtil.sneakyThrow(this.mThrowable);
        }
    }

    private static final String NAME;
    private static final String OPTION_EXIT_DEFAULT;
    private static final String OPTION_KILL_DEFAULT;
    private static final String OPTION_THROW_DEFAULT;

    private void doKill(DumperContext dumperContext0, Iterator iterator0) throws DumpException {
    }

    private void doSystemExit(Iterator iterator0) {
    }

    private void doUncaughtException(Iterator iterator0) throws DumpException {
    }

    private void doUsage(PrintStream printStream0) {
        printStream0.println("Usage: dumpapp crash <command> [command-options]");
        printStream0.println("Usage: dumpapp crash throw");
        printStream0.println("       dumpapp crash kill");
        printStream0.println("       dumpapp crash exit");
        printStream0.println();
        printStream0.println("dumpapp crash throw: Throw an uncaught exception (simulates a program crash)");
        printStream0.println("    <Throwable>: Throwable class to use (default: java.lang.Error)");
        printStream0.println();
        printStream0.println("dumpapp crash kill: Send a signal to this process (simulates the low memory killer)");
        printStream0.println("    <SIGNAL>: Either signal name or number to send (default: 9)");
        printStream0.println("              See `adb shell kill -l` for more information");
        printStream0.println();
        printStream0.println("dumpapp crash exit: Invoke System.exit (simulates an abnormal Android exit strategy)");
        printStream0.println("    <code>: Exit code (default: 0)");
    }

    @Override  // com.facebook.stetho.dumpapp.DumperPlugin
    public void dump(DumperContext dumperContext0) throws DumpException {
    }

    @Override  // com.facebook.stetho.dumpapp.DumperPlugin
    public String getName() {
    }

    private static Constructor tryGetDeclaredConstructor(Class class0, Class[] arr_class) {
    }
}

