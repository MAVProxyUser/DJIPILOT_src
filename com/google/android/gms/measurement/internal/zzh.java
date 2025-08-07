package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzn;

final class zzh implements Runnable {
    private final zzn zza;
    private final zzan zzb;
    private final String zzc;
    private final AppMeasurementDynamiteService zzd;

    zzh(AppMeasurementDynamiteService appMeasurementDynamiteService0, zzn zzn0, zzan zzan0, String s) {
    }

    @Override
    public final void run() {
        this.zzd.zza.zzw().zza(this.zza, this.zzb, this.zzc);
    }
}

