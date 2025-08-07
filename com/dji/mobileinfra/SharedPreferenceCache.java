package com.dji.mobileinfra;

import android.content.Context;
import android.content.SharedPreferences;

public class SharedPreferenceCache {
    private static final String hgo;
    private SharedPreferences sharedPreferences;

    public SharedPreferenceCache(Context context0) {
    }

    public boolean contains(String s) {
    }

    public long get(String s, long v) {
    }

    public String get(String s, String s1) {
    }

    public void put(String s, long v) {
        this.sharedPreferences.edit().putLong(s, v).apply();
    }

    public void put(String s, String s1) {
    }
}

