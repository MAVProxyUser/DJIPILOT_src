package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public final class GmsClientEventManager implements Handler.Callback {
    public interface GmsClientEventState {
        Bundle getConnectionHint();

        boolean isConnected();
    }

    private final Handler mHandler;
    private final Object mLock;
    private final GmsClientEventState zaol;
    private final ArrayList zaom;
    private final ArrayList zaon;
    private final ArrayList zaoo;
    private volatile boolean zaop;
    private final AtomicInteger zaoq;
    private boolean zaor;

    public GmsClientEventManager(Looper looper0, GmsClientEventState gmsClientEventManager$GmsClientEventState0) {
    }

    public final boolean areCallbacksEnabled() {
    }

    public final void disableCallbacks() {
        this.zaop = false;
        this.zaoq.incrementAndGet();
    }

    public final void enableCallbacks() {
        this.zaop = true;
    }

    @Override  // android.os.Handler$Callback
    public final boolean handleMessage(Message message0) {
    }

    public final boolean isConnectionCallbacksRegistered(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    public final boolean isConnectionFailedListenerRegistered(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
        Preconditions.checkNotNull(googleApiClient$OnConnectionFailedListener0);
        Object object0 = this.mLock;
        synchronized(object0) {
            return this.zaoo.contains(googleApiClient$OnConnectionFailedListener0);
        }
    }

    public final void onConnectionFailure(ConnectionResult connectionResult0) {
    }

    protected final void onConnectionSuccess() {
    }

    public final void onConnectionSuccess(Bundle bundle0) {
    }

    public final void onUnintentionalDisconnection(int v) {
    }

    public final void registerConnectionCallbacks(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    public final void registerConnectionFailedListener(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    public final void unregisterConnectionCallbacks(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    public final void unregisterConnectionFailedListener(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }
}

