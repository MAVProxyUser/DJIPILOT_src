package com.google.android.gms.internal.measurement;

public final class zzmx implements zzmy {
    private static final zzcl zza;
    private static final zzcl zzb;
    private static final zzcl zzc;
    private static final zzcl zzd;
    private static final zzcl zze;
    private static final zzcl zzf;
    private static final zzcl zzg;
    private static final zzcl zzh;
    private static final zzcl zzi;

    static {
        zzcr zzcr0 = new zzcr(zzcm.zza("com.google.android.gms.measurement"));
        zzmx.zza = zzcr0.zza("measurement.service.audience.scoped_filters_v27", true);
        zzmx.zzb = zzcr0.zza("measurement.service.audience.session_scoped_user_engagement", true);
        zzmx.zzc = zzcr0.zza("measurement.client.audience.scoped_engagement_removal_when_session_expired", true);
        zzmx.zzd = zzcr0.zza("measurement.service.audience.scoped_engagement_removal_when_session_expired", true);
        zzmx.zze = zzcr0.zza("measurement.service.audience.session_scoped_event_aggregates", true);
        zzmx.zzf = zzcr0.zza("measurement.service.audience.use_bundle_timestamp_for_property_filters", true);
        zzmx.zzg = zzcr0.zza("measurement.id.scoped_audience_filters", 0L);
        zzmx.zzh = zzcr0.zza("measurement.service.audience.fix_prepending_previous_sequence_timestamp", true);
        zzmx.zzi = zzcr0.zza("measurement.service.audience.remove_disabled_session_scoped_user_engagement", false);
    }

    @Override  // com.google.android.gms.internal.measurement.zzmy
    public final boolean zza() {
        return true;
    }

    @Override  // com.google.android.gms.internal.measurement.zzmy
    public final boolean zzb() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzmy
    public final boolean zzc() {
        return ((Boolean)zzmx.zzb.zzc()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.zzmy
    public final boolean zzd() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzmy
    public final boolean zze() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzmy
    public final boolean zzf() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzmy
    public final boolean zzg() {
    }

    @Override  // com.google.android.gms.internal.measurement.zzmy
    public final boolean zzh() {
        return ((Boolean)zzmx.zzh.zzc()).booleanValue();
    }

    @Override  // com.google.android.gms.internal.measurement.zzmy
    public final boolean zzi() {
    }
}

