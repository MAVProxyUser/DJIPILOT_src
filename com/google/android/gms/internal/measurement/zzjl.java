package com.google.android.gms.internal.measurement;

public final class zzjl implements zzjm {
    private static final zzcl zza;
    private static final zzcl zzb;

    static {
        zzcr zzcr0 = new zzcr(zzcm.zza("com.google.android.gms.measurement"));
        zzjl.zza = zzcr0.zza("measurement.service.configurable_service_limits", false);
        zzjl.zzb = zzcr0.zza("measurement.client.configurable_service_limits", false);
    }

    @Override  // com.google.android.gms.internal.measurement.zzjm
    public final boolean zza() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzjm
    public final boolean zzb() {
        return ((Boolean)zzjl.zza.zzc()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.zzjm
    public final boolean zzc() {
    }
}

