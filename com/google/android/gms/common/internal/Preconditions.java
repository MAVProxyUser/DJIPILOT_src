package com.google.android.gms.common.internal;

import android.os.Handler;
import android.os.Looper;

public final class Preconditions {
    public static void checkArgument(boolean z) {
    }

    public static void checkArgument(boolean z, Object object0) {
    }

    public static void checkArgument(boolean z, String s, Object[] arr_object) {
    }

    public static void checkHandlerThread(Handler handler0) {
    }

    public static void checkHandlerThread(Handler handler0, String s) {
        if(Looper.myLooper() == handler0.getLooper()) {
            return;
        }
        throw new IllegalStateException(s);
    }

    public static void checkMainThread(String s) {
    }

    public static String checkNotEmpty(String s) {
    }

    public static String checkNotEmpty(String s, Object object0) {
    }

    public static void checkNotMainThread() {
    }

    public static void checkNotMainThread(String s) {
    }

    public static Object checkNotNull(Object object0) {
    }

    public static Object checkNotNull(Object object0, Object object1) {
    }

    public static int checkNotZero(int v) {
    }

    public static int checkNotZero(int v, Object object0) {
    }

    public static long checkNotZero(long v) {
        if(v != 0L) {
            return v;
        }
        throw new IllegalArgumentException("Given Long is zero");
    }

    public static long checkNotZero(long v, Object object0) {
    }

    public static void checkState(boolean z) {
    }

    public static void checkState(boolean z, Object object0) {
        if(z) {
            return;
        }
        throw new IllegalStateException(String.valueOf(object0));
    }

    public static void checkState(boolean z, String s, Object[] arr_object) {
    }
}

