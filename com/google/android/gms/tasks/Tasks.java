package com.google.android.gms.tasks;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class Tasks {
    static final class zza implements zzb {
        private final CountDownLatch zzaf;

        private zza() {
        }

        zza(zzv zzv0) {
        }

        public final void await() throws InterruptedException {
        }

        public final boolean await(long v, TimeUnit timeUnit0) throws InterruptedException {
        }

        @Override  // com.google.android.gms.tasks.OnCanceledListener
        public final void onCanceled() {
            this.zzaf.countDown();
        }

        @Override  // com.google.android.gms.tasks.OnFailureListener
        public final void onFailure(Exception exception0) {
        }

        @Override  // com.google.android.gms.tasks.OnSuccessListener
        public final void onSuccess(Object object0) {
        }
    }

    interface zzb extends OnCanceledListener, OnFailureListener, OnSuccessListener {
    }

    static final class zzc implements zzb {
        private final Object mLock;
        private final zzu zza;
        private Exception zzab;
        private final int zzag;
        private int zzah;
        private int zzai;
        private int zzaj;
        private boolean zzak;

        public zzc(int v, zzu zzu0) {
        }

        @Override  // com.google.android.gms.tasks.OnCanceledListener
        public final void onCanceled() {
        }

        @Override  // com.google.android.gms.tasks.OnFailureListener
        public final void onFailure(Exception exception0) {
        }

        @Override  // com.google.android.gms.tasks.OnSuccessListener
        public final void onSuccess(Object object0) {
            Object object1 = this.mLock;
            synchronized(object1) {
                ++this.zzah;
                this.zzf();
                return;
            }
        }

        private final void zzf() {
        }
    }

    public static Object await(Task task0) throws ExecutionException, InterruptedException {
        Preconditions.checkNotMainThread();
        Preconditions.checkNotNull(task0, "Task must not be null");
        if(task0.isComplete()) {
            return Tasks.zzb(task0);
        }
        zza tasks$zza0 = new zza(null);
        Tasks.zza(task0, tasks$zza0);
        tasks$zza0.await();
        return Tasks.zzb(task0);
    }

    public static Object await(Task task0, long v, TimeUnit timeUnit0) throws ExecutionException, InterruptedException, TimeoutException {
    }

    public static Task call(Callable callable0) {
        return Tasks.call(TaskExecutors.MAIN_THREAD, callable0);
    }

    public static Task call(Executor executor0, Callable callable0) {
    }

    public static Task forCanceled() {
    }

    public static Task forException(Exception exception0) {
    }

    public static Task forResult(Object object0) {
    }

    public static Task whenAll(Collection collection0) {
    }

    public static Task whenAll(Task[] arr_task) {
        return arr_task.length == 0 ? Tasks.forResult(null) : Tasks.whenAll(Arrays.asList(arr_task));
    }

    public static Task whenAllComplete(Collection collection0) {
    }

    public static Task whenAllComplete(Task[] arr_task) {
    }

    public static Task whenAllSuccess(Collection collection0) {
        return Tasks.whenAll(collection0).continueWith(new zzw(collection0));
    }

    public static Task whenAllSuccess(Task[] arr_task) {
    }

    private static void zza(Task task0, zzb tasks$zzb0) {
        task0.addOnSuccessListener(TaskExecutors.zzw, tasks$zzb0);
        task0.addOnFailureListener(TaskExecutors.zzw, tasks$zzb0);
        task0.addOnCanceledListener(TaskExecutors.zzw, tasks$zzb0);
    }

    private static Object zzb(Task task0) throws ExecutionException {
        if(task0.isSuccessful()) {
            return task0.getResult();
        }
        if(task0.isCanceled()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task0.getException());
    }
}

