package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

final class zzji implements Runnable {
    private final zzm zza;
    private final boolean zzb;
    private final zziz zzc;

    zzji(zziz zziz0, zzm zzm0, boolean z) {
    }

    @Override
    public final void run() {
        zzfb zzfb0 = zziz.zzd(this.zzc);
        if(zzfb0 == null) {
            this.zzc.zzr().zzf().zza("Discarding data. Failed to send app launch");
            return;
        }
        try {
            zzfb0.zza(this.zza);
            if(this.zzb) {
                this.zzc.zzj().zzad();
            }
            this.zzc.zza(zzfb0, null, this.zza);
            zziz.zze(this.zzc);
        }
        catch(RemoteException remoteException0) {
            this.zzc.zzr().zzf().zza("Failed to send app launch to the service", remoteException0);
        }
    }
}

