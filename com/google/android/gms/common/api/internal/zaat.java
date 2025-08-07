package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;

final class zaat implements ConnectionCallbacks, OnConnectionFailedListener {
    private final zaak zagj;

    private zaat(zaak zaak0) {
    }

    zaat(zaak zaak0, zaal zaal0) {
        this(zaak0);
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
    public final void onConnected(Bundle bundle0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
    public final void onConnectionSuspended(int v) {
    }
}

