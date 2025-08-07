package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

final class zzhy implements Runnable {
    private final AtomicReference zza;
    private final boolean zzb;
    private final zzhr zzc;

    zzhy(zzhr zzhr0, AtomicReference atomicReference0, boolean z) {
        this.zzc = zzhr0;
        this.zza = atomicReference0;
        this.zzb = z;
        super();
    }

    @Override
    public final void run() {
        this.zzc.zzh().zza(this.zza, this.zzb);
    }
}

