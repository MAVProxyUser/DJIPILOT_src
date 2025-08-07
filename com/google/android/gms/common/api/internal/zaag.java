package com.google.android.gms.common.api.internal;

import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

public class zaag extends GoogleApiClient {
    private final String zafs;

    public zaag(String s) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public ConnectionResult blockingConnect() {
        throw new UnsupportedOperationException(this.zafs);
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public ConnectionResult blockingConnect(long v, TimeUnit timeUnit0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public PendingResult clearDefaultAccountAndReconnect() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public void connect() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public void disconnect() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
        throw new UnsupportedOperationException(this.zafs);
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public ConnectionResult getConnectionResult(Api api0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public boolean hasConnectedApi(Api api0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnected() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnecting() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnectionCallbacksRegistered(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public boolean isConnectionFailedListenerRegistered(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public void reconnect() {
        throw new UnsupportedOperationException(this.zafs);
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public void registerConnectionCallbacks(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public void registerConnectionFailedListener(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public void stopAutoManage(FragmentActivity fragmentActivity0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public void unregisterConnectionCallbacks(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public void unregisterConnectionFailedListener(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }
}

