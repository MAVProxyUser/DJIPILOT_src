package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api.AbstractClientBuilder;
import com.google.android.gms.common.api.Api.AnyClientKey;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings.OptionalApiSettings;
import com.google.android.gms.common.internal.ClientSettings;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public final class zax implements zabs {
    private final Looper zabj;
    private final GoogleApiManager zabm;
    private final Lock zaeo;
    private final ClientSettings zaet;
    private final Map zaeu;
    private final Map zaev;
    private final Map zaew;
    private final zaaw zaex;
    private final GoogleApiAvailabilityLight zaey;
    private final Condition zaez;
    private final boolean zafa;
    private final boolean zafb;
    private final Queue zafc;
    private boolean zafd;
    private Map zafe;
    private Map zaff;
    private zaaa zafg;
    private ConnectionResult zafh;

    public zax(Context context0, Lock lock0, Looper looper0, GoogleApiAvailabilityLight googleApiAvailabilityLight0, Map map0, ClientSettings clientSettings0, Map map1, AbstractClientBuilder api$AbstractClientBuilder0, ArrayList arrayList0, zaaw zaaw0, boolean z) {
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
        return this.zaa(api0.getClientKey());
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

    private final ConnectionResult zaa(AnyClientKey api$AnyClientKey0) {
    }

    static ConnectionResult zaa(zax zax0, ConnectionResult connectionResult0) {
    }

    static Map zaa(zax zax0, Map map0) {
    }

    static Lock zaa(zax zax0) {
    }

    private final boolean zaa(zaw zaw0, ConnectionResult connectionResult0) {
    }

    static boolean zaa(zax zax0, zaw zaw0, ConnectionResult connectionResult0) {
    }

    static boolean zaa(zax zax0, boolean z) {
    }

    private final boolean zaac() {
    }

    private final void zaad() {
        ClientSettings clientSettings0 = this.zaet;
        if(clientSettings0 == null) {
            this.zaex.zaha = Collections.emptySet();
            return;
        }
        HashSet hashSet0 = new HashSet(clientSettings0.getRequiredScopes());
        Map map0 = this.zaet.getOptionalApiSettings();
        for(Object object0: map0.keySet()) {
            Api api0 = (Api)object0;
            ConnectionResult connectionResult0 = this.getConnectionResult(api0);
            if(connectionResult0 == null || !connectionResult0.isSuccess()) {
                continue;
            }
            hashSet0.addAll(((OptionalApiSettings)map0.get(api0)).mScopes);
        }
        this.zaex.zaha = hashSet0;
    }

    private final void zaae() {
        while(!this.zafc.isEmpty()) {
            this.execute(((ApiMethodImpl)this.zafc.remove()));
        }
        this.zaex.zab(null);
    }

    private final ConnectionResult zaaf() {
    }

    static Map zab(zax zax0, Map map0) {
    }

    private final boolean zab(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    static boolean zab(zax zax0) {
    }

    static Map zac(zax zax0) {
    }

    static Map zad(zax zax0) {
    }

    static boolean zae(zax zax0) {
    }

    static ConnectionResult zaf(zax zax0) {
    }

    static Map zag(zax zax0) {
    }

    static ConnectionResult zah(zax zax0) {
    }

    static void zai(zax zax0) {
    }

    static void zaj(zax zax0) {
    }

    static zaaw zak(zax zax0) {
    }

    static Condition zal(zax zax0) {
        return zax0.zaez;
    }

    static Map zam(zax zax0) {
        return zax0.zaev;
    }

    @Override  // com.google.android.gms.common.api.internal.zabs
    public final void zaw() {
    }
}

