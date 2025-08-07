package com.google.android.gms.measurement.internal;

final class zzgt implements Runnable {
    private final zzv zza;
    private final zzgr zzb;

    zzgt(zzgr zzgr0, zzv zzv0) {
    }

    @Override
    public final void run() {
        this.zzb.zza.zzo();
        if(this.zza.zzc.zza() == null) {
            this.zzb.zza.zzb(this.zza);
            return;
        }
        this.zzb.zza.zza(this.zza);
    }
}

