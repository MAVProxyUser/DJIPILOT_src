package com.google.android.gms.measurement.internal;

final class zzgs implements Runnable {
    private final zzhs zza;
    private final zzgq zzb;

    zzgs(zzgq zzgq0, zzhs zzhs0) {
        this.zzb = zzgq0;
        this.zza = zzhs0;
        super();
    }

    @Override
    public final void run() {
        zzgq.zza(this.zzb, this.zza);
        this.zzb.zza();
    }
}

