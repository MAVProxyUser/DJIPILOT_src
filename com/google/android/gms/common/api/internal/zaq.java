package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;

public final class zaq implements ConnectionCallbacks, OnConnectionFailedListener {
    public final Api mApi;
    private final boolean zaec;
    private zar zaed;

    public zaq(Api api0, boolean z) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
    public final void onConnected(Bundle bundle0) {
        this.zav();
        this.zaed.onConnected(bundle0);
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult0) {
        this.zav();
        this.zaed.zaa(connectionResult0, this.mApi, this.zaec);
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
    public final void onConnectionSuspended(int v) {
    }

    public final void zaa(zar zar0) {
    }

    private final void zav() {
    }
}

