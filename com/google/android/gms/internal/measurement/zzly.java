package com.google.android.gms.internal.measurement;

public final class zzly implements zzlv {
    private static final zzcl zza;
    private static final zzcl zzb;
    private static final zzcl zzc;
    private static final zzcl zzd;
    private static final zzcl zze;

    static {
        zzcr zzcr0 = new zzcr(zzcm.zza("com.google.android.gms.measurement"));
        zzly.zza = zzcr0.zza("measurement.id.lifecycle.app_in_background_parameter", 0L);
        zzly.zzb = zzcr0.zza("measurement.lifecycle.app_backgrounded_engagement", false);
        zzly.zzc = zzcr0.zza("measurement.lifecycle.app_backgrounded_tracking", true);
        zzly.zzd = zzcr0.zza("measurement.lifecycle.app_in_background_parameter", false);
        zzly.zze = zzcr0.zza("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override  // com.google.android.gms.internal.measurement.zzlv
    public final boolean zza() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzlv
    public final boolean zzb() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzlv
    public final boolean zzc() {
    }
}

