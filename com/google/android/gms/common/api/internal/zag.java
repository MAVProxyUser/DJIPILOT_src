package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zag extends zac {
    private final TaskCompletionSource zacn;
    private final TaskApiCall zacr;
    private final StatusExceptionMapper zacs;

    public zag(int v, TaskApiCall taskApiCall0, TaskCompletionSource taskCompletionSource0, StatusExceptionMapper statusExceptionMapper0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zab
    public final void zaa(Status status0) {
        Exception exception0 = this.zacs.getException(status0);
        this.zacn.trySetException(exception0);
    }

    @Override  // com.google.android.gms.common.api.internal.zab
    public final void zaa(zaa googleApiManager$zaa0) throws DeadObjectException {
    }

    @Override  // com.google.android.gms.common.api.internal.zab
    public final void zaa(zaab zaab0, boolean z) {
    }

    @Override  // com.google.android.gms.common.api.internal.zab
    public final void zaa(RuntimeException runtimeException0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zac
    public final Feature[] zab(zaa googleApiManager$zaa0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zac
    public final boolean zac(zaa googleApiManager$zaa0) {
    }
}

