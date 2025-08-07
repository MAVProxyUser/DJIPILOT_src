package com.dji.industry.pilot.data.utils;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import java.util.Set;

public class SharedPreferencesUtil {
    private static volatile boolean INITIALIZED;
    private static SharedPreferences SP;
    private static String sUserId;

    static {
    }

    public static void clear() {
        SharedPreferencesUtil.getEditor().clear().apply();
    }

    public static void commitBoolean(String s, boolean z, boolean z1) {
    }

    public static void commitClear() {
    }

    public static void commitDouble(String s, double f, boolean z) {
    }

    public static void commitFloat(String s, float f, boolean z) {
        SharedPreferences.Editor sharedPreferences$Editor0 = SharedPreferencesUtil.getEditor();
        if(z) {
            s = s + SharedPreferencesUtil.sUserId;
        }
        sharedPreferences$Editor0.putFloat(s, f).commit();
    }

    public static void commitInteger(String s, int v, boolean z) {
        SharedPreferences.Editor sharedPreferences$Editor0 = SharedPreferencesUtil.getEditor();
        if(z) {
            s = s + SharedPreferencesUtil.sUserId;
        }
        sharedPreferences$Editor0.putInt(s, v).commit();
    }

    public static void commitLong(String s, long v, boolean z) {
    }

    public static void commitRemove(String s, boolean z) {
    }

    public static void commitString(String s, String s1, boolean z) {
        SharedPreferences.Editor sharedPreferences$Editor0 = SharedPreferencesUtil.getEditor();
        if(z) {
            s = s + SharedPreferencesUtil.sUserId;
        }
        sharedPreferences$Editor0.putString(s, s1).commit();
    }

    public static void commitStringSet(String s, Set set0, boolean z) {
    }

    public static boolean contains(String s) {
        return SharedPreferencesUtil.SP.contains(s);
    }

    public static boolean getBoolean(String s, boolean z, boolean z1) {
        SharedPreferences sharedPreferences0 = SharedPreferencesUtil.SP;
        if(z1) {
            s = s + SharedPreferencesUtil.sUserId;
        }
        return sharedPreferences0.getBoolean(s, z);
    }

    public static double getDouble(String s, double f, boolean z) {
        return SharedPreferencesUtil.contains(s) ? Double.longBitsToDouble(SharedPreferencesUtil.getLong(s, 0L, z)) : f;
    }

    public static SharedPreferences.Editor getEditor() {
    }

    public static float getFloat(String s, float f, boolean z) {
        SharedPreferences sharedPreferences0 = SharedPreferencesUtil.SP;
        if(z) {
            s = s + SharedPreferencesUtil.sUserId;
        }
        return sharedPreferences0.getFloat(s, f);
    }

    public static int getInt(String s, int v, boolean z) {
    }

    public static long getLong(String s, long v, boolean z) {
    }

    public static String getString(String s, String s1, boolean z) {
    }

    public static Set getStringSet(String s, Set set0, boolean z) {
    }

    public static void initialize(Context context0, String s) {
    }

    public static void putBoolean(String s, boolean z, boolean z1) {
    }

    public static void putDouble(String s, double f, boolean z) {
    }

    public static void putFloat(String s, float f, boolean z) {
    }

    public static void putInt(String s, int v, boolean z) {
    }

    public static void putLong(String s, long v, boolean z) {
    }

    public static void putString(String s, String s1, boolean z) {
    }

    public static void putStringSet(String s, Set set0, boolean z) {
    }

    public static void remove(String s, boolean z) {
    }

    public static void remove(boolean z, String[] arr_s) {
    }

    public static void setUserId(String s) {
    }
}

