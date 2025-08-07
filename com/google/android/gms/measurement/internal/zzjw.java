package com.google.android.gms.measurement.internal;

final class zzjw implements Runnable {
    private final zzfb zza;
    private final zzjr zzb;

    zzjw(zzjr zzjr0, zzfb zzfb0) {
    }

    @Override
    public final void run() {
        zzjr zzjr0 = this.zzb;
        synchronized(zzjr0) {
            zzjr.zza(this.zzb, false);
            if(!this.zzb.zza.zzab()) {
                this.zzb.zza.zzr().zzw().zza("Connected to remote service");
                this.zzb.zza.zza(this.zza);
            }
            return;
        }
    }
}

