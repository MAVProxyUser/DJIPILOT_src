package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

abstract class zad extends zac {
    protected final TaskCompletionSource zacn;

    public zad(int v, TaskCompletionSource taskCompletionSource0) {
        super(v);
        this.zacn = taskCompletionSource0;
    }

    @Override  // com.google.android.gms.common.api.internal.zab
    public void zaa(Status status0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zab
    public final void zaa(zaa googleApiManager$zaa0) throws DeadObjectException {
    }

    @Override  // com.google.android.gms.common.api.internal.zab
    public void zaa(zaab zaab0, boolean z) {
    }

    @Override  // com.google.android.gms.common.api.internal.zab
    public void zaa(RuntimeException runtimeException0) {
    }

    protected abstract void zad(zaa arg1) throws RemoteException;
}

