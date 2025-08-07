package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.net.URL;
import java.util.Map;

final class zzir implements Runnable {
    private final URL zza;
    private final byte[] zzb;
    private final zzis zzc;
    private final String zzd;
    private final Map zze;
    private final zzip zzf;

    public zzir(zzip zzip0, String s, URL uRL0, byte[] arr_b, Map map0, zzis zzis0) {
        this.zzf = zzip0;
        super();
        Preconditions.checkNotEmpty(s);
        Preconditions.checkNotNull(uRL0);
        Preconditions.checkNotNull(zzis0);
        this.zza = uRL0;
        this.zzb = null;
        this.zzc = zzis0;
        this.zzd = s;
        this.zze = null;
    }

    @Override
    public final void run() {
    }

    final void zza(int v, Exception exception0, byte[] arr_b, Map map0) {
    }

    private final void zzb(int v, Exception exception0, byte[] arr_b, Map map0) {
        this.zzf.zzq().zza(new zziu(this, v, exception0, arr_b, map0));
    }
}

