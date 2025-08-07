package org.greenrobot.greendao;

import android.util.Log;

public class DaoLog {
    public static final int ASSERT;
    public static final int DEBUG;
    public static final int ERROR;
    public static final int INFO;
    private static final String TAG;
    public static final int VERBOSE;
    public static final int WARN;

    public static int d(String s) {
        return Log.d("greenDAO", s);
    }

    public static int d(String s, Throwable throwable0) {
        return Log.d("greenDAO", s, throwable0);
    }

    public static int e(String s) {
    }

    public static int e(String s, Throwable throwable0) {
    }

    public static String getStackTraceString(Throwable throwable0) {
    }

    public static int i(String s) {
    }

    public static int i(String s, Throwable throwable0) {
        return Log.i("greenDAO", s, throwable0);
    }

    public static boolean isLoggable(int v) {
    }

    public static int println(int v, String s) {
    }

    public static int v(String s) {
    }

    public static int v(String s, Throwable throwable0) {
    }

    public static int w(String s) {
    }

    public static int w(String s, Throwable throwable0) {
    }

    public static int w(Throwable throwable0) {
    }
}

