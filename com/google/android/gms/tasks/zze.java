package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zze implements OnCanceledListener, OnFailureListener, OnSuccessListener, zzq {
    private final Executor zzd;
    private final Continuation zze;
    private final zzu zzf;

    public zze(Executor executor0, Continuation continuation0, zzu zzu0) {
        this.zzd = executor0;
        this.zze = continuation0;
        this.zzf = zzu0;
    }

    @Override  // com.google.android.gms.tasks.zzq
    public final void cancel() {
    }

    @Override  // com.google.android.gms.tasks.OnCanceledListener
    public final void onCanceled() {
    }

    @Override  // com.google.android.gms.tasks.zzq
    public final void onComplete(Task task0) {
    }

    @Override  // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exception0) {
    }

    @Override  // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object object0) {
        this.zzf.setResult(object0);
    }

    static Continuation zza(zze zze0) {
    }

    static zzu zzb(zze zze0) {
    }
}

