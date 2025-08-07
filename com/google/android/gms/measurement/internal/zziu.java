package com.google.android.gms.measurement.internal;

import java.util.Map;

final class zziu implements Runnable {
    private final zzir zza;
    private final int zzb;
    private final Exception zzc;
    private final byte[] zzd;
    private final Map zze;

    zziu(zzir zzir0, int v, Exception exception0, byte[] arr_b, Map map0) {
        this.zza = zzir0;
        this.zzb = v;
        this.zzc = exception0;
        this.zzd = arr_b;
        this.zze = map0;
    }

    @Override
    public final void run() {
        this.zza.zza(this.zzb, this.zzc, this.zzd, this.zze);
    }
}

