package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.content.res.Resources.NotFoundException;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.Arrays;
import java.util.List;

public final class zzx extends zzhh {
    private Boolean zza;
    private zzz zzb;
    private Boolean zzc;

    zzx(zzgq zzgq0) {
    }

    private final String zza(String s, String s1) {
    }

    final int zza(String s) {
    }

    public final int zza(String s, zzfc zzfc0, int v, int v1) {
        return Math.max(Math.min(this.zzb(s, zzfc0), v1), v);
    }

    public final long zza(String s, zzfc zzfc0) {
    }

    public final String zza(zzg zzg0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zza() {
    }

    final void zza(zzz zzz0) {
    }

    public final boolean zza(zzfc zzfc0) {
    }

    public final int zzb(String s) {
    }

    public final int zzb(String s, zzfc zzfc0) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzb() {
    }

    public final double zzc(String s, zzfc zzfc0) {
    }

    final int zzc(String s) {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzc() {
    }

    final Boolean zzd(String s) {
        Preconditions.checkNotEmpty(s);
        Bundle bundle0 = this.zzz();
        if(bundle0 == null) {
            this.zzr().zzf().zza("Failed to load metadata: Metadata bundle is null");
            return null;
        }
        return bundle0.containsKey(s) ? Boolean.valueOf(bundle0.getBoolean(s)) : null;
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final void zzd() {
    }

    public final boolean zzd(String s, zzfc zzfc0) {
    }

    public final int zze() {
    }

    final List zze(String s) {
        Integer integer0;
        Preconditions.checkNotEmpty(s);
        Bundle bundle0 = this.zzz();
        if(bundle0 == null) {
            this.zzr().zzf().zza("Failed to load metadata: Metadata bundle is null");
            integer0 = null;
        }
        else {
            integer0 = bundle0.containsKey(s) ? bundle0.getInt(s) : null;
        }
        if(integer0 == null) {
            return null;
        }
        try {
            String[] arr_s = this.zzn().getResources().getStringArray(integer0.intValue());
            return arr_s == null ? null : Arrays.asList(arr_s);
        }
        catch(Resources.NotFoundException resources$NotFoundException0) {
            this.zzr().zzf().zza("Failed to load string array from metadata: resource not found", resources$NotFoundException0);
            return null;
        }
    }

    public final boolean zze(String s, zzfc zzfc0) {
    }

    public final long zzf() {
    }

    public final boolean zzf(String s) {
    }

    public final boolean zzg() {
    }

    public final boolean zzg(String s) {
    }

    public final boolean zzh() {
        this.zzu();
        Boolean boolean0 = this.zzd("firebase_analytics_collection_deactivated");
        return boolean0 != null && (boolean0.booleanValue());
    }

    final boolean zzh(String s) {
    }

    public final Boolean zzi() {
    }

    final String zzi(String s) {
    }

    public final Boolean zzj() {
    }

    public static long zzk() {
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
        return super.zzp();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzgj zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfj zzr() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzfv zzs() {
        return super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzx zzt() {
    }

    @Override  // com.google.android.gms.measurement.internal.zzhh
    public final zzw zzu() {
        return super.zzu();
    }

    public static long zzv() {
    }

    public final String zzw() {
    }

    public final String zzx() {
    }

    final boolean zzy() {
        if(this.zza == null) {
            this.zza = this.zzd("app_measurement_lite");
            if(this.zza == null) {
                this.zza = Boolean.valueOf(false);
            }
        }
        return (this.zza.booleanValue()) || !this.zzx.zzt();
    }

    private final Bundle zzz() {
    }
}

