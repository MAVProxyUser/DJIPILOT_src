package com.google.android.gms.common.internal;

import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

public abstract class DowngradeableSafeParcel extends AbstractSafeParcelable implements ReflectedParcelable {
    private static final Object zzdc;
    private static ClassLoader zzdd;
    private static Integer zzde;
    private boolean zzdf;

    static {
    }

    protected static boolean canUnparcelSafely(String s) {
    }

    protected static Integer getUnparcelClientVersion() {
    }

    protected abstract boolean prepareForClientVersion(int arg1);

    public void setShouldDowngrade(boolean z) {
        this.zzdf = z;
    }

    protected boolean shouldDowngrade() {
    }

    private static ClassLoader zzp() {
        Object object0 = DowngradeableSafeParcel.zzdc;
        synchronized(object0) {
            return null;
        }
    }
}

