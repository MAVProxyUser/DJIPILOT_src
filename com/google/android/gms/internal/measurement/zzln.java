package com.google.android.gms.internal.measurement;

public final class zzln implements zzlo {
    private static final zzcl zza;

    static {
        zzln.zza = new zzcr(zzcm.zza("com.google.android.gms.measurement")).zza("measurement.ga.ga_app_id", false);
    }

    @Override  // com.google.android.gms.internal.measurement.zzlo
    public final boolean zza() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzlo
    public final boolean zzb() {
        return ((Boolean)zzln.zza.zzc()).booleanValue();
    }
}

