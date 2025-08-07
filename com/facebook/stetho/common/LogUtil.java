package com.facebook.stetho.common;

public class LogUtil {
    private static final String TAG;

    public static void d(String s) {
    }

    public static void d(String s, Object[] arr_object) {
    }

    public static void d(Throwable throwable0, String s) {
    }

    public static void d(Throwable throwable0, String s, Object[] arr_object) {
    }

    public static void e(String s) {
    }

    public static void e(String s, Object[] arr_object) {
    }

    public static void e(Throwable throwable0, String s) {
    }

    public static void e(Throwable throwable0, String s, Object[] arr_object) {
        LogUtil.e(throwable0, LogUtil.format(s, arr_object));
    }

    private static String format(String s, Object[] arr_object) {
    }

    public static void i(String s) {
        if(LogUtil.isLoggable(4)) {
            LogRedirector.i("stetho", s);
        }
    }

    public static void i(String s, Object[] arr_object) {
    }

    public static void i(Throwable throwable0, String s) {
    }

    public static void i(Throwable throwable0, String s, Object[] arr_object) {
    }

    public static boolean isLoggable(int v) {
    }

    public static void v(String s) {
    }

    public static void v(String s, Object[] arr_object) {
    }

    public static void v(Throwable throwable0, String s) {
    }

    public static void v(Throwable throwable0, String s, Object[] arr_object) {
    }

    public static void w(String s) {
    }

    public static void w(String s, Object[] arr_object) {
    }

    public static void w(Throwable throwable0, String s) {
    }

    public static void w(Throwable throwable0, String s, Object[] arr_object) {
    }
}

