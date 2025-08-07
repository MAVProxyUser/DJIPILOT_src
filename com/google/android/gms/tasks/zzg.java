package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzg implements zzq {
    private final Object mLock;
    private final Executor zzd;
    private OnCanceledListener zzj;

    public zzg(Executor executor0, OnCanceledListener onCanceledListener0) {
    }

    @Override  // com.google.android.gms.tasks.zzq
    public final void cancel() {
    }

    @Override  // com.google.android.gms.tasks.zzq
    public final void onComplete(Task task0) {
    }

    static Object zza(zzg zzg0) {
        return zzg0.mLock;
    }

    static OnCanceledListener zzb(zzg zzg0) {
        return zzg0.zzj;
    }
}

