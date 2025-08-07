package com.google.android.gms.common.api.internal;

import android.app.Activity;
import androidx.collection.ArraySet;
import com.google.android.gms.common.ConnectionResult;

public class zaae extends zal {
    private GoogleApiManager zabm;
    private final ArraySet zafp;

    private zaae(LifecycleFragment lifecycleFragment0) {
    }

    @Override  // com.google.android.gms.common.api.internal.LifecycleCallback
    public void onResume() {
    }

    @Override  // com.google.android.gms.common.api.internal.zal
    public void onStart() {
    }

    @Override  // com.google.android.gms.common.api.internal.zal
    public void onStop() {
        super.onStop();
        this.zabm.zab(this);
    }

    public static void zaa(Activity activity0, GoogleApiManager googleApiManager0, zai zai0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zal
    protected final void zaa(ConnectionResult connectionResult0, int v) {
    }

    final ArraySet zaaj() {
    }

    private final void zaak() {
    }

    @Override  // com.google.android.gms.common.api.internal.zal
    protected final void zao() {
    }
}

