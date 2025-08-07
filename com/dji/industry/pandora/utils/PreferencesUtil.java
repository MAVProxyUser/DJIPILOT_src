package com.dji.industry.pandora.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build.VERSION;
import java.util.Set;

public class PreferencesUtil {
    private static final boolean DEFAULT_BOOLEAN_VALUE;
    private static final int DEFAULT_INT_VALUE;
    private static final String DEFAULT_STRING_VALUE;
    private static PreferencesUtil crN;
    private static final String crO;
    private static final double crP;
    private static final float crQ;
    private static final long crR;
    private static final String preferencesName;
    private static SharedPreferences sharedPreferences;

    private PreferencesUtil(Context context0) {
    }

    public static void IIlll(String s, String s1) {
    }

    public static PreferencesUtil QQOOOOO(Context context0) {
    }

    public static void Wwwww(String s, int v) {
    }

    public static void Wwwwwwwwwwwwwwwwwww(String s, boolean z) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, long v) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, float f) {
    }

    public Set Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Set set0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, Set set0) {
    }

    public static void clear() {
        PreferencesUtil.sharedPreferences.edit().clear().apply();
    }

    public static void commitClear() {
    }

    public static boolean contains(String s) {
        return PreferencesUtil.sharedPreferences.contains(s);
    }

    public static boolean getBoolean(String s) {
    }

    public static boolean getBoolean(String s, boolean z) {
    }

    public static double getDouble(String s) {
    }

    public static double getDouble(String s, double f) {
    }

    public float getFloat(String s) {
    }

    public float getFloat(String s, float f) {
    }

    public static int getInt(String s) {
    }

    public static int getInt(String s, int v) {
    }

    public static long getLong(String s) {
    }

    public static long getLong(String s, long v) {
    }

    public static String getString(String s) {
    }

    public static String getString(String s, String s1) {
        return PreferencesUtil.sharedPreferences.getString(s, s1);
    }

    public Set getStringSet(String s, Set set0) {
    }

    public static void putBoolean(String s, boolean z) {
    }

    public static void putDouble(String s, double f) {
        PreferencesUtil.putLong(s, Double.doubleToRawLongBits(f));
    }

    public void putFloat(String s, float f) {
        PreferencesUtil.sharedPreferences.edit().putFloat(s, f).apply();
    }

    public static void putInt(String s, int v) {
    }

    public static void putLong(String s, long v) {
    }

    public static void putString(String s, String s1) {
    }

    public static void putStringSet(String s, Set set0) {
        if(Build.VERSION.SDK_INT >= 11) {
            PreferencesUtil.sharedPreferences.edit().putStringSet(s, set0).apply();
            return;
        }
        PreferencesUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, set0);
    }

    public static void remove(String s) {
    }
}

