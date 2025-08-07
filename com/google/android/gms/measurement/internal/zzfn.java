package com.google.android.gms.measurement.internal;

import android.os.Bundle;

public final class zzfn {
    public String zza;
    public String zzb;
    public long zzc;
    public Bundle zzd;

    public zzfn(String s, String s1, Bundle bundle0, long v) {
        this.zza = s;
        this.zzb = s1;
        if(bundle0 == null) {
            bundle0 = new Bundle();
        }
        this.zzd = bundle0;
        this.zzc = v;
    }

    @Override
    public final String toString() {
        return "origin=" + this.zzb + ",name=" + this.zza + ",params=" + this.zzd;
    }
}

