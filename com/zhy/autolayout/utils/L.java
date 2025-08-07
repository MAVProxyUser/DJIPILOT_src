package com.zhy.autolayout.utils;

import android.util.Log;

public class L {
    private static final String TAG;
    public static boolean debug;

    static {
    }

    public static void e(String s) {
        if(L.debug) {
            Log.e("AUTO_LAYOUT", s);
        }
    }
}

