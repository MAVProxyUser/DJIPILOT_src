package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api.Client;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;
import java.util.Set;

public abstract class GmsClient extends BaseGmsClient implements Client, GmsClientEventState {
    private final Set mScopes;
    private final ClientSettings zaet;
    private final Account zax;

    protected GmsClient(Context context0, Handler handler0, int v, ClientSettings clientSettings0) {
        this(context0, handler0, GmsClientSupervisor.getInstance(context0), GoogleApiAvailability.getInstance(), v, clientSettings0, null, null);
    }

    protected GmsClient(Context context0, Handler handler0, GmsClientSupervisor gmsClientSupervisor0, GoogleApiAvailability googleApiAvailability0, int v, ClientSettings clientSettings0, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    protected GmsClient(Context context0, Looper looper0, int v, ClientSettings clientSettings0) {
    }

    protected GmsClient(Context context0, Looper looper0, int v, ClientSettings clientSettings0, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
        this(context0, looper0, GmsClientSupervisor.getInstance(context0), GoogleApiAvailability.getInstance(), v, clientSettings0, ((ConnectionCallbacks)Preconditions.checkNotNull(googleApiClient$ConnectionCallbacks0)), ((OnConnectionFailedListener)Preconditions.checkNotNull(googleApiClient$OnConnectionFailedListener0)));
    }

    protected GmsClient(Context context0, Looper looper0, GmsClientSupervisor gmsClientSupervisor0, GoogleApiAvailability googleApiAvailability0, int v, ClientSettings clientSettings0, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public final Account getAccount() {
    }

    protected final ClientSettings getClientSettings() {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api$Client
    public int getMinApkVersion() {
    }

    @Override  // com.google.android.gms.common.api.Api$Client
    public Feature[] getRequiredFeatures() {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    protected final Set getScopes() {
    }

    protected Set validateScopes(Set set0) {
    }

    private static BaseConnectionCallbacks zaa(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    private static BaseOnConnectionFailedListener zaa(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    private final Set zaa(Set set0) {
    }
}

