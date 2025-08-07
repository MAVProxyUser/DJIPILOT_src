package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api.AbstractClientBuilder;
import com.google.android.gms.common.api.Api.AnyClientKey;
import com.google.android.gms.common.api.Api.Client;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClientEventManager.GmsClientEventState;
import com.google.android.gms.common.internal.GmsClientEventManager;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.service.Common;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

public final class zaaw extends GoogleApiClient implements zabt {
    private final Context mContext;
    private final Looper zabj;
    private final int zacb;
    private final GoogleApiAvailability zacd;
    private final AbstractClientBuilder zace;
    private boolean zach;
    private final Lock zaeo;
    private final ClientSettings zaet;
    private final Map zaew;
    final Queue zafc;
    private final GmsClientEventManager zags;
    private zabs zagt;
    private volatile boolean zagu;
    private long zagv;
    private long zagw;
    private final zabb zagx;
    private zabq zagy;
    final Map zagz;
    Set zaha;
    private final ListenerHolders zahb;
    private final ArrayList zahc;
    private Integer zahd;
    Set zahe;
    final zacp zahf;
    private final GmsClientEventState zahg;

    public zaaw(Context context0, Lock lock0, Looper looper0, ClientSettings clientSettings0, GoogleApiAvailability googleApiAvailability0, AbstractClientBuilder api$AbstractClientBuilder0, Map map0, List list0, List list1, Map map1, int v, int v1, ArrayList arrayList0, boolean z) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final ConnectionResult blockingConnect() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final ConnectionResult blockingConnect(long v, TimeUnit timeUnit0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final PendingResult clearDefaultAccountAndReconnect() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void connect() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void connect(int v) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void disconnect() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final ApiMethodImpl enqueue(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final ApiMethodImpl execute(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
        ApiMethodImpl baseImplementation$ApiMethodImpl2;
        Preconditions.checkArgument(baseImplementation$ApiMethodImpl0.getClientKey() != null, "This task can not be executed (it\'s probably a Batch or malformed)");
        Preconditions.checkArgument(this.zagz.containsKey(baseImplementation$ApiMethodImpl0.getClientKey()), "GoogleApiClient is not configured to use " + (baseImplementation$ApiMethodImpl0.getApi() == null ? "the API" : baseImplementation$ApiMethodImpl0.getApi().getName()) + " required for this call.");
        this.zaeo.lock();
        try {
            if(this.zagt == null) {
                throw new IllegalStateException("GoogleApiClient is not connected yet.");
            }
            if(!this.zagu) {
                goto label_13;
            }
            this.zafc.add(baseImplementation$ApiMethodImpl0);
            while(true) {
            label_6:
                if(this.zafc.isEmpty()) {
                    goto label_11;
                }
                ApiMethodImpl baseImplementation$ApiMethodImpl1 = (ApiMethodImpl)this.zafc.remove();
                this.zahf.zab(baseImplementation$ApiMethodImpl1);
                baseImplementation$ApiMethodImpl1.setFailedResult(Status.RESULT_INTERNAL_ERROR);
            }
        }
        catch(Throwable throwable0) {
            this.zaeo.unlock();
            throw throwable0;
        }
        goto label_6;
    label_11:
        this.zaeo.unlock();
        return baseImplementation$ApiMethodImpl0;
        try {
        label_13:
            baseImplementation$ApiMethodImpl2 = this.zagt.execute(baseImplementation$ApiMethodImpl0);
        }
        catch(Throwable throwable0) {
            this.zaeo.unlock();
            throw throwable0;
        }
        this.zaeo.unlock();
        return baseImplementation$ApiMethodImpl2;
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final Client getClient(AnyClientKey api$AnyClientKey0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final ConnectionResult getConnectionResult(Api api0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final Context getContext() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final Looper getLooper() {
        return this.zabj;
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final boolean hasApi(Api api0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final boolean hasConnectedApi(Api api0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnected() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnecting() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnectionCallbacksRegistered(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final boolean isConnectionFailedListenerRegistered(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final boolean maybeSignIn(SignInConnectionListener signInConnectionListener0) {
        return this.zagt != null && (this.zagt.maybeSignIn(signInConnectionListener0));
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void maybeSignOut() {
        zabs zabs0 = this.zagt;
        if(zabs0 != null) {
            zabs0.maybeSignOut();
        }
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void reconnect() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void registerConnectionCallbacks(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void registerConnectionFailedListener(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final ListenerHolder registerListener(Object object0) {
        ListenerHolder listenerHolder0;
        this.zaeo.lock();
        try {
            listenerHolder0 = this.zahb.zaa(object0, this.zabj, "NO_TYPE");
        }
        catch(Throwable throwable0) {
            this.zaeo.unlock();
            throw throwable0;
        }
        this.zaeo.unlock();
        return listenerHolder0;
    }

    private final void resume() {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void stopAutoManage(FragmentActivity fragmentActivity0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void unregisterConnectionCallbacks(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void unregisterConnectionFailedListener(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
        this.zags.unregisterConnectionFailedListener(googleApiClient$OnConnectionFailedListener0);
    }

    public static int zaa(Iterable iterable0, boolean z) {
        int v = 0;
        int v1 = 0;
        for(Object object0: iterable0) {
            if(((Client)object0).requiresSignIn()) {
                v = 1;
            }
            if(!((Client)object0).providesSignIn()) {
                continue;
            }
            v1 = 1;
        }
        if(v != 0) {
            return v1 == 0 || !z ? 1 : 2;
        }
        return 3;
    }

    private final void zaa(GoogleApiClient googleApiClient0, StatusPendingResult statusPendingResult0, boolean z) {
        Common.zapi.zaa(googleApiClient0).setResultCallback(new zaba(this, statusPendingResult0, z, googleApiClient0));
    }

    static void zaa(zaaw zaaw0) {
    }

    static void zaa(zaaw zaaw0, GoogleApiClient googleApiClient0, StatusPendingResult statusPendingResult0, boolean z) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void zaa(zacm zacm0) {
    }

    private final void zaau() {
        this.zags.enableCallbacks();
        this.zagt.connect();
    }

    private final void zaav() {
        this.zaeo.lock();
        try {
            if(this.zaaw()) {
                this.zaau();
            }
        }
        catch(Throwable throwable0) {
            this.zaeo.unlock();
            throw throwable0;
        }
        this.zaeo.unlock();
    }

    final boolean zaaw() {
    }

    final boolean zaax() {
    }

    final String zaay() {
    }

    static void zab(zaaw zaaw0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabt
    public final void zab(int v, boolean z) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabt
    public final void zab(Bundle bundle0) {
    }

    @Override  // com.google.android.gms.common.api.GoogleApiClient
    public final void zab(zacm zacm0) {
    }

    static Context zac(zaaw zaaw0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabt
    public final void zac(ConnectionResult connectionResult0) {
    }

    private final void zae(int v) {
    }

    private static String zaf(int v) {
        switch(v) {
            case 1: {
                return "SIGN_IN_MODE_REQUIRED";
            }
            case 2: {
                return "SIGN_IN_MODE_OPTIONAL";
            }
            case 3: {
                return "SIGN_IN_MODE_NONE";
            }
            default: {
                return "UNKNOWN";
            }
        }
    }
}

