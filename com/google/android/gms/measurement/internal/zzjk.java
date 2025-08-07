package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.zzn;

final class zzjk implements Runnable {
    private final zzan zza;
    private final String zzb;
    private final zzn zzc;
    private final zziz zzd;

    zzjk(zziz zziz0, zzan zzan0, String s, zzn zzn0) {
        this.zzd = zziz0;
        this.zza = zzan0;
        this.zzb = s;
        this.zzc = zzn0;
        super();
    }

    @Override
    public final void run() {
        zzfb zzfb0;
        byte[] arr_b = null;
        try {
            zzfb0 = zziz.zzd(this.zzd);
            if(zzfb0 == null) {
                this.zzd.zzr().zzf().zza("Discarding data. Failed to send event to service to bundle");
                goto label_4;
            }
            goto label_6;
        }
        catch(RemoteException remoteException0) {
            goto label_10;
        }
        catch(Throwable throwable0) {
            this.zzd.zzp().zza(this.zzc, arr_b);
            throw throwable0;
        }
    label_4:
        this.zzd.zzp().zza(this.zzc, null);
        return;
        try {
        label_6:
            arr_b = zzfb0.zza(this.zza, this.zzb);
            zziz.zze(this.zzd);
            goto label_16;
        }
        catch(RemoteException remoteException0) {
        }
        catch(Throwable throwable0) {
            this.zzd.zzp().zza(this.zzc, arr_b);
            throw throwable0;
        }
        try {
        label_10:
            this.zzd.zzr().zzf().zza("Failed to send event to the service to bundle", remoteException0);
        }
        catch(Throwable throwable0) {
            this.zzd.zzp().zza(this.zzc, arr_b);
            throw throwable0;
        }
        this.zzd.zzp().zza(this.zzc, arr_b);
        return;
    label_16:
        this.zzd.zzp().zza(this.zzc, arr_b);
    }
}

