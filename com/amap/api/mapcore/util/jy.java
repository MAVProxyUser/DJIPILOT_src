package com.amap.api.mapcore.util;

import android.content.Context;
import android.content.SharedPreferences.Editor;

public final class jy {
    public static int a(Context context0, String s, String s1) {
    }

    public static String a(Context context0) {
    }

    private static String a(Context context0, String s, String s1, String s2) {
    }

    public static void a(Context context0, String s) {
    }

    private static void a(SharedPreferences.Editor sharedPreferences$Editor0) {
        if(sharedPreferences$Editor0 == null) {
            return;
        }
        sharedPreferences$Editor0.apply();
    }

    private static void a(SharedPreferences.Editor sharedPreferences$Editor0, String s, String s1) {
    }

    private static SharedPreferences.Editor b(Context context0, String s) {
        return context0.getSharedPreferences(s, 0).edit();
    }

    public static boolean b(Context context0, String s, String s1) {
    }
}

