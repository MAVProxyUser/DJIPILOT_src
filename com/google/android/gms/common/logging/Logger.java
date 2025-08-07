package com.google.android.gms.common.logging;

import android.util.Log;
import com.google.android.gms.common.internal.GmsLogger;

public class Logger {
    private final String mTag;
    private final String zzei;
    private final GmsLogger zzew;
    private final int zzex;

    private Logger(String s, String s1) {
        this.zzei = s1;
        this.mTag = s;
        this.zzew = new GmsLogger(s);
        int v;
        for(v = 2; 7 >= v && !Log.isLoggable(this.mTag, v); ++v) {
        }
        this.zzex = v;
    }

    public Logger(String s, String[] arr_s) {
    }

    public void d(String s, Object[] arr_object) {
    }

    public void e(String s, Throwable throwable0, Object[] arr_object) {
        String s1 = this.format(s, arr_object);
        Log.e(this.mTag, s1, throwable0);
    }

    public void e(String s, Object[] arr_object) {
    }

    private final String format(String s, Object[] arr_object) {
    }

    public void i(String s, Object[] arr_object) {
        String s1 = this.format(s, arr_object);
        Log.i(this.mTag, s1);
    }

    public boolean isLoggable(int v) {
    }

    public void v(String s, Object[] arr_object) {
        if(this.isLoggable(2)) {
            String s1 = this.format(s, arr_object);
            Log.v(this.mTag, s1);
        }
    }

    public void w(String s, Object[] arr_object) {
    }

    public void wtf(String s, Throwable throwable0, Object[] arr_object) {
    }

    public void wtf(Throwable throwable0) {
    }
}

