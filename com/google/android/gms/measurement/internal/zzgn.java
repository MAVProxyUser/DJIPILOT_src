package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.BlockingQueue;

final class zzgn extends Thread {
    private final Object zza;
    private final BlockingQueue zzb;
    private boolean zzc;
    private final zzgj zzd;

    public zzgn(zzgj zzgj0, String s, BlockingQueue blockingQueue0) {
        this.zzd = zzgj0;
        super();
        this.zzc = false;
        Preconditions.checkNotNull(s);
        Preconditions.checkNotNull(blockingQueue0);
        this.zza = new Object();
        this.zzb = blockingQueue0;
        this.setName(s);
    }

    @Override
    public final void run() {
    }

    private final void zza(InterruptedException interruptedException0) {
    }

    public final void zza() {
    }

    private final void zzb() {
    }
}

