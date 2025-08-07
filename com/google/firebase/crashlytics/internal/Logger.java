package com.google.firebase.crashlytics.internal;

public class Logger {
    static final Logger DEFAULT_LOGGER;
    public static final String TAG;
    private int logLevel;
    private final String tag;

    static {
    }

    public Logger(String s) {
    }

    private boolean canLog(int v) {
    }

    public void d(String s) {
    }

    public void d(String s, Throwable throwable0) {
    }

    public void e(String s) {
    }

    public void e(String s, Throwable throwable0) {
    }

    public static Logger getLogger() {
    }

    public void i(String s) {
    }

    public void i(String s, Throwable throwable0) {
    }

    public void log(int v, String s) {
        this.log(v, s, false);
    }

    public void log(int v, String s, boolean z) {
    }

    public void v(String s) {
    }

    public void v(String s, Throwable throwable0) {
    }

    public void w(String s) {
        this.w(s, null);
    }

    public void w(String s, Throwable throwable0) {
    }
}

