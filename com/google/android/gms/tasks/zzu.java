package com.google.android.gms.tasks;

import android.app.Activity;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import java.util.List;
import java.util.concurrent.Executor;

final class zzu extends Task {
    static class zza extends LifecycleCallback {
        private final List zzac;

        private zza(LifecycleFragment lifecycleFragment0) {
        }

        @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
        public void onStop() {
        }

        public static zza zza(Activity activity0) {
        }

        public final void zzb(zzq zzq0) {
        }
    }

    private final Object mLock;
    private Object zzaa;
    private Exception zzab;
    private final zzr zzx;
    private boolean zzy;
    private volatile boolean zzz;

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(Activity activity0, OnCanceledListener onCanceledListener0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(OnCanceledListener onCanceledListener0) {
        return this.addOnCanceledListener(TaskExecutors.MAIN_THREAD, onCanceledListener0);
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnCanceledListener(Executor executor0, OnCanceledListener onCanceledListener0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(Activity activity0, OnCompleteListener onCompleteListener0) {
        zzi zzi0 = new zzi(TaskExecutors.MAIN_THREAD, onCompleteListener0);
        this.zzx.zza(zzi0);
        zza.zza(activity0).zzb(zzi0);
        this.zze();
        return this;
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(OnCompleteListener onCompleteListener0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnCompleteListener(Executor executor0, OnCompleteListener onCompleteListener0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(Activity activity0, OnFailureListener onFailureListener0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(OnFailureListener onFailureListener0) {
        return this.addOnFailureListener(TaskExecutors.MAIN_THREAD, onFailureListener0);
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnFailureListener(Executor executor0, OnFailureListener onFailureListener0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(Activity activity0, OnSuccessListener onSuccessListener0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(OnSuccessListener onSuccessListener0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task addOnSuccessListener(Executor executor0, OnSuccessListener onSuccessListener0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task continueWith(Continuation continuation0) {
        return this.continueWith(TaskExecutors.MAIN_THREAD, continuation0);
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task continueWith(Executor executor0, Continuation continuation0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task continueWithTask(Continuation continuation0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task continueWithTask(Executor executor0, Continuation continuation0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Exception getException() {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Object getResult() {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Object getResult(Class class0) throws Throwable {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final boolean isCanceled() {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final boolean isComplete() {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final boolean isSuccessful() {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task onSuccessTask(SuccessContinuation successContinuation0) {
    }

    @Override  // com.google.android.gms.tasks.Task
    public final Task onSuccessTask(Executor executor0, SuccessContinuation successContinuation0) {
    }

    public final void setException(Exception exception0) {
    }

    public final void setResult(Object object0) {
    }

    public final boolean trySetException(Exception exception0) {
    }

    public final boolean trySetResult(Object object0) {
    }

    public final boolean zza() {
    }

    private final void zzb() {
    }

    private final void zzc() {
    }

    private final void zzd() {
    }

    private final void zze() {
    }
}

