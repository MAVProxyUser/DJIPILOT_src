package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api.AbstractClientBuilder;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.signin.internal.zac;
import com.google.android.gms.signin.internal.zaj;
import com.google.android.gms.signin.zad;
import java.util.Set;

public final class zace extends zac implements ConnectionCallbacks, OnConnectionFailedListener {
    private final Context mContext;
    private final Handler mHandler;
    private Set mScopes;
    private final AbstractClientBuilder zaau;
    private ClientSettings zaet;
    private zad zagb;
    private static AbstractClientBuilder zaki;
    private zach zakj;

    static {
    }

    public zace(Context context0, Handler handler0, ClientSettings clientSettings0) {
        this(context0, handler0, clientSettings0, zace.zaki);
    }

    public zace(Context context0, Handler handler0, ClientSettings clientSettings0, AbstractClientBuilder api$AbstractClientBuilder0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
    public final void onConnected(Bundle bundle0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult0) {
        this.zakj.zag(connectionResult0);
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
    public final void onConnectionSuspended(int v) {
    }

    static zach zaa(zace zace0) {
    }

    static void zaa(zace zace0, zaj zaj0) {
        zace0.zac(zaj0);
    }

    public final void zaa(zach zach0) {
    }

    @Override  // com.google.android.gms.signin.internal.zac
    public final void zab(zaj zaj0) {
    }

    public final zad zabq() {
    }

    public final void zabs() {
    }

    private final void zac(zaj zaj0) {
    }
}

