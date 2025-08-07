package com.dji.industry.pandora.logger;

import android.util.Log;
import android.view.MotionEvent;
import timber.log.Timber;

public class LogUtil {
    public static int DEBUG;
    public static int ERROR;
    public static int INFO;
    public static int VERBOSE;
    public static int WARN;
    public static boolean bVd;
    public static int ccP;

    static {
    }

    public static void Illlll(boolean z) {
    }

    public static String Wwwwwwwwwwwwwwwww(MotionEvent motionEvent0) {
    }

    public static String Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Exception exception0) {
    }

    public static void d(String s, String s1) {
    }

    public static void d(String s, Object[] arr_object) {
    }

    public static void e(String s, String s1) {
    }

    public static void e(String s, Object[] arr_object) {
        if(LogUtil.bVd) {
            Timber.EH(LogUtil.getTag());
            Timber.e(s, arr_object);
        }
    }

    public static String getCurrentStack() {
    }

    private static String getTag() {
    }

    public static void i(String s, String s1) {
    }

    public static void i(String s, Object[] arr_object) {
    }

    public static void printStackTrace() {
        StackTraceElement[] arr_stackTraceElement = Thread.currentThread().getStackTrace();
        for(int v = 0; v < arr_stackTraceElement.length; ++v) {
            StackTraceElement stackTraceElement0 = arr_stackTraceElement[v];
            Log.e("LogUtil", stackTraceElement0.getClassName() + "->" + stackTraceElement0.getMethodName());
        }
    }

    public static void saveAsync(String s, String s1) {
    }

    public static void saveLog(String s, String s1) {
    }

    public static void v(String s, String s1) {
    }

    public static void v(String s, Object[] arr_object) {
    }

    public static void w(String s, String s1) {
    }

    public static void w(String s, Object[] arr_object) {
    }
}

