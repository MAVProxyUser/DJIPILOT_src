package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IInterface;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;

public abstract class LegacyInternalGmsClient extends GmsClient {
    private final GmsClientEventManager zags;

    public LegacyInternalGmsClient(Context context0, int v, ClientSettings clientSettings0, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public void checkAvailabilityAndConnect() {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api$Client
    public void disconnect() {
        this.zags.disableCallbacks();
        super.disconnect();
    }

    @Override  // com.google.android.gms.common.internal.GmsClient
    public int getMinApkVersion() {
        return super.getMinApkVersion();
    }

    public boolean isConnectionCallbacksRegistered(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    public boolean isConnectionFailedListenerRegistered(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public void onConnectedLocked(IInterface iInterface0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public void onConnectionFailed(ConnectionResult connectionResult0) {
        super.onConnectionFailed(connectionResult0);
        this.zags.onConnectionFailure(connectionResult0);
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public void onConnectionSuspended(int v) {
    }

    public void registerConnectionCallbacks(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
        this.zags.registerConnectionCallbacks(googleApiClient$ConnectionCallbacks0);
    }

    public void registerConnectionFailedListener(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    public void unregisterConnectionCallbacks(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    public void unregisterConnectionFailedListener(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
        this.zags.unregisterConnectionFailedListener(googleApiClient$OnConnectionFailedListener0);
    }
}

