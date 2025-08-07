package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api.AbstractClientBuilder;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public final class zabe implements zabs, zar {
    private final Context mContext;
    private final AbstractClientBuilder zace;
    final zaaw zaee;
    private final Lock zaeo;
    private final ClientSettings zaet;
    private final Map zaew;
    private final GoogleApiAvailabilityLight zaey;
    final Map zagz;
    private final Condition zahn;
    private final zabg zaho;
    final Map zahp;
    private volatile zabd zahq;
    private ConnectionResult zahr;
    int zahs;
    final zabt zaht;

    public zabe(Context context0, zaaw zaaw0, Lock lock0, Looper looper0, GoogleApiAvailabilityLight googleApiAvailabilityLight0, Map map0, ClientSettings clientSettings0, Map map1, AbstractClientBuilder api$AbstractClientBuilder0, ArrayList arrayList0, zabt zabt0) {
        this.zahp = new HashMap();
        this.zahr = null;
        this.mContext = context0;
        this.zaeo = lock0;
        this.zaey = googleApiAvailabilityLight0;
        this.zagz = map0;
        this.zaet = clientSettings0;
        this.zaew = map1;
        this.zace = api$AbstractClientBuilder0;
        this.zaee = zaaw0;
        this.zaht = zabt0;
        int v = arrayList0.size();
        int v1 = 0;
        while(v1 < v) {
            Object object0 = arrayList0.get(v1);
            ++v1;
            ((zaq)object0).zaa(this);
        }
        this.zaho = new zabg(this, looper0);
        this.zahn = lock0.newCondition();
        this.zahq = new zaav(this);
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final ConnectionResult blockingConnect() {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final ConnectionResult blockingConnect(long v, TimeUnit timeUnit0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final void connect() {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final void disconnect() {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final ApiMethodImpl enqueue(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final ApiMethodImpl execute(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final ConnectionResult getConnectionResult(Api api0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final boolean isConnected() {
        return this.zahq instanceof zaah;
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final boolean isConnecting() {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final boolean maybeSignIn(SignInConnectionListener signInConnectionListener0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final void maybeSignOut() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
    public final void onConnected(Bundle bundle0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
    public final void onConnectionSuspended(int v) {
        this.zaeo.lock();
        try {
            this.zahq.onConnectionSuspended(v);
        }
        catch(Throwable throwable0) {
            this.zaeo.unlock();
            throw throwable0;
        }
        this.zaeo.unlock();
    }

    static Lock zaa(zabe zabe0) {
        return zabe0.zaeo;
    }

    @Override  // com.google.android.gms.common.api.internal.zar
    public final void zaa(ConnectionResult connectionResult0, Api api0, boolean z) {
    }

    final void zaa(zabf zabf0) {
    }

    final void zaaz() {
    }

    static zabd zab(zabe zabe0) {
    }

    final void zab(RuntimeException runtimeException0) {
    }

    final void zaba() {
    }

    final void zaf(ConnectionResult connectionResult0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final void zaw() {
    }
}

