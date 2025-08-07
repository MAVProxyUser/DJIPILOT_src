package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences.Editor;

public final class zzfx {
    private final String zza;
    private final boolean zzb;
    private boolean zzc;
    private boolean zzd;
    private final zzfv zze;

    public zzfx(zzfv zzfv0, String s, boolean z) {
    }

    public final void zza(boolean z) {
        SharedPreferences.Editor sharedPreferences$Editor0 = this.zze.zzg().edit();
        sharedPreferences$Editor0.putBoolean(this.zza, z);
        sharedPreferences$Editor0.apply();
        this.zzd = z;
    }

    public final boolean zza() {
    }
}

