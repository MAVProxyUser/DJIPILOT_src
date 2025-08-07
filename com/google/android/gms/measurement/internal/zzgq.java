package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzv;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

public class zzgq implements zzhj {
    private static volatile zzgq zza;
    private long zzaa;
    private volatile Boolean zzab;
    private Boolean zzac;
    private Boolean zzad;
    private int zzae;
    private AtomicInteger zzaf;
    private final long zzag;
    private final Context zzb;
    private final String zzc;
    private final String zzd;
    private final String zze;
    private final boolean zzf;
    private final zzw zzg;
    private final zzx zzh;
    private final zzfv zzi;
    private final zzfj zzj;
    private final zzgj zzk;
    private final zzke zzl;
    private final zzla zzm;
    private final zzfh zzn;
    private final Clock zzo;
    private final zziy zzp;
    private final zzhr zzq;
    private final zzb zzr;
    private final zzip zzs;
    private zzff zzt;
    private zziz zzu;
    private zzah zzv;
    private zzfg zzw;
    private zzgb zzx;
    private boolean zzy;
    private Boolean zzz;

    private zzgq(zzhs zzhs0) {
    }

    public static zzgq zza(Context context0, zzv zzv0) {
    }

    public static zzgq zza(Context context0, String s, String s1, Bundle bundle0) {
    }

    static void zza(zzgq zzgq0, zzhs zzhs0) {
    }

    private static void zza(zzhh zzhh0) {
    }

    private final void zza(zzhs zzhs0) {
    }

    protected final void zza() {
    }

    final void zza(zze zze0) {
    }

    final void zza(zzhk zzhk0) {
    }

    final void zza(String s, int v, Throwable throwable0, byte[] arr_b, Map map0) {
    }

    final void zza(boolean z) {
        this.zzab = Boolean.valueOf(z);
    }

    public final boolean zzaa() {
        return this.zzab != null && (this.zzab.booleanValue());
    }

    public final boolean zzab() {
    }

    public final int zzac() {
    }

    final long zzad() {
    }

    final void zzae() {
    }

    final void zzaf() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    final void zzag() {
    }

    protected final boolean zzah() {
        this.zzak();
        this.zzq().zzd();
        if(this.zzz == null || this.zzaa == 0L || this.zzz != null && !this.zzz.booleanValue() && Math.abs(this.zzo.elapsedRealtime() - this.zzaa) > 1000L) {
            this.zzaa = this.zzo.elapsedRealtime();
            boolean z = true;
            this.zzz = Boolean.valueOf((this.zzi().zzd("android.permission.INTERNET")) && (this.zzi().zzd("android.permission.ACCESS_NETWORK_STATE")) && ((Wrappers.packageManager(this.zzb).isCallerInstantApp()) || (this.zzh.zzy()) || (zzgg.zza(this.zzb)) && (zzla.zza(this.zzb, false))));
            if(this.zzz.booleanValue()) {
                if(!this.zzi().zza(this.zzy().zzac(), this.zzy().zzad(), this.zzy().zzae()) && (TextUtils.isEmpty(this.zzy().zzad()))) {
                    z = false;
                }
                this.zzz = Boolean.valueOf(z);
            }
        }
        return this.zzz.booleanValue();
    }

    public final void zzai() {
    }

    private final zzip zzaj() {
        zzgq.zzb(this.zzs);
        return this.zzs;
    }

    private final void zzak() {
    }

    private static void zzb(zze zze0) {
        if(zze0 != null) {
            if(zze0.zzv()) {
                return;
            }
            throw new IllegalStateException("Component not initialized: " + zze0.getClass());
        }
        throw new IllegalStateException("Component not created");
    }

    private static void zzb(zzhk zzhk0) {
        if(zzhk0 != null) {
            if(zzhk0.zzz()) {
                return;
            }
            throw new IllegalStateException("Component not initialized: " + zzhk0.getClass());
        }
        throw new IllegalStateException("Component not created");
    }

    public final zzx zzb() {
    }

    public final zzfv zzc() {
    }

    public final zzfj zzd() {
    }

    public final zzke zze() {
        zzgq.zzb(this.zzl);
        return this.zzl;
    }

    public final zzgb zzf() {
    }

    final zzgj zzg() {
    }

    public final zzhr zzh() {
    }

    public final zzla zzi() {
    }

    public final zzfh zzj() {
    }

    public final zzff zzk() {
    }

    public final boolean zzl() {
        return TextUtils.isEmpty(this.zzc);
    }

    @Override  // com.google.android.gms.measurement.internal.zzhj
    public final Clock zzm() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhj
    public final Context zzn() {
        return this.zzb;
    }

    public final String zzo() {
    }

    public final String zzp() {
        return this.zzd;
    }

    @Override  // com.google.android.gms.measurement.internal.zzhj
    public final zzgj zzq() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhj
    public final zzfj zzr() {
    }

    public final String zzs() {
    }

    public final boolean zzt() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhj
    public final zzw zzu() {
    }

    public final zziy zzv() {
    }

    public final zziz zzw() {
    }

    public final zzah zzx() {
    }

    public final zzfg zzy() {
    }

    public final zzb zzz() {
    }
}

