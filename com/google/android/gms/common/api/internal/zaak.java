package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api.AbstractClientBuilder;
import com.google.android.gms.common.api.Api.AnyClientKey;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings.OptionalApiSettings;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.signin.internal.zaj;
import com.google.android.gms.signin.zad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;

public final class zaak implements zabd {
    private final Context mContext;
    private final AbstractClientBuilder zace;
    private final Lock zaeo;
    private final ClientSettings zaet;
    private final Map zaew;
    private final GoogleApiAvailabilityLight zaey;
    private ConnectionResult zafh;
    private final zabe zaft;
    private int zafw;
    private int zafx;
    private int zafy;
    private final Bundle zafz;
    private final Set zaga;
    private zad zagb;
    private boolean zagc;
    private boolean zagd;
    private boolean zage;
    private IAccountAccessor zagf;
    private boolean zagg;
    private boolean zagh;
    private ArrayList zagi;

    public zaak(zabe zabe0, ClientSettings clientSettings0, Map map0, GoogleApiAvailabilityLight googleApiAvailabilityLight0, AbstractClientBuilder api$AbstractClientBuilder0, Lock lock0, Context context0) {
        this.zafx = 0;
        this.zafz = new Bundle();
        this.zaga = new HashSet();
        this.zagi = new ArrayList();
        this.zaft = zabe0;
        this.zaet = clientSettings0;
        this.zaew = map0;
        this.zaey = googleApiAvailabilityLight0;
        this.zace = api$AbstractClientBuilder0;
        this.zaeo = lock0;
        this.mContext = context0;
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final void begin() {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final void connect() {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final boolean disconnect() {
        this.zaas();
        this.zab(true);
        this.zaft.zaf(null);
        return true;
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final ApiMethodImpl enqueue(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final ApiMethodImpl execute(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final void onConnected(Bundle bundle0) {
        if(!this.zac(1)) {
            return;
        }
        if(bundle0 != null) {
            this.zafz.putAll(bundle0);
        }
        if(this.zaao()) {
            this.zaaq();
        }
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final void onConnectionSuspended(int v) {
    }

    static Context zaa(zaak zaak0) {
    }

    static void zaa(zaak zaak0, ConnectionResult connectionResult0) {
    }

    static void zaa(zaak zaak0, ConnectionResult connectionResult0, Api api0, boolean z) {
    }

    static void zaa(zaak zaak0, zaj zaj0) {
    }

    private final void zaa(zaj zaj0) {
    }

    static boolean zaa(zaak zaak0, int v) {
    }

    @Override  // com.google.android.gms.common.api.internal.zabd
    public final void zaa(ConnectionResult connectionResult0, Api api0, boolean z) {
    }

    private final boolean zaao() {
    }

    private final void zaap() {
    }

    private final void zaaq() {
    }

    private final void zaar() {
    }

    private final void zaas() {
    }

    private final Set zaat() {
        ClientSettings clientSettings0 = this.zaet;
        if(clientSettings0 == null) {
            return Collections.emptySet();
        }
        Set set0 = new HashSet(clientSettings0.getRequiredScopes());
        Map map0 = this.zaet.getOptionalApiSettings();
        for(Object object0: map0.keySet()) {
            Api api0 = (Api)object0;
            AnyClientKey api$AnyClientKey0 = api0.getClientKey();
            if(this.zaft.zahp.containsKey(api$AnyClientKey0)) {
                continue;
            }
            set0.addAll(((OptionalApiSettings)map0.get(api0)).mScopes);
        }
        return set0;
    }

    static GoogleApiAvailabilityLight zab(zaak zaak0) {
    }

    private final void zab(ConnectionResult connectionResult0, Api api0, boolean z) {
    }

    private final void zab(boolean z) {
        zad zad0 = this.zagb;
        if(zad0 != null) {
            if((zad0.isConnected()) && (z)) {
                this.zagb.zacw();
            }
            this.zagb.disconnect();
            if(this.zaet.isSignInClientDisconnectFixEnabled()) {
                this.zagb = null;
            }
            this.zagf = null;
        }
    }

    static boolean zab(zaak zaak0, ConnectionResult connectionResult0) {
    }

    static Lock zac(zaak zaak0) {
    }

    private final boolean zac(int v) {
    }

    private static String zad(int v) {
    }

    private final boolean zad(ConnectionResult connectionResult0) {
        return (this.zagc) && !connectionResult0.hasResolution();
    }

    private final void zae(ConnectionResult connectionResult0) {
    }

    static boolean zae(zaak zaak0) {
    }

    static Set zag(zaak zaak0) {
    }

    static IAccountAccessor zah(zaak zaak0) {
    }

    static ClientSettings zai(zaak zaak0) {
    }

    static void zaj(zaak zaak0) {
    }

    static void zak(zaak zaak0) {
    }

    static boolean zal(zaak zaak0) {
        return zaak0.zaao();
    }
}

