package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

final class zzii implements Runnable {
    private final AtomicReference zza;
    private final zzhr zzb;

    zzii(zzhr zzhr0, AtomicReference atomicReference0) {
    }

    @Override
    public final void run() {
        AtomicReference atomicReference0 = this.zza;
        __monitor_enter(atomicReference0);
        try {
            Integer integer0 = this.zzb.zzt().zzb(this.zzb.zzg().zzab(), zzap.zzam);
            this.zza.set(integer0);
            goto label_8;
        }
        catch(Throwable throwable0) {
            try {
                this.zza.notify();
                throw throwable0;
            label_8:
                this.zza.notify();
                __monitor_exit(atomicReference0);
                return;
            label_12:
                __monitor_exit(atomicReference0);
            }
            catch(Throwable throwable1) {
                goto label_12;
            }
        }
        throw throwable1;
    }
}

