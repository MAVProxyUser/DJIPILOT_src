package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

final class zzje implements Runnable {
    private final AtomicReference zza;
    private final zzm zzb;
    private final boolean zzc;
    private final zziz zzd;

    zzje(zziz zziz0, AtomicReference atomicReference0, zzm zzm0, boolean z) {
    }

    @Override
    public final void run() {
        zzfb zzfb0;
        AtomicReference atomicReference0 = this.zza;
        __monitor_enter(atomicReference0);
        try {
            zzfb0 = zziz.zzd(this.zzd);
            if(zzfb0 != null) {
                goto label_8;
            }
            this.zzd.zzr().zzf().zza("Failed to get all user properties; not connected to service");
        }
        catch(RemoteException remoteException0) {
            goto label_13;
        }
        catch(Throwable throwable0) {
            goto label_18;
        }
        try {
            this.zza.notify();
            __monitor_exit(atomicReference0);
        }
        catch(Throwable throwable1) {
            goto label_25;
        }
        return;
        try {
        label_8:
            List list0 = zzfb0.zza(this.zzb, this.zzc);
            this.zza.set(list0);
            zziz.zze(this.zzd);
            goto label_20;
        }
        catch(RemoteException remoteException0) {
        }
        catch(Throwable throwable0) {
            goto label_18;
        }
        try {
        label_13:
            this.zzd.zzr().zzf().zza("Failed to get all user properties; remote exception", remoteException0);
        }
        catch(Throwable throwable0) {
            goto label_18;
        }
        try {
            this.zza.notify();
            __monitor_exit(atomicReference0);
            return;
        label_18:
            this.zza.notify();
            throw throwable0;
        label_20:
            this.zza.notify();
            __monitor_exit(atomicReference0);
            return;
        label_25:
            __monitor_exit(atomicReference0);
        }
        catch(Throwable throwable1) {
            goto label_25;
        }
        throw throwable1;
    }
}

