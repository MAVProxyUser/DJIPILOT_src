package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

public abstract class GmsClientSupervisor {
    public static final class zza {
        private final ComponentName mComponentName;
        private final String zzdr;
        private final String zzds;
        private final int zzdt;

        public zza(ComponentName componentName0, int v) {
            this.zzdr = null;
            this.zzds = null;
            this.mComponentName = (ComponentName)Preconditions.checkNotNull(componentName0);
            this.zzdt = 0x81;
        }

        public zza(String s, int v) {
        }

        public zza(String s, String s1, int v) {
        }

        @Override
        public final boolean equals(Object object0) {
        }

        public final ComponentName getComponentName() {
        }

        public final String getPackage() {
        }

        @Override
        public final int hashCode() {
        }

        @Override
        public final String toString() {
        }

        public final Intent zzb(Context context0) {
            return this.zzdr == null ? new Intent().setComponent(this.mComponentName) : new Intent(this.zzdr).setPackage(this.zzds);
        }

        public final int zzq() {
        }
    }

    private static final Object zzdp;
    private static GmsClientSupervisor zzdq;

    static {
    }

    public boolean bindService(ComponentName componentName0, ServiceConnection serviceConnection0, String s) {
        return this.zza(new zza(componentName0, 0x81), serviceConnection0, s);
    }

    public boolean bindService(String s, ServiceConnection serviceConnection0, String s1) {
    }

    public static GmsClientSupervisor getInstance(Context context0) {
    }

    public void unbindService(ComponentName componentName0, ServiceConnection serviceConnection0, String s) {
    }

    public void unbindService(String s, ServiceConnection serviceConnection0, String s1) {
    }

    public final void zza(String s, String s1, int v, ServiceConnection serviceConnection0, String s2) {
    }

    protected abstract boolean zza(zza arg1, ServiceConnection arg2, String arg3);

    protected abstract void zzb(zza arg1, ServiceConnection arg2, String arg3);
}

