package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api.Client;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zaf extends zad {
    private final RegisterListenerMethod zacp;
    private final UnregisterListenerMethod zacq;

    public zaf(zabw zabw0, TaskCompletionSource taskCompletionSource0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zad
    public final void zaa(Status status0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zad
    public final void zaa(zaab zaab0, boolean z) {
    }

    @Override  // com.google.android.gms.common.api.internal.zad
    public final void zaa(RuntimeException runtimeException0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zac
    public final Feature[] zab(zaa googleApiManager$zaa0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zac
    public final boolean zac(zaa googleApiManager$zaa0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zad
    public final void zad(zaa googleApiManager$zaa0) throws RemoteException {
        Client api$Client0 = googleApiManager$zaa0.zaab();
        this.zacp.registerListener(api$Client0, this.zacn);
        if(this.zacp.getListenerKey() != null) {
            googleApiManager$zaa0.zabk().put(this.zacp.getListenerKey(), new zabw(this.zacp, this.zacq));
        }
    }
}

