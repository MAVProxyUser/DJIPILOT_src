package com.google.android.datatransport.runtime;

import java.util.concurrent.Executor;

class SafeLoggingExecutor implements Executor {
    static class SafeLoggingRunnable implements Runnable {
        private final Runnable delegate;

        SafeLoggingRunnable(Runnable runnable0) {
        }

        @Override
        public void run() {
        }
    }

    private final Executor delegate;

    SafeLoggingExecutor(Executor executor0) {
    }

    @Override
    public void execute(Runnable runnable0) {
    }
}

