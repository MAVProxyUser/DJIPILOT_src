package com.google.android.gms.measurement.internal;

import android.os.Bundle;

public final class zzak {
    final String zza;
    final String zzb;
    final long zzc;
    final long zzd;
    final zzam zze;
    private final String zzf;

    zzak(zzgq zzgq0, String s, String s1, String s2, long v, long v1, Bundle bundle0) {
    }

    private zzak(zzgq zzgq0, String s, String s1, String s2, long v, long v1, zzam zzam0) {
    }

    @Override
    public final String toString() {
        return "Event{appId=\'" + this.zza + "\', name=\'" + this.zzb + "\', params=" + this.zze + '}';
    }

    final zzak zza(zzgq zzgq0, long v) {
        return new zzak(zzgq0, this.zzf, this.zza, this.zzb, this.zzc, v, this.zze);
    }
}

