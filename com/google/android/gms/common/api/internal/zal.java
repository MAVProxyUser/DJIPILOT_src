package com.google.android.gms.common.api.internal;

import android.content.DialogInterface.OnCancelListener;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.concurrent.atomic.AtomicReference;

public abstract class zal extends LifecycleCallback implements DialogInterface.OnCancelListener {
    protected volatile boolean mStarted;
    protected final GoogleApiAvailability zacd;
    protected final AtomicReference zadf;
    private final Handler zadg;

    protected zal(LifecycleFragment lifecycleFragment0) {
    }

    private zal(LifecycleFragment lifecycleFragment0, GoogleApiAvailability googleApiAvailability0) {
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onActivityResult(int v, int v1, Intent intent0) {
    }

    @Override  // android.content.DialogInterface$OnCancelListener
    public void onCancel(DialogInterface dialogInterface0) {
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        zam zam0 = (zam)this.zadf.get();
        if(zam0 != null) {
            bundle0.putBoolean("resolving_error", true);
            bundle0.putInt("failed_client_id", zam0.zar());
            bundle0.putInt("failed_status", zam0.getConnectionResult().getErrorCode());
            bundle0.putParcelable("failed_resolution", zam0.getConnectionResult().getResolution());
        }
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStart() {
        super.onStart();
        this.mStarted = true;
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onStop() {
        super.onStop();
        this.mStarted = false;
    }

    private static int zaa(zam zam0) {
        return zam0 == null ? -1 : zam0.zar();
    }

    protected abstract void zaa(ConnectionResult arg1, int arg2);

    public final void zab(ConnectionResult connectionResult0, int v) {
    }

    protected abstract void zao();

    protected final void zaq() {
    }
}

