package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.BaseGmsClient.ConnectionProgressReportCallbacks;
import com.google.android.gms.common.internal.BaseGmsClient.SignOutCallbacks;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.IAccountAccessor;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public final class Api {
    public static abstract class AbstractClientBuilder extends BaseClientBuilder {
        public abstract Client buildClient(Context arg1, Looper arg2, ClientSettings arg3, Object arg4, ConnectionCallbacks arg5, OnConnectionFailedListener arg6);
    }

    public interface AnyClient {
    }

    public static class AnyClientKey {
    }

    public interface ApiOptions {
        public interface HasAccountOptions extends HasOptions, NotRequiredOptions {
            Account getAccount();
        }

        public interface HasGoogleSignInAccountOptions extends HasOptions {
            GoogleSignInAccount getGoogleSignInAccount();
        }

        public interface HasOptions extends ApiOptions {
        }

        public static final class NoOptions implements NotRequiredOptions {
        }

        public interface NotRequiredOptions extends ApiOptions {
        }

        public interface Optional extends HasOptions, NotRequiredOptions {
        }

    }

    public static class BaseClientBuilder {
        public static final int API_PRIORITY_GAMES;
        public static final int API_PRIORITY_OTHER;
        public static final int API_PRIORITY_PLUS;

        public List getImpliedScopes(Object object0) {
            return Collections.emptyList();
        }

        public int getPriority() {
        }
    }

    public interface Client extends AnyClient {
        void connect(ConnectionProgressReportCallbacks arg1);

        void disconnect();

        void dump(String arg1, FileDescriptor arg2, PrintWriter arg3, String[] arg4);

        Feature[] getAvailableFeatures();

        String getEndpointPackageName();

        int getMinApkVersion();

        void getRemoteService(IAccountAccessor arg1, Set arg2);

        Feature[] getRequiredFeatures();

        IBinder getServiceBrokerBinder();

        Intent getSignInIntent();

        boolean isConnected();

        boolean isConnecting();

        void onUserSignOut(SignOutCallbacks arg1);

        boolean providesSignIn();

        boolean requiresAccount();

        boolean requiresGooglePlayServices();

        boolean requiresSignIn();
    }

    public static final class ClientKey extends AnyClientKey {
    }

    public interface SimpleClient extends AnyClient {
        IInterface createServiceInterface(IBinder arg1);

        Context getContext();

        String getServiceDescriptor();

        String getStartServiceAction();

        void setState(int arg1, IInterface arg2);
    }

    public static class zaa extends BaseClientBuilder {
    }

    public static final class zab extends AnyClientKey {
    }

    private final String mName;
    private final AbstractClientBuilder zaau;
    private final zaa zaav;
    private final ClientKey zaaw;
    private final zab zaax;

    public Api(String s, AbstractClientBuilder api$AbstractClientBuilder0, ClientKey api$ClientKey0) {
    }

    public final AnyClientKey getClientKey() {
    }

    public final String getName() {
        return this.mName;
    }

    public final BaseClientBuilder zah() {
        return this.zaau;
    }

    public final AbstractClientBuilder zai() {
    }
}

