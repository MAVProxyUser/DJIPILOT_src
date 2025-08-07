package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.BaseImplementation.ApiMethodImpl;
import com.google.android.gms.common.api.internal.LifecycleActivity;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.SignInConnectionListener;
import com.google.android.gms.common.api.internal.zacm;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

public abstract class GoogleApiClient {
    public static final class Builder {
        private final Context mContext;
        private Looper zabj;
        private final Set zabr;
        private final Set zabs;
        private int zabt;
        private View zabu;
        private String zabv;
        private String zabw;
        private final Map zabx;
        private boolean zaby;
        private final Map zabz;
        private LifecycleActivity zaca;
        private int zacb;
        private OnConnectionFailedListener zacc;
        private GoogleApiAvailability zacd;
        private AbstractClientBuilder zace;
        private final ArrayList zacf;
        private final ArrayList zacg;
        private boolean zach;
        private Account zax;

        public Builder(Context context0) {
        }

        public Builder(Context context0, ConnectionCallbacks googleApiClient$ConnectionCallbacks0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
        }

        public final Builder addApi(Api api0) {
            Preconditions.checkNotNull(api0, "Api must not be null");
            this.zabz.put(api0, null);
            List list0 = api0.zah().getImpliedScopes(null);
            this.zabs.addAll(list0);
            this.zabr.addAll(list0);
            return this;
        }

        public final Builder addApi(Api api0, HasOptions api$ApiOptions$HasOptions0) {
        }

        public final Builder addApiIfAvailable(Api api0, HasOptions api$ApiOptions$HasOptions0, Scope[] arr_scope) {
        }

        public final Builder addApiIfAvailable(Api api0, Scope[] arr_scope) {
        }

        public final Builder addConnectionCallbacks(ConnectionCallbacks googleApiClient$ConnectionCallbacks0) {
        }

        public final Builder addOnConnectionFailedListener(OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
        }

        public final Builder addScope(Scope scope0) {
        }

        public final Builder addScopeNames(String[] arr_s) {
        }

        public final GoogleApiClient build() {
        }

        public final ClientSettings buildClientSettings() {
        }

        public final Builder enableAutoManage(FragmentActivity fragmentActivity0, int v, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
        }

        public final Builder enableAutoManage(FragmentActivity fragmentActivity0, OnConnectionFailedListener googleApiClient$OnConnectionFailedListener0) {
        }

        public final Builder setAccountName(String s) {
        }

        public final Builder setGravityForPopups(int v) {
        }

        public final Builder setHandler(Handler handler0) {
        }

        public final Builder setViewForPopups(View view0) {
        }

        public final Builder useDefaultAccount() {
        }

        private final void zaa(Api api0, ApiOptions api$ApiOptions0, Scope[] arr_scope) {
        }
    }

    public interface ConnectionCallbacks {
        public static final int CAUSE_NETWORK_LOST;
        public static final int CAUSE_SERVICE_DISCONNECTED;

        void onConnected(Bundle arg1);

        void onConnectionSuspended(int arg1);
    }

    public interface OnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult arg1);
    }

    public static final String DEFAULT_ACCOUNT;
    public static final int SIGN_IN_MODE_OPTIONAL;
    public static final int SIGN_IN_MODE_REQUIRED;
    private static final Set zabq;

    static {
    }

    public abstract ConnectionResult blockingConnect();

    public abstract ConnectionResult blockingConnect(long arg1, TimeUnit arg2);

    public abstract PendingResult clearDefaultAccountAndReconnect();

    public abstract void connect();

    public void connect(int v) {
        throw new UnsupportedOperationException();
    }

    public abstract void disconnect();

    public abstract void dump(String arg1, FileDescriptor arg2, PrintWriter arg3, String[] arg4);

    public static void dumpAll(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    public ApiMethodImpl enqueue(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    public ApiMethodImpl execute(ApiMethodImpl baseImplementation$ApiMethodImpl0) {
    }

    public static Set getAllClients() {
    }

    public Client getClient(AnyClientKey api$AnyClientKey0) {
    }

    public abstract ConnectionResult getConnectionResult(Api arg1);

    public Context getContext() {
    }

    public Looper getLooper() {
    }

    public boolean hasApi(Api api0) {
    }

    public abstract boolean hasConnectedApi(Api arg1);

    public abstract boolean isConnected();

    public abstract boolean isConnecting();

    public abstract boolean isConnectionCallbacksRegistered(ConnectionCallbacks arg1);

    public abstract boolean isConnectionFailedListenerRegistered(OnConnectionFailedListener arg1);

    public boolean maybeSignIn(SignInConnectionListener signInConnectionListener0) {
    }

    public void maybeSignOut() {
    }

    public abstract void reconnect();

    public abstract void registerConnectionCallbacks(ConnectionCallbacks arg1);

    public abstract void registerConnectionFailedListener(OnConnectionFailedListener arg1);

    public ListenerHolder registerListener(Object object0) {
        throw new UnsupportedOperationException();
    }

    public abstract void stopAutoManage(FragmentActivity arg1);

    public abstract void unregisterConnectionCallbacks(ConnectionCallbacks arg1);

    public abstract void unregisterConnectionFailedListener(OnConnectionFailedListener arg1);

    public void zaa(zacm zacm0) {
    }

    public void zab(zacm zacm0) {
    }

    static Set zal() {
        return GoogleApiClient.zabq;
    }
}

