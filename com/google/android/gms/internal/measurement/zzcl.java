package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class zzcl {
    private static final Object zza;
    private static Context zzb;
    private static boolean zzc;
    private static zzcz zzd;
    private final zzcr zze;
    private final String zzf;
    private final Object zzg;
    private static final AtomicInteger zzh;
    private volatile int zzi;
    private volatile Object zzj;

    static {
    }

    private zzcl(zzcr zzcr0, String s, Object object0) {
    }

    zzcl(zzcr zzcr0, String s, Object object0, zzcn zzcn0) {
    }

    static zzcl zza(zzcr zzcr0, String s, double f) {
    }

    static zzcl zza(zzcr zzcr0, String s, long v) {
    }

    static zzcl zza(zzcr zzcr0, String s, String s1) {
        return zzcl.zzb(zzcr0, s, s1);
    }

    static zzcl zza(zzcr zzcr0, String s, boolean z) {
    }

    private final String zza(String s) {
        if(s != null && (s.isEmpty())) {
            return this.zzf;
        }
        String s1 = String.valueOf(s);
        String s2 = String.valueOf(this.zzf);
        return s2.length() == 0 ? new String(s1) : s1 + s2;
    }

    static void zza() {
    }

    public static void zza(Context context0) {
    }

    abstract Object zza(Object arg1);

    private static zzcl zzb(zzcr zzcr0, String s, double f) {
    }

    private static zzcl zzb(zzcr zzcr0, String s, long v) {
    }

    private static zzcl zzb(zzcr zzcr0, String s, String s1) {
        return new zzcs(zzcr0, s, s1);
    }

    private static zzcl zzb(zzcr zzcr0, String s, boolean z) {
        return new zzcq(zzcr0, s, Boolean.valueOf(z));
    }

    public final String zzb() {
    }

    public final Object zzc() {
    }

    static final zzcy zzd() {
    }
}

