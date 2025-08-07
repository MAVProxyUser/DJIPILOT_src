package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.collection.ArraySet;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api.AnyClient;
import com.google.android.gms.common.api.Api.Client;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient.ConnectionCallbacks;
import com.google.android.gms.common.api.GoogleApiClient.OnConnectionFailedListener;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks;
import com.google.android.gms.common.internal.GoogleApiAvailabilityCache;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.base.zap;
import com.google.android.gms.signin.zad;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class GoogleApiManager implements Handler.Callback {
    public final class zaa implements ConnectionCallbacks, OnConnectionFailedListener, zar {
        private final zai zafq;
        final GoogleApiManager zaim;
        private final Queue zain;
        private final Client zaio;
        private final AnyClient zaip;
        private final zaab zaiq;
        private final Set zair;
        private final Map zais;
        private final int zait;
        private final zace zaiu;
        private boolean zaiv;
        private final List zaiw;
        private ConnectionResult zaix;

        public zaa(GoogleApiManager googleApiManager0, GoogleApi googleApi0) {
        }

        public final void connect() {
        }

        public final int getInstanceId() {
        }

        final boolean isConnected() {
        }

        @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
        public final void onConnected(Bundle bundle0) {
        }

        @Override  // com.google.android.gms.common.api.GoogleApiClient$OnConnectionFailedListener
        public final void onConnectionFailed(ConnectionResult connectionResult0) {
        }

        @Override  // com.google.android.gms.common.api.GoogleApiClient$ConnectionCallbacks
        public final void onConnectionSuspended(int v) {
            if(Looper.myLooper() == this.zaim.handler.getLooper()) {
                this.zabh();
                return;
            }
            this.zaim.handler.post(new zabk(this));
        }

        public final boolean requiresSignIn() {
        }

        public final void resume() {
        }

        private final Feature zaa(Feature[] arr_feature) {
        }

        static void zaa(zaa googleApiManager$zaa0, zab googleApiManager$zab0) {
        }

        private final void zaa(zab googleApiManager$zab0) {
        }

        static boolean zaa(zaa googleApiManager$zaa0, boolean z) {
        }

        @Override  // com.google.android.gms.common.api.internal.zar
        public final void zaa(ConnectionResult connectionResult0, Api api0, boolean z) {
        }

        public final void zaa(com.google.android.gms.common.api.internal.zab zab0) {
        }

        public final void zaa(zak zak0) {
        }

        public final Client zaab() {
            return this.zaio;
        }

        public final void zaav() {
        }

        static void zab(zaa googleApiManager$zaa0, zab googleApiManager$zab0) {
            googleApiManager$zaa0.zab(googleApiManager$zab0);
        }

        private final void zab(zab googleApiManager$zab0) {
        }

        private final boolean zab(com.google.android.gms.common.api.internal.zab zab0) {
        }

        private final void zabg() {
        }

        private final void zabh() {
            this.zabl();
            this.zaiv = true;
            this.zaiq.zaai();
            long v = GoogleApiManager.zac(this.zaim);
            this.zaim.handler.sendMessageDelayed(Message.obtain(this.zaim.handler, 9, this.zafq), v);
            long v1 = GoogleApiManager.zad(this.zaim);
            this.zaim.handler.sendMessageDelayed(Message.obtain(this.zaim.handler, 11, this.zafq), v1);
            GoogleApiManager.zae(this.zaim).flush();
        }

        private final void zabi() {
        }

        public final void zabj() {
        }

        public final Map zabk() {
            return this.zais;
        }

        public final void zabl() {
        }

        public final ConnectionResult zabm() {
        }

        private final void zabn() {
        }

        private final void zabo() {
        }

        public final boolean zabp() {
        }

        final zad zabq() {
        }

        private final void zac(com.google.android.gms.common.api.internal.zab zab0) {
        }

        private final boolean zac(boolean z) {
        }

        public final void zac(Status status0) {
        }

        static void zae(zaa googleApiManager$zaa0) {
        }

        static void zaf(zaa googleApiManager$zaa0) {
            googleApiManager$zaa0.zabh();
        }

        static Client zag(zaa googleApiManager$zaa0) {
        }

        public final void zag(ConnectionResult connectionResult0) {
            Preconditions.checkHandlerThread(this.zaim.handler);
            this.zaio.disconnect();
            this.onConnectionFailed(connectionResult0);
        }

        private final boolean zah(ConnectionResult connectionResult0) {
        }

        private final void zai(ConnectionResult connectionResult0) {
        }
    }

    static final class zab {
        private final zai zajb;
        private final Feature zajc;

        private zab(zai zai0, Feature feature0) {
            this.zajb = zai0;
            this.zajc = feature0;
        }

        zab(zai zai0, Feature feature0, zabi zabi0) {
        }

        @Override
        public final boolean equals(Object object0) {
        }

        @Override
        public final int hashCode() {
        }

        @Override
        public final String toString() {
        }

        static zai zac(zab googleApiManager$zab0) {
        }

        static Feature zad(zab googleApiManager$zab0) {
        }
    }

    final class zac implements zach, ConnectionProgressReportCallbacks {
        private final zai zafq;
        final GoogleApiManager zaim;
        private final Client zaio;
        private IAccountAccessor zajd;
        private Set zaje;
        private boolean zajf;

        public zac(GoogleApiManager googleApiManager0, Client api$Client0, zai zai0) {
        }

        @Override  // com.google.android.gms.common.internal.BaseGmsClient$ConnectionProgressReportCallbacks
        public final void onReportServiceBinding(ConnectionResult connectionResult0) {
            zabo zabo0 = new zabo(this, connectionResult0);
            this.zaim.handler.post(zabo0);
        }

        static Client zaa(zac googleApiManager$zac0) {
            return googleApiManager$zac0.zaio;
        }

        static boolean zaa(zac googleApiManager$zac0, boolean z) {
        }

        @Override  // com.google.android.gms.common.api.internal.zach
        public final void zaa(IAccountAccessor iAccountAccessor0, Set set0) {
        }

        static void zab(zac googleApiManager$zac0) {
        }

        private final void zabr() {
        }

        static zai zac(zac googleApiManager$zac0) {
        }

        @Override  // com.google.android.gms.common.api.internal.zach
        public final void zag(ConnectionResult connectionResult0) {
        }
    }

    private final Handler handler;
    private static final Object lock;
    public static final Status zahx;
    private static final Status zahy;
    private long zahz;
    private long zaia;
    private long zaib;
    private static GoogleApiManager zaic;
    private final Context zaid;
    private final GoogleApiAvailability zaie;
    private final GoogleApiAvailabilityCache zaif;
    private final AtomicInteger zaig;
    private final AtomicInteger zaih;
    private final Map zaii;
    private zaae zaij;
    private final Set zaik;
    private final Set zail;

    static {
        GoogleApiManager.zahx = new Status(4, "Sign-out occurred while this API call was in progress.");
        GoogleApiManager.zahy = new Status(4, "The user must be signed in to make this API call.");
        GoogleApiManager.lock = new Object();
    }

    private GoogleApiManager(Context context0, Looper looper0, GoogleApiAvailability googleApiAvailability0) {
        this.zahz = 5000L;
        this.zaia = 120000L;
        this.zaib = 10000L;
        this.zaig = new AtomicInteger(1);
        this.zaih = new AtomicInteger(0);
        this.zaii = new ConcurrentHashMap(5, 0.75f, 1);
        this.zaij = null;
        this.zaik = new ArraySet();
        this.zail = new ArraySet();
        this.zaid = context0;
        this.handler = new zap(looper0, this);
        this.zaie = googleApiAvailability0;
        this.zaif = new GoogleApiAvailabilityCache(googleApiAvailability0);
        Message message0 = this.handler.obtainMessage(6);
        this.handler.sendMessage(message0);
    }

    @Override  // android.os.Handler$Callback
    public boolean handleMessage(Message message0) {
    }

    final void maybeSignOut() {
    }

    public static void reportSignOut() {
    }

    final PendingIntent zaa(zai zai0, int v) {
        zaa googleApiManager$zaa0 = (zaa)this.zaii.get(zai0);
        if(googleApiManager$zaa0 == null) {
            return null;
        }
        zad zad0 = googleApiManager$zaa0.zabq();
        if(zad0 == null) {
            return null;
        }
        Intent intent0 = zad0.getSignInIntent();
        return PendingIntent.getActivity(this.zaid, v, intent0, 0x8000000);
    }

    public final Task zaa(GoogleApi googleApi0, ListenerKey listenerHolder$ListenerKey0) {
    }

    public final Task zaa(GoogleApi googleApi0, RegisterListenerMethod registerListenerMethod0, UnregisterListenerMethod unregisterListenerMethod0) {
    }

    public final Task zaa(Iterable iterable0) {
    }

    public final void zaa(ConnectionResult connectionResult0, int v) {
    }

    public final void zaa(GoogleApi googleApi0) {
        Message message0 = this.handler.obtainMessage(7, googleApi0);
        this.handler.sendMessage(message0);
    }

    public final void zaa(GoogleApi googleApi0, int v, ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    public final void zaa(GoogleApi googleApi0, int v, TaskApiCall taskApiCall0, TaskCompletionSource taskCompletionSource0, StatusExceptionMapper statusExceptionMapper0) {
    }

    public final void zaa(zaae zaae0) {
    }

    static Context zab(GoogleApiManager googleApiManager0) {
        return googleApiManager0.zaid;
    }

    public static GoogleApiManager zab(Context context0) {
        Object object0 = GoogleApiManager.lock;
        synchronized(object0) {
            if(GoogleApiManager.zaic == null) {
                HandlerThread handlerThread0 = new HandlerThread("GoogleApiHandler", 9);
                handlerThread0.start();
                Looper looper0 = handlerThread0.getLooper();
                GoogleApiManager.zaic = new GoogleApiManager(context0.getApplicationContext(), looper0, GoogleApiAvailability.getInstance());
            }
            return GoogleApiManager.zaic;
        }
    }

    private final void zab(GoogleApi googleApi0) {
    }

    final void zab(zaae zaae0) {
    }

    public static GoogleApiManager zabc() {
    }

    public final int zabd() {
    }

    static Object zabe() {
    }

    static Status zabf() {
    }

    static long zac(GoogleApiManager googleApiManager0) {
    }

    public final Task zac(GoogleApi googleApi0) {
    }

    final boolean zac(ConnectionResult connectionResult0, int v) {
        return this.zaie.zaa(this.zaid, connectionResult0, v);
    }

    static long zad(GoogleApiManager googleApiManager0) {
    }

    static GoogleApiAvailabilityCache zae(GoogleApiManager googleApiManager0) {
    }

    static zaae zaf(GoogleApiManager googleApiManager0) {
        return googleApiManager0.zaij;
    }

    static Set zag(GoogleApiManager googleApiManager0) {
    }

    static GoogleApiAvailability zah(GoogleApiManager googleApiManager0) {
    }

    static long zai(GoogleApiManager googleApiManager0) {
        return googleApiManager0.zaib;
    }

    static Map zaj(GoogleApiManager googleApiManager0) {
    }

    public final void zao() {
    }
}

