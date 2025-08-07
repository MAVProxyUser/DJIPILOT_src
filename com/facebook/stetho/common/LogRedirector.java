package com.facebook.stetho.common;

import android.util.Log;

public class LogRedirector {
    public interface Logger {
        boolean isLoggable(String arg1, int arg2);

        void log(int arg1, String arg2, String arg3);
    }

    private static volatile Logger sLogger;

    public static void d(String s, String s1) {
    }

    public static void d(String s, String s1, Throwable throwable0) {
    }

    public static void e(String s, String s1) {
    }

    public static void e(String s, String s1, Throwable throwable0) {
    }

    private static String formatThrowable(Throwable throwable0) {
    }

    public static void i(String s, String s1) {
    }

    public static void i(String s, String s1, Throwable throwable0) {
    }

    public static boolean isLoggable(String s, int v) {
    }

    private static void log(int v, String s, String s1) {
        Logger logRedirector$Logger0 = LogRedirector.sLogger;
        if(logRedirector$Logger0 != null) {
            logRedirector$Logger0.log(v, s, s1);
            return;
        }
        Log.println(v, s, s1);
    }

    public static void setLogger(Logger logRedirector$Logger0) {
    }

    public static void v(String s, String s1) {
    }

    public static void v(String s, String s1, Throwable throwable0) {
    }

    public static void w(String s, String s1) {
    }

    public static void w(String s, String s1, Throwable throwable0) {
        LogRedirector.w(s, s1 + "\n" + LogRedirector.formatThrowable(throwable0));
    }
}

