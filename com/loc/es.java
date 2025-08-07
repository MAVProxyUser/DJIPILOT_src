package com.loc;

import android.content.Context;
import android.content.SharedPreferences.Editor;

public final class es {
    public static int a(Context context0, String s, String s1, int v) {
    }

    public static long a(Context context0, String s, String s1, long v) {
    }

    public static SharedPreferences.Editor a(Context context0, String s) {
        return context0.getSharedPreferences(s, 0).edit();
    }

    public static String a(Context context0, String s, String s1, String s2) {
    }

    public static void a(SharedPreferences.Editor sharedPreferences$Editor0) {
        if(sharedPreferences$Editor0 == null) {
            return;
        }
        sharedPreferences$Editor0.apply();
    }

    public static void a(SharedPreferences.Editor sharedPreferences$Editor0, String s, int v) {
    }

    public static void a(SharedPreferences.Editor sharedPreferences$Editor0, String s, long v) {
    }

    public static void a(SharedPreferences.Editor sharedPreferences$Editor0, String s, String s1) {
    }

    public static void a(SharedPreferences.Editor sharedPreferences$Editor0, String s, boolean z) {
    }

    public static boolean a(Context context0, String s, String s1, boolean z) {
    }
}

