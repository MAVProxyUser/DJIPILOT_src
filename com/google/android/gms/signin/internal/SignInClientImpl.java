package com.google.android.gms.signin.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;
import com.google.android.gms.common.internal.BaseGmsClient.LegacyClientCallbackAdapter;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.signin.SignInOptions;
import com.google.android.gms.signin.zad;

public class SignInClientImpl extends GmsClient implements zad {
    private final ClientSettings zaet;
    private Integer zaoe;
    private final boolean zasb;
    private final Bundle zasc;

    private SignInClientImpl(Context context0, Looper looper0, boolean z, ClientSettings clientSettings0, Bundle bundle0, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    public SignInClientImpl(Context context0, Looper looper0, boolean z, ClientSettings clientSettings0, SignInOptions signInOptions0, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
        this(context0, looper0, true, clientSettings0, SignInClientImpl.createBundleFromClientSettings(clientSettings0), googleApiClient$ConnectionCallbacks0, googleApiClient$OnConnectionFailedListener0);
    }

    @Override  // com.google.android.gms.signin.zad
    public final void connect() {
        this.connect(new LegacyClientCallbackAdapter(this));
    }

    public static Bundle createBundleFromClientSettings(ClientSettings clientSettings0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public IInterface createServiceInterface(IBinder iBinder0) {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public Bundle getGetServiceRequestExtraArgs() {
        if(!"com.dji.industry.pilot".equals(this.zaet.getRealClientPackageName())) {
            this.zasc.putString("com.google.android.gms.signin.internal.realClientPackageName", this.zaet.getRealClientPackageName());
        }
        return this.zasc;
    }

    @Override  // com.google.android.gms.common.internal.GmsClient, com.google.android.gms.common.api.Api$Client
    public int getMinApkVersion() {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public String getServiceDescriptor() {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient
    public String getStartServiceAction() {
    }

    @Override  // com.google.android.gms.common.internal.BaseGmsClient, com.google.android.gms.common.api.Api$Client
    public boolean requiresSignIn() {
    }

    @Override  // com.google.android.gms.signin.zad
    public final void zaa(IAccountAccessor iAccountAccessor0, boolean z) {
    }

    @Override  // com.google.android.gms.signin.zad
    public final void zaa(com.google.android.gms.signin.internal.zad zad0) {
    }

    @Override  // com.google.android.gms.signin.zad
    public final void zacw() {
    }
}

