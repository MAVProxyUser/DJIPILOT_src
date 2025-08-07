package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.zzn;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public final class zziz extends zze {
    private final zzjr zza;
    private zzfb zzb;
    private volatile Boolean zzc;
    private final zzaf zzd;
    private final zzkl zze;
    private final List zzf;
    private final zzaf zzg;

    protected zziz(zzgq zzgq0) {
    }

    static zzfb zza(zziz zziz0, zzfb zzfb0) {
    }

    static zzjr zza(zziz zziz0) {
    }

    private final zzm zza(boolean z) {
    }

    private final void zza(ComponentName componentName0) {
    }

    static void zza(zziz zziz0, ComponentName componentName0) {
    }

    private final void zza(Runnable runnable0) throws IllegalStateException {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zza() {
    }

    public final void zza(zzn zzn0) {
    }

    public final void zza(zzn zzn0, zzan zzan0, String s) {
    }

    protected final void zza(zzn zzn0, String s, String s1) {
    }

    protected final void zza(zzn zzn0, String s, String s1, boolean z) {
    }

    protected final void zza(zzan zzan0, String s) {
    }

    protected final void zza(zzfb zzfb0) {
    }

    final void zza(zzfb zzfb0, AbstractSafeParcelable abstractSafeParcelable0, zzm zzm0) {
    }

    protected final void zza(zziv zziv0) {
    }

    protected final void zza(zzkz zzkz0) {
    }

    protected final void zza(zzv zzv0) {
    }

    public final void zza(AtomicReference atomicReference0) {
        this.zzd();
        this.zzw();
        this.zza(new zzjg(this, atomicReference0, this.zza(false)));
    }

    protected final void zza(AtomicReference atomicReference0, String s, String s1, String s2) {
    }

    protected final void zza(AtomicReference atomicReference0, String s, String s1, String s2, boolean z) {
    }

    protected final void zza(AtomicReference atomicReference0, boolean z) {
        this.zzd();
        this.zzw();
        this.zza(new zzje(this, atomicReference0, this.zza(false), z));
    }

    public final boolean zzab() {
    }

    protected final void zzac() {
        this.zzd();
        this.zzw();
        this.zza(new zzjm(this, this.zza(true)));
    }

    protected final void zzad() {
        this.zzd();
        this.zzb();
        this.zzw();
        zzm zzm0 = this.zza(false);
        if(this.zzaj()) {
            this.zzj().zzab();
        }
        this.zza(new zzjd(this, zzm0));
    }

    protected final void zzae() {
        this.zzd();
        this.zzw();
        zzm zzm0 = this.zza(true);
        zzfc zzfc0 = zzap.zzbz;
        boolean z = this.zzt().zza(zzfc0);
        if(z) {
            this.zzj().zzac();
        }
        this.zza(new zzji(this, zzm0, z));
    }

    final void zzaf() {
    }

    final Boolean zzag() {
    }

    public final void zzah() {
    }

    final boolean zzai() {
    }

    private final boolean zzaj() {
    }

    private final void zzak() {
    }

    private final boolean zzal() {
    }

    private final void zzam() {
    }

    private final void zzan() {
        this.zzd();
        this.zzr().zzx().zza("Processing queued up service tasks", Integer.valueOf(this.zzf.size()));
        for(Object object0: this.zzf) {
            Runnable runnable0 = (Runnable)object0;
            try {
                runnable0.run();
            }
            catch(Exception exception0) {
                this.zzr().zzf().zza("Task exception while flushing queue", exception0);
            }
        }
        this.zzf.clear();
        this.zzg.zzc();
    }

    static void zzb(zziz zziz0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzb() {
        super.zzb();
    }

    static void zzc(zziz zziz0) {
        zziz0.zzam();
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzc() {
        super.zzc();
    }

    static zzfb zzd(zziz zziz0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzd() {
    }

    static void zze(zziz zziz0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzb zze() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzhr zzf() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzfg zzg() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zziz zzh() {
        return super.zzh();
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zziy zzi() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzff zzj() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzke zzk() {
        return super.zzk();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzah zzl() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Clock zzm() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Context zzn() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfh zzo() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzla zzp() {
        return super.zzp();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzgj zzq() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzfj zzr() {
        return super.zzr();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfv zzs() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzx zzt() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final zzw zzu() {
    }

    @Override  // com.google.android.gms.measurement.internal.zze
    protected final boolean zzz() {
    }
}

