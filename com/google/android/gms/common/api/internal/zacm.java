package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import java.lang.ref.WeakReference;

public final class zacm extends TransformedResult implements ResultCallback {
    private final Object zado;
    private final WeakReference zadq;
    private ResultTransform zako;
    private zacm zakp;
    private volatile ResultCallbacks zakq;
    private PendingResult zakr;
    private Status zaks;
    private final zaco zakt;
    private boolean zaku;

    public zacm(WeakReference weakReference0) {
    }

    @Override  // com.google.android.gms.common.api.TransformedResult
    public final void andFinally(ResultCallbacks resultCallbacks0) {
    }

    @Override  // com.google.android.gms.common.api.ResultCallback
    public final void onResult(Result result0) {
        Object object0 = this.zado;
        synchronized(object0) {
            if(!result0.getStatus().isSuccess()) {
                this.zad(result0.getStatus());
                zacm.zab(result0);
            }
            else if(this.zako != null) {
                zacc.zabb().submit(new zacn(this, result0));
            }
            else if(this.zabw()) {
                this.zakq.onSuccess(result0);
            }
            return;
        }
    }

    @Override  // com.google.android.gms.common.api.TransformedResult
    public final TransformedResult then(ResultTransform resultTransform0) {
    }

    static void zaa(zacm zacm0, Result result0) {
        zacm.zab(result0);
    }

    static void zaa(zacm zacm0, Status status0) {
        zacm0.zad(status0);
    }

    public final void zaa(PendingResult pendingResult0) {
    }

    private static void zab(Result result0) {
    }

    private final void zabu() {
    }

    final void zabv() {
    }

    private final boolean zabw() {
    }

    static ResultTransform zac(zacm zacm0) {
    }

    static zaco zad(zacm zacm0) {
        return zacm0.zakt;
    }

    private final void zad(Status status0) {
    }

    static WeakReference zae(zacm zacm0) {
    }

    private final void zae(Status status0) {
    }

    static Object zaf(zacm zacm0) {
        return zacm0.zado;
    }

    static zacm zag(zacm zacm0) {
    }
}

