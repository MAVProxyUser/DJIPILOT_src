package com.google.android.gms.tasks;

public class TaskCompletionSource {
    private final zzu zza;

    public TaskCompletionSource() {
    }

    public TaskCompletionSource(CancellationToken cancellationToken0) {
    }

    public Task getTask() {
        return this.zza;
    }

    public void setException(Exception exception0) {
        this.zza.setException(exception0);
    }

    public void setResult(Object object0) {
    }

    public boolean trySetException(Exception exception0) {
    }

    public boolean trySetResult(Object object0) {
    }

    static zzu zza(TaskCompletionSource taskCompletionSource0) {
    }
}

