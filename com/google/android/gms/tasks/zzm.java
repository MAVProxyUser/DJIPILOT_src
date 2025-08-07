package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzm implements zzq {
    private final Object mLock;
    private final Executor zzd;
    private OnSuccessListener zzp;

    public zzm(Executor executor0, OnSuccessListener onSuccessListener0) {
    }

    @Override  // com.google.android.gms.tasks.zzq
    public final void cancel() {
    }

    @Override  // com.google.android.gms.tasks.zzq
    public final void onComplete(Task task0) {
        if(task0.isSuccessful()) {
            Object object0 = this.mLock;
            synchronized(object0) {
                if(this.zzp == null) {
                    return;
                }
            }
            zzn zzn0 = new zzn(this, task0);
            this.zzd.execute(zzn0);
            return;
        }
    }

    static Object zza(zzm zzm0) {
    }

    static OnSuccessListener zzb(zzm zzm0) {
    }
}

