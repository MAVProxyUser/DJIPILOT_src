package com.google.android.gms.common.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.Api.SimpleClient;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;

public class SimpleClientAdapter extends GmsClient {
    private final SimpleClient zapg;

    public SimpleClientAdapter(Context context0, Looper looper0, int v, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0, ClientSettings clientSettings0, SimpleClient api$SimpleClient0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    protected IInterface createServiceInterface(IBinder iBinder0) {
    }

    public SimpleClient getClient() {
    }

    @Override  // com.google.android.gms.common.internal.GmsClient
    public int getMinApkVersion() {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    protected String getServiceDescriptor() {
        return this.zapg.getServiceDescriptor();
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    protected String getStartServiceAction() {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    protected void onSetConnectState(int v, IInterface iInterface0) {
    }
}

