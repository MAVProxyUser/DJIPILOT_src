package com.google.android.gms.measurement.internal;

import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;

public final class zzfz {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final long zzd;
    private final zzfv zze;

    private zzfz(zzfv zzfv0, String s, long v) {
        this.zze = zzfv0;
        super();
        Preconditions.checkNotEmpty(s);
        Preconditions.checkArgument(v > 0L);
        this.zza = s + ":start";
        this.zzb = s + ":count";
        this.zzc = s + ":value";
        this.zzd = v;
    }

    zzfz(zzfv zzfv0, String s, long v, zzfy zzfy0) {
    }

    public final Pair zza() {
        long v1;
        this.zze.zzd();
        this.zze.zzd();
        long v = this.zzc();
        if(v == 0L) {
            this.zzb();
            v1 = 0L;
        }
        else {
            v1 = Math.abs(v - this.zze.zzm().currentTimeMillis());
        }
        long v2 = this.zzd;
        if(v1 < v2) {
            return null;
        }
        if(v1 > v2 << 1) {
            this.zzb();
            return null;
        }
        String s = this.zze.zzg().getString(this.zzc, null);
        long v3 = this.zze.zzg().getLong(this.zzb, 0L);
        this.zzb();
        return s == null || v3 <= 0L ? zzfv.zza : new Pair(s, v3);
    }

    public final void zza(String s, long v) {
    }

    private final void zzb() {
    }

    private final long zzc() {
        return this.zze.zzg().getLong(this.zza, 0L);
    }
}

