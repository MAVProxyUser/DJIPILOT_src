package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzk implements zzq {
    private final Object mLock;
    private final Executor zzd;
    private OnFailureListener zzn;

    public zzk(Executor executor0, OnFailureListener onFailureListener0) {
        this.mLock = new Object();
        this.zzd = executor0;
        this.zzn = onFailureListener0;
    }

    @Override  // com.google.android.gms.tasks.zzq
    public final void cancel() {
    }

    @Override  // com.google.android.gms.tasks.zzq
    public final void onComplete(Task task0) {
    }

    static Object zza(zzk zzk0) {
    }

    static OnFailureListener zzb(zzk zzk0) {
    }
}

