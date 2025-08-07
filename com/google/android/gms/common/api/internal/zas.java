package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api.AbstractClientBuilder;
import com.google.android.gms.common.api.Api.AnyClientKey;
import com.google.android.gms.common.api.Api.Client;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

final class zas implements zabs {
    private final Context mContext;
    private final Looper zabj;
    private final zaaw zaee;
    private final zabe zaef;
    private final zabe zaeg;
    private final Map zaeh;
    private final Set zaei;
    private final Client zaej;
    private Bundle zaek;
    private ConnectionResult zael;
    private ConnectionResult zaem;
    private boolean zaen;
    private final Lock zaeo;
    private int zaep;

    private zas(Context context0, zaaw zaaw0, Lock lock0, Looper looper0, GoogleApiAvailabilityLight googleApiAvailabilityLight0, Map map0, Map map1, ClientSettings clientSettings0, AbstractClientBuilder api$AbstractClientBuilder0, Client api$Client0, ArrayList arrayList0, ArrayList arrayList1, Map map2, Map map3) {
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

    static ConnectionResult zaa(zas zas0, ConnectionResult connectionResult0) {
    }

    public static zas zaa(Context context0, zaaw zaaw0, Lock lock0, Looper looper0, GoogleApiAvailabilityLight googleApiAvailabilityLight0, Map map0, ClientSettings clientSettings0, Map map1, AbstractClientBuilder api$AbstractClientBuilder0, ArrayList arrayList0) {
    }

    private final void zaa(int v, boolean z) {
    }

    private final void zaa(Bundle bundle0) {
    }

    private final void zaa(ConnectionResult connectionResult0) {
    }

    static void zaa(zas zas0, int v, boolean z) {
        zas0.zaa(v, z);
    }

    static void zaa(zas zas0, Bundle bundle0) {
    }

    private final boolean zaa(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
        AnyClientKey api$AnyClientKey0 = baseImplementation$ApiMethodImpl0.getClientKey();
        Preconditions.checkArgument(this.zaeh.containsKey(api$AnyClientKey0), "GoogleApiClient is not configured to use the API required for this call.");
        return ((zabe)this.zaeh.get(api$AnyClientKey0)).equals(this.zaeg);
    }

    static boolean zaa(zas zas0, boolean z) {
    }

    private final PendingIntent zaaa() {
    }

    static void zab(zas zas0) {
    }

    private static boolean zab(ConnectionResult connectionResult0) {
        return connectionResult0 != null && (connectionResult0.isSuccess());
    }

    static boolean zac(zas zas0) {
    }

    static ConnectionResult zad(zas zas0) {
        return zas0.zaem;
    }

    static zabe zae(zas zas0) {
    }

    static zabe zaf(zas zas0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final void zaw() {
        this.zaef.zaw();
        this.zaeg.zaw();
    }

    private final void zax() {
        if(zas.zab(this.zael)) {
            if((zas.zab(this.zaem)) || (this.zaz())) {
                goto label_10;
            }
            ConnectionResult connectionResult0 = this.zaem;
            if(connectionResult0 != null) {
                if(this.zaep == 1) {
                    this.zay();
                    return;
                }
                this.zaa(connectionResult0);
                this.zaef.disconnect();
                return;
            label_10:
                switch(this.zaep) {
                    case 1: {
                        this.zay();
                        break;
                    }
                    case 2: {
                        this.zaee.zab(this.zaek);
                        this.zay();
                        break;
                    }
                    default: {
                        Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                    }
                }
                this.zaep = 0;
                return;
            }
        }
        else {
            if(this.zael != null && (zas.zab(this.zaem))) {
                this.zaeg.disconnect();
                this.zaa(this.zael);
                return;
            }
            ConnectionResult connectionResult1 = this.zael;
            if(connectionResult1 != null && this.zaem != null) {
                if(this.zaeg.zahs < this.zaef.zahs) {
                    connectionResult1 = this.zaem;
                }
                this.zaa(connectionResult1);
            }
        }
    }

    private final void zay() {
    }

    private final boolean zaz() {
    }
}

