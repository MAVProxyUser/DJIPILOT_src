package com.google.android.gms.common.internal;

import android.util.Log;

public final class GmsLogger {
    private static final int zzef;
    private static final String zzeg;
    private final String zzeh;
    private final String zzei;

    static {
    }

    public GmsLogger(String s) {
    }

    public GmsLogger(String s, String s1) {
    }

    public final boolean canLog(int v) {
    }

    public final boolean canLogPii() {
    }

    public final void d(String s, String s1) {
        if(this.canLog(3)) {
            Log.d(s, this.zzh(s1));
        }
    }

    public final void d(String s, String s1, Throwable throwable0) {
    }

    public final void e(String s, String s1) {
    }

    public final void e(String s, String s1, Throwable throwable0) {
    }

    public final void efmt(String s, String s1, Object[] arr_object) {
    }

    public final void i(String s, String s1) {
    }

    public final void i(String s, String s1, Throwable throwable0) {
    }

    public final void pii(String s, String s1) {
    }

    public final void pii(String s, String s1, Throwable throwable0) {
    }

    public final void v(String s, String s1) {
        if(this.canLog(2)) {
            Log.v(s, this.zzh(s1));
        }
    }

    public final void v(String s, String s1, Throwable throwable0) {
    }

    public final void w(String s, String s1) {
    }

    public final void w(String s, String s1, Throwable throwable0) {
    }

    public final void wfmt(String s, String s1, Object[] arr_object) {
        if(this.canLog(5)) {
            String s2 = this.zza(s1, arr_object);
            Log.w(this.zzeh, s2);
        }
    }

    public final void wtf(String s, String s1, Throwable throwable0) {
        if(this.canLog(7)) {
            Log.e(s, this.zzh(s1), throwable0);
            Log.wtf(s, this.zzh(s1), throwable0);
        }
    }

    private final String zza(String s, Object[] arr_object) {
    }

    private final String zzh(String s) {
        return this.zzei == null ? s : this.zzei + s;
    }
}

