package com.google.android.gms.measurement.internal;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.Map;

public final class zzb extends zzf {
    private final Map zza;
    private final Map zzb;
    private long zzc;

    public zzb(zzgq zzgq0) {
    }

    private final void zza(long v, zziv zziv0) {
    }

    static void zza(zzb zzb0, long v) {
    }

    static void zza(zzb zzb0, String s, long v) {
    }

    private final void zza(String s, long v, zziv zziv0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zza() {
        super.zza();
    }

    public final void zza(long v) {
    }

    public final void zza(String s, long v) {
    }

    private final void zzb(long v) {
    }

    static void zzb(zzb zzb0, String s, long v) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzb() {
        super.zzb();
    }

    public final void zzb(String s, long v) {
        if(s != null && s.length() != 0) {
            this.zzq().zza(new zzd(this, s, v));
            return;
        }
        this.zzr().zzf().zza("Ad unit id must be a non-empty string");
    }

    private final void zzc(String s, long v) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzc() {
    }

    private final void zzd(String s, long v) {
        this.zzb();
        this.zzd();
        Preconditions.checkNotEmpty(s);
        Integer integer0 = (Integer)this.zzb.get(s);
        if(integer0 != null) {
            zziv zziv0 = this.zzi().zzab();
            int v1 = ((int)integer0) - 1;
            if(v1 == 0) {
                this.zzb.remove(s);
                Long long0 = (Long)this.zza.get(s);
                if(long0 == null) {
                    this.zzr().zzf().zza("First ad unit exposure time was never set");
                }
                else {
                    this.zza.remove(s);
                    this.zza(s, v - ((long)long0), zziv0);
                }
                if(this.zzb.isEmpty()) {
                    long v2 = this.zzc;
                    if(v2 == 0L) {
                        this.zzr().zzf().zza("First ad exposure time was never set");
                        return;
                    }
                    this.zza(v - v2, zziv0);
                    this.zzc = 0L;
                }
                return;
            }
            this.zzb.put(s, Integer.valueOf(v1));
            return;
        }
        this.zzr().zzf().zza("Call to endAdUnitExposure for unknown ad unit id", s);
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final void zzd() {
        super.zzd();
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzb zze() {
        return super.zze();
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzhr zzf() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzfg zzg() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zziz zzh() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zziy zzi() {
        return super.zzi();
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzff zzj() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzf
    public final zzke zzk() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzah zzl() {
        return super.zzl();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Clock zzm() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh, com.google.android.gms.measurement.internal.zzhj
    public final Context zzn() {
        return super.zzn();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfh zzo() {
        return super.zzo();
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
}

