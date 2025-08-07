package com.google.android.gms.internal.measurement;

public final class zzlt implements zzlu {
    private static final zzcl zza;
    private static final zzcl zzb;
    private static final zzcl zzc;
    private static final zzcl zzd;
    private static final zzcl zze;
    private static final zzcl zzf;

    static {
        zzcr zzcr0 = new zzcr(zzcm.zza("com.google.android.gms.measurement"));
        zzlt.zza = zzcr0.zza("measurement.sdk.collection.enable_extend_user_property_size", true);
        zzlt.zzb = zzcr0.zza("measurement.sdk.collection.last_deep_link_referrer2", true);
        zzlt.zzc = zzcr0.zza("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        zzlt.zzd = zzcr0.zza("measurement.sdk.collection.last_gclid_from_referrer2", false);
        zzlt.zze = zzcr0.zza("measurement.sdk.collection.worker_thread_referrer", true);
        zzlt.zzf = zzcr0.zza("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override  // com.google.android.gms.internal.measurement.zzlu
    public final boolean zza() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzb() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzc() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzd() {
        return ((Boolean)zzlt.zzc.zzc()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.zzlu
    public final boolean zze() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzf() {
    }
}

