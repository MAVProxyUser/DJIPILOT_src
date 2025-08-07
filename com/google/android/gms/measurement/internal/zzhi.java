package com.google.android.gms.measurement.internal;

final class zzhi implements Runnable {
    private final zzv zza;
    private final zzm zzb;
    private final zzgr zzc;

    zzhi(zzgr zzgr0, zzv zzv0, zzm zzm0) {
    }

    @Override
    public final void run() {
        this.zzc.zza.zzo();
        if(this.zza.zzc.zza() == null) {
            this.zzc.zza.zzb(this.zza, this.zzb);
            return;
        }
        this.zzc.zza.zza(this.zza, this.zzb);
    }
}

