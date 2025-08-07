package com.google.android.datatransport.runtime.logging;

import android.util.Log;

public final class Logging {
    public static void d(String s, String s1) {
    }

    public static void d(String s, String s1, Object object0) {
        Log.d(("TransportRuntime." + s), String.format(s1, object0));
    }

    public static void d(String s, String s1, Object object0, Object object1) {
        Log.d(("TransportRuntime." + s), String.format(s1, object0, object1));
    }

    public static void d(String s, String s1, Object[] arr_object) {
    }

    public static void e(String s, String s1, Throwable throwable0) {
    }

    private static String getTag(String s) {
    }

    public static void i(String s, String s1) {
    }

    public static void w(String s, String s1, Object object0) {
    }
}

