package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.atomic.AtomicReference;

public final class zzfh extends zzhk {
    private static final AtomicReference zza;
    private static final AtomicReference zzb;
    private static final AtomicReference zzc;

    static {
    }

    zzfh(zzgq zzgq0) {
    }

    private final String zza(zzam zzam0) {
    }

    private static String zza(String s, String[] arr_s, String[] arr_s1, AtomicReference atomicReference0) {
        Preconditions.checkNotNull(arr_s);
        Preconditions.checkNotNull(arr_s1);
        Preconditions.checkNotNull(atomicReference0);
        Preconditions.checkArgument(arr_s.length == arr_s1.length);
        for(int v = 0; v < arr_s.length; ++v) {
            if(zzla.zzc(s, arr_s[v])) {
                synchronized(atomicReference0) {
                    String[] arr_s2 = (String[])atomicReference0.get();
                    if(arr_s2 == null) {
                        arr_s2 = new String[arr_s1.length];
                        atomicReference0.set(arr_s2);
                    }
                    if(arr_s2[v] == null) {
                        arr_s2[v] = arr_s1[v] + "(" + arr_s[v] + ")";
                    }
                    return arr_s2[v];
                }
            }
        }
        return s;
    }

    private final String zza(Object[] arr_object) {
    }

    protected final String zza(Bundle bundle0) {
    }

    protected final String zza(zzak zzak0) {
    }

    protected final String zza(zzan zzan0) {
    }

    protected final String zza(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zza() {
    }

    protected final String zzb(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzb() {
    }

    protected final String zzc(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzc() {
        super.zzc();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzd() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhk
    protected final boolean zze() {
    }

    private final boolean zzg() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzah zzl() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final Clock zzm() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final Context zzn() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfh zzo() {
        return super.zzo();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzla zzp() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzgj zzq() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfj zzr() {
        return super.zzr();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfv zzs() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzx zzt() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzw zzu() {
    }
}

