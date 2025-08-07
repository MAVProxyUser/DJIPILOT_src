package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.internal.common.zze;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class BaseGmsClient {
    public interface BaseConnectionCallbacks {
        void onConnected(Bundle arg1);

        void onConnectionSuspended(int arg1);
    }

    public interface BaseOnConnectionFailedListener {
        void onConnectionFailed(ConnectionResult arg1);
    }

    public interface ConnectionProgressReportCallbacks {
        void onReportServiceBinding(ConnectionResult arg1);
    }

    public class LegacyClientCallbackAdapter implements ConnectionProgressReportCallbacks {
        private final BaseGmsClient zzct;

        public LegacyClientCallbackAdapter(BaseGmsClient baseGmsClient0) {
        }

        @Override  // com.google.android.gms.common.internal.BaseGmsClient$ConnectionProgressReportCallbacks
        public void onReportServiceBinding(ConnectionResult connectionResult0) {
        }
    }

    public interface SignOutCallbacks {
        void onSignOutComplete();
    }

    abstract class zza extends zzc {
        private final int statusCode;
        private final Bundle zzcs;
        private final BaseGmsClient zzct;

        protected zza(BaseGmsClient baseGmsClient0, int v, Bundle bundle0) {
        }

        protected abstract void zza(ConnectionResult arg1);

        @Override  // com.google.android.gms.common.internal.BaseGmsClient$zzc
        protected final void zza(Object object0) {
            PendingIntent pendingIntent0 = null;
            if(((Boolean)object0) == null) {
                BaseGmsClient.zza(this.zzct, 1, null);
                return;
            }
            switch(this.statusCode) {
                case 0: {
                    if(!this.zzm()) {
                        BaseGmsClient.zza(this.zzct, 1, null);
                        this.zza(new ConnectionResult(8, null));
                    }
                    return;
                }
                case 10: {
                    BaseGmsClient.zza(this.zzct, 1, null);
                    throw new IllegalStateException(String.format("A fatal developer error has occurred. Class name: %s. Start service action: %s. Service Descriptor: %s. ", this.getClass().getSimpleName(), this.zzct.getStartServiceAction(), this.zzct.getServiceDescriptor()));
                }
                default: {
                    BaseGmsClient.zza(this.zzct, 1, null);
                    Bundle bundle0 = this.zzcs;
                    if(bundle0 != null) {
                        pendingIntent0 = (PendingIntent)bundle0.getParcelable("pendingIntent");
                    }
                    this.zza(new ConnectionResult(this.statusCode, pendingIntent0));
                    return;
                }
            }
        }

        protected abstract boolean zzm();

        @Override  // com.google.android.gms.common.internal.BaseGmsClient$zzc
        protected final void zzn() {
        }
    }

    final class zzb extends zze {
        private final BaseGmsClient zzct;

        public zzb(BaseGmsClient baseGmsClient0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public final void handleMessage(Message message0) {
        }

        private static void zza(Message message0) {
        }

        private static boolean zzb(Message message0) {
        }
    }

    public abstract class zzc {
        private final BaseGmsClient zzct;
        private Object zzcu;
        private boolean zzcv;

        public zzc(Object object0) {
            this.zzcu = object0;
            this.zzcv = false;
        }

        public final void removeListener() {
        }

        public final void unregister() {
            this.removeListener();
            ArrayList arrayList0 = BaseGmsClient.zzf(BaseGmsClient.this);
            synchronized(arrayList0) {
                BaseGmsClient.zzf(BaseGmsClient.this).remove(this);
                return;
            }
        }

        protected abstract void zza(Object arg1);

        protected abstract void zzn();

        public final void zzo() {
            Object object0;
            synchronized(this) {
                object0 = this.zzcu;
                if(this.zzcv) {
                    Log.w("GmsClient", "Callback proxy " + this + " being reused. This is not safe.");
                }
            }
            if(object0 == null) {
                this.zzn();
            }
            else {
                try {
                    this.zza(object0);
                    goto label_17;
                }
                catch(RuntimeException runtimeException0) {
                }
                this.zzn();
                throw runtimeException0;
            }
        label_17:
            synchronized(this) {
                this.zzcv = true;
            }
            this.unregister();
        }
    }

    public static final class zzd extends com.google.android.gms.common.internal.IGmsCallbacks.zza {
        private BaseGmsClient zzcw;
        private final int zzcx;

        public zzd(BaseGmsClient baseGmsClient0, int v) {
        }

        @Override  // com.google.android.gms.common.internal.IGmsCallbacks
        public final void onPostInitComplete(int v, IBinder iBinder0, Bundle bundle0) {
            Preconditions.checkNotNull(this.zzcw, "onPostInitComplete can be called only once per call to getRemoteService");
            this.zzcw.onPostInitHandler(v, iBinder0, bundle0, this.zzcx);
            this.zzcw = null;
        }

        @Override  // com.google.android.gms.common.internal.IGmsCallbacks
        public final void zza(int v, Bundle bundle0) {
        }

        @Override  // com.google.android.gms.common.internal.IGmsCallbacks
        public final void zza(int v, IBinder iBinder0, com.google.android.gms.common.internal.zzb zzb0) {
        }
    }

    public final class com.google.android.gms.common.internal.BaseGmsClient.zze implements ServiceConnection {
        private final BaseGmsClient zzct;
        private final int zzcx;

        public com.google.android.gms.common.internal.BaseGmsClient.zze(BaseGmsClient baseGmsClient0, int v) {
        }

        @Override  // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        }

        @Override  // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName0) {
        }
    }

    public final class zzf extends zza {
        private final BaseGmsClient zzct;
        private final IBinder zzcy;

        public zzf(BaseGmsClient baseGmsClient0, int v, IBinder iBinder0, Bundle bundle0) {
        }

        @Override  // com.google.android.gms.common.internal.BaseGmsClient$zza
        protected final void zza(ConnectionResult connectionResult0) {
        }

        @Override  // com.google.android.gms.common.internal.BaseGmsClient$zza
        protected final boolean zzm() {
        }
    }

    public final class zzg extends zza {
        private final BaseGmsClient zzct;

        public zzg(BaseGmsClient baseGmsClient0, int v, Bundle bundle0) {
        }

        @Override  // com.google.android.gms.common.internal.BaseGmsClient$zza
        protected final void zza(ConnectionResult connectionResult0) {
        }

        @Override  // com.google.android.gms.common.internal.BaseGmsClient$zza
        protected final boolean zzm() {
        }
    }

    public static final int CONNECT_STATE_CONNECTED;
    public static final int CONNECT_STATE_DISCONNECTED;
    public static final int CONNECT_STATE_DISCONNECTING;
    public static final String DEFAULT_ACCOUNT;
    public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES;
    public static final String KEY_PENDING_INTENT;
    private final Context mContext;
    final Handler mHandler;
    private final Object mLock;
    private static final Feature[] zzbt;
    private int zzbu;
    private long zzbv;
    private long zzbw;
    private int zzbx;
    private long zzby;
    private zzh zzbz;
    private final Looper zzca;
    private final GmsClientSupervisor zzcb;
    private final GoogleApiAvailabilityLight zzcc;
    private final Object zzcd;
    private IGmsServiceBroker zzce;
    protected ConnectionProgressReportCallbacks zzcf;
    private IInterface zzcg;
    private final ArrayList zzch;
    private com.google.android.gms.common.internal.BaseGmsClient.zze zzci;
    private int zzcj;
    private final BaseConnectionCallbacks zzck;
    private final BaseOnConnectionFailedListener zzcl;
    private final int zzcm;
    private final String zzcn;
    private ConnectionResult zzco;
    private boolean zzcp;
    private volatile com.google.android.gms.common.internal.zzb zzcq;
    protected AtomicInteger zzcr;

    static {
    }

    protected BaseGmsClient(Context context0, Handler handler0, GmsClientSupervisor gmsClientSupervisor0, GoogleApiAvailabilityLight googleApiAvailabilityLight0, int v, BaseConnectionCallbacks baseGmsClient$BaseConnectionCallbacks0, BaseOnConnectionFailedListener baseGmsClient$BaseOnConnectionFailedListener0) {
    }

    protected BaseGmsClient(Context context0, Looper looper0, int v, BaseConnectionCallbacks baseGmsClient$BaseConnectionCallbacks0, BaseOnConnectionFailedListener baseGmsClient$BaseOnConnectionFailedListener0, String s) {
    }

    protected BaseGmsClient(Context context0, Looper looper0, GmsClientSupervisor gmsClientSupervisor0, GoogleApiAvailabilityLight googleApiAvailabilityLight0, int v, BaseConnectionCallbacks baseGmsClient$BaseConnectionCallbacks0, BaseOnConnectionFailedListener baseGmsClient$BaseOnConnectionFailedListener0, String s) {
    }

    public void checkAvailabilityAndConnect() {
    }

    public final void checkConnected() {
        if(this.isConnected()) {
            return;
        }
        throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
    }

    public void connect(ConnectionProgressReportCallbacks baseGmsClient$ConnectionProgressReportCallbacks0) {
    }

    protected abstract IInterface createServiceInterface(IBinder arg1);

    public void disconnect() {
        this.zzcr.incrementAndGet();
        ArrayList arrayList0 = this.zzch;
        synchronized(arrayList0) {
            int v = this.zzch.size();
            for(int v1 = 0; v1 < v; ++v1) {
                ((zzc)this.zzch.get(v1)).removeListener();
            }
            this.zzch.clear();
        }
        Object object0 = this.zzcd;
        synchronized(object0) {
            this.zzce = null;
        }
        this.zza(1, null);
    }

    public void dump(String s, FileDescriptor fileDescriptor0, PrintWriter printWriter0, String[] arr_s) {
    }

    protected boolean enableLocalFallback() {
    }

    public Account getAccount() {
    }

    public Feature[] getApiFeatures() {
    }

    public final Feature[] getAvailableFeatures() {
        return this.zzcq == null ? null : this.zzcq.zzdb;
    }

    public Bundle getConnectionHint() {
    }

    public final Context getContext() {
        return this.mContext;
    }

    public String getEndpointPackageName() {
        if(this.isConnected()) {
            zzh zzh0 = this.zzbz;
            if(zzh0 != null) {
                return zzh0.getPackageName();
            }
        }
        throw new RuntimeException("Failed to connect when checking package");
    }

    protected Bundle getGetServiceRequestExtraArgs() {
        return new Bundle();
    }

    protected String getLocalStartServiceAction() {
    }

    public final Looper getLooper() {
    }

    public int getMinApkVersion() {
        return GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
    }

    public void getRemoteService(IAccountAccessor iAccountAccessor0, Set set0) {
        Object object0;
        Bundle bundle0 = this.getGetServiceRequestExtraArgs();
        GetServiceRequest getServiceRequest0 = new GetServiceRequest(this.zzcm);
        getServiceRequest0.zzy = "com.dji.industry.pilot";
        getServiceRequest0.zzdk = bundle0;
        if(set0 != null) {
            getServiceRequest0.zzdj = (Scope[])set0.toArray(new Scope[set0.size()]);
        }
        if(this.requiresSignIn()) {
            getServiceRequest0.zzdl = this.getAccount() == null ? new Account("<<default account>>", "com.google") : this.getAccount();
            if(iAccountAccessor0 != null) {
                getServiceRequest0.zzdi = iAccountAccessor0.asBinder();
            }
        }
        else if(this.requiresAccount()) {
            getServiceRequest0.zzdl = this.getAccount();
        }
        getServiceRequest0.zzdm = BaseGmsClient.zzbt;
        getServiceRequest0.zzdn = this.getApiFeatures();
        try {
            object0 = this.zzcd;
            __monitor_enter(object0);
        }
        catch(DeadObjectException deadObjectException0) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", deadObjectException0);
            this.triggerConnectionSuspended(1);
            return;
        }
        catch(SecurityException securityException0) {
            throw securityException0;
        }
        catch(RemoteException remoteException0) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", remoteException0);
            this.onPostInitHandler(8, null, null, this.zzcr.get());
            return;
        }
        catch(RuntimeException remoteException0) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", remoteException0);
            this.onPostInitHandler(8, null, null, this.zzcr.get());
            return;
        }
        try {
            if(this.zzce == null) {
                Log.w("GmsClient", "mServiceBroker is null, client disconnected");
            }
            else {
                this.zzce.getService(new zzd(this, this.zzcr.get()), getServiceRequest0);
            }
            __monitor_exit(object0);
            return;
        label_24:
            __monitor_exit(object0);
        }
        catch(Throwable throwable0) {
            goto label_24;
        }
        try {
            throw throwable0;
        }
        catch(DeadObjectException deadObjectException0) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", deadObjectException0);
            this.triggerConnectionSuspended(1);
            return;
        }
        catch(SecurityException securityException0) {
            throw securityException0;
        }
        catch(RemoteException remoteException0) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", remoteException0);
            this.onPostInitHandler(8, null, null, this.zzcr.get());
            return;
        }
        catch(RuntimeException remoteException0) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", remoteException0);
            this.onPostInitHandler(8, null, null, this.zzcr.get());
            return;
        }
    }

    protected Set getScopes() {
    }

    public final IInterface getService() throws DeadObjectException {
        Object object0 = this.mLock;
        __monitor_enter(object0);
        try {
            if(this.zzcj != 5) {
                this.checkConnected();
                Preconditions.checkState(this.zzcg != null, "Client is connected but service is null");
                __monitor_exit(object0);
                return this.zzcg;
            }
            throw new DeadObjectException();
        label_9:
            __monitor_exit(object0);
        }
        catch(Throwable throwable0) {
            goto label_9;
        }
        throw throwable0;
    }

    public IBinder getServiceBrokerBinder() {
    }

    protected abstract String getServiceDescriptor();

    public Intent getSignInIntent() {
    }

    protected abstract String getStartServiceAction();

    protected String getStartServicePackage() {
        return "com.google.android.gms";
    }

    public boolean isConnected() {
    }

    public boolean isConnecting() {
    }

    protected void onConnectedLocked(IInterface iInterface0) {
        this.zzbw = System.currentTimeMillis();
    }

    protected void onConnectionFailed(ConnectionResult connectionResult0) {
    }

    protected void onConnectionSuspended(int v) {
    }

    protected void onPostInitHandler(int v, IBinder iBinder0, Bundle bundle0, int v1) {
    }

    void onSetConnectState(int v, IInterface iInterface0) {
    }

    public void onUserSignOut(SignOutCallbacks baseGmsClient$SignOutCallbacks0) {
    }

    public boolean providesSignIn() {
    }

    public boolean requiresAccount() {
    }

    public boolean requiresGooglePlayServices() {
    }

    public boolean requiresSignIn() {
        return false;
    }

    public void triggerConnectionSuspended(int v) {
    }

    protected void triggerNotAvailable(ConnectionProgressReportCallbacks baseGmsClient$ConnectionProgressReportCallbacks0, int v, PendingIntent pendingIntent0) {
    }

    static ConnectionResult zza(BaseGmsClient baseGmsClient0, ConnectionResult connectionResult0) {
    }

    static IGmsServiceBroker zza(BaseGmsClient baseGmsClient0, IGmsServiceBroker iGmsServiceBroker0) {
        baseGmsClient0.zzce = iGmsServiceBroker0;
        return iGmsServiceBroker0;
    }

    static Object zza(BaseGmsClient baseGmsClient0) {
        return baseGmsClient0.zzcd;
    }

    private final void zza(int v, IInterface iInterface0) {
    }

    static void zza(BaseGmsClient baseGmsClient0, int v) {
    }

    static void zza(BaseGmsClient baseGmsClient0, int v, IInterface iInterface0) {
    }

    static void zza(BaseGmsClient baseGmsClient0, com.google.android.gms.common.internal.zzb zzb0) {
    }

    private final void zza(com.google.android.gms.common.internal.zzb zzb0) {
        this.zzcq = zzb0;
    }

    private final boolean zza(int v, int v1, IInterface iInterface0) {
    }

    static boolean zza(BaseGmsClient baseGmsClient0, int v, int v1, IInterface iInterface0) {
    }

    protected final void zza(int v, Bundle bundle0, int v1) {
    }

    private final void zzb(int v) {
    }

    static boolean zzb(BaseGmsClient baseGmsClient0) {
        return baseGmsClient0.zzl();
    }

    static boolean zzc(BaseGmsClient baseGmsClient0) {
    }

    static ConnectionResult zzd(BaseGmsClient baseGmsClient0) {
    }

    static BaseConnectionCallbacks zze(BaseGmsClient baseGmsClient0) {
    }

    static ArrayList zzf(BaseGmsClient baseGmsClient0) {
    }

    static BaseOnConnectionFailedListener zzg(BaseGmsClient baseGmsClient0) {
    }

    private final String zzj() {
    }

    private final boolean zzk() {
    }

    private final boolean zzl() {
    }
}

