package com.google.android.gms.tasks;

import java.util.concurrent.Executor;

final class zzo implements OnCanceledListener, OnFailureListener, OnSuccessListener, zzq {
    private final Executor zzd;
    private final zzu zzf;
    private final SuccessContinuation zzr;

    public zzo(Executor executor0, SuccessContinuation successContinuation0, zzu zzu0) {
        this.zzd = executor0;
        this.zzr = successContinuation0;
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
    }

    static SuccessContinuation zza(zzo zzo0) {
    }
}

