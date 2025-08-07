package com.google.android.gms.ads.identifier;

import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.BlockingServiceConnection;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads_identifier.zze;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;

public class AdvertisingIdClient {
    public static final class Info {
        private final String zzq;
        private final boolean zzr;

        public Info(String s, boolean z) {
        }

        public final String getId() {
            return this.zzq;
        }

        public final boolean isLimitAdTrackingEnabled() {
        }

        @Override
        public final String toString() {
        }
    }

    static final class zza extends Thread {
        private WeakReference zzm;
        private long zzn;
        CountDownLatch zzo;
        boolean zzp;

        public zza(AdvertisingIdClient advertisingIdClient0, long v) {
        }

        private final void disconnect() {
        }

        @Override
        public final void run() {
        }
    }

    private final Context mContext;
    private BlockingServiceConnection zze;
    private zze zzf;
    private boolean zzg;
    private final Object zzh;
    private zza zzi;
    private final boolean zzj;
    private final long zzk;

    public AdvertisingIdClient(Context context0) {
    }

    private AdvertisingIdClient(Context context0, long v, boolean z, boolean z1) {
    }

    @Override
    protected void finalize() throws Throwable {
        this.finish();
        super.finalize();
    }

    public final void finish() {
    }

    public static Info getAdvertisingIdInfo(Context context0) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
        Info advertisingIdClient$Info0;
        zzb zzb0 = new zzb(context0);
        boolean z = zzb0.getBoolean("gads:ad_id_app_context:enabled", false);
        float f = zzb0.getFloat("gads:ad_id_app_context:ping_ratio", 0.0f);
        String s = zzb0.getString("gads:ad_id_use_shared_preference:experiment_id", "");
        AdvertisingIdClient advertisingIdClient0 = new AdvertisingIdClient(context0, -1L, z, zzb0.getBoolean("gads:ad_id_use_persistent_service:enabled", false));
        try {
            long v = SystemClock.elapsedRealtime();
            advertisingIdClient0.zza(false);
            advertisingIdClient$Info0 = advertisingIdClient0.getInfo();
            advertisingIdClient0.zza(advertisingIdClient$Info0, z, f, SystemClock.elapsedRealtime() - v, s, null);
        }
        catch(Throwable throwable0) {
            try {
                advertisingIdClient0.zza(null, z, f, -1L, s, throwable0);
                throw throwable0;
            }
            catch(Throwable throwable1) {
                advertisingIdClient0.finish();
                throw throwable1;
            }
        }
        advertisingIdClient0.finish();
        return advertisingIdClient$Info0;
    }

    public Info getInfo() throws IOException {
        Info advertisingIdClient$Info0;
        Object object0;
        Preconditions.checkNotMainThread("Calling this from your main thread can lead to deadlock");
        synchronized(this) {
            if(this.zzg) {
                goto label_17;
            }
            object0 = this.zzh;
            __monitor_enter(object0);
        }
        try {
            if(this.zzi == null || !this.zzi.zzp) {
                throw new IOException("AdvertisingIdClient is not connected.");
            }
            __monitor_exit(object0);
        }
        catch(Throwable throwable1) {
            goto label_15;
        }
        try {
            try {
                this.zza(false);
            }
            catch(Exception exception0) {
                throw new IOException("AdvertisingIdClient cannot reconnect.", exception0);
            }
            if(this.zzg) {
                goto label_17;
            }
            throw new IOException("AdvertisingIdClient cannot reconnect.");
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        try {
            throw new IOException("AdvertisingIdClient is not connected.");
        label_15:
            __monitor_exit(object0);
        }
        catch(Throwable throwable1) {
            goto label_15;
        }
        try {
            throw throwable1;
        label_17:
            Preconditions.checkNotNull(this.zze);
            Preconditions.checkNotNull(this.zzf);
            try {
                advertisingIdClient$Info0 = new Info(this.zzf.getId(), this.zzf.zzb(true));
            }
            catch(RemoteException remoteException0) {
                Log.i("AdvertisingIdClient", "GMS remote exception ", remoteException0);
                throw new IOException("Remote exception");
            }
            __monitor_exit(this);
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        this.zza();
        return advertisingIdClient$Info0;
    }

    public static boolean getIsAdIdFakeForDebugLogging(Context context0) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
    }

    public static void setShouldSkipGmsCoreVersionCheck(boolean z) {
    }

    public void start() throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
    }

    private static BlockingServiceConnection zza(Context context0, boolean z) throws IOException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
    }

    private static zze zza(Context context0, BlockingServiceConnection blockingServiceConnection0) throws IOException {
    }

    private final void zza() {
        Object object0 = this.zzh;
        synchronized(object0) {
            if(this.zzi != null) {
                this.zzi.zzo.countDown();
                try {
                    this.zzi.join();
                }
                catch(InterruptedException unused_ex) {
                }
            }
            if(this.zzk > 0L) {
                this.zzi = new zza(this, this.zzk);
            }
            return;
        }
    }

    private final void zza(boolean z) throws IOException, IllegalStateException, GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
    }

    private final boolean zza(Info advertisingIdClient$Info0, boolean z, float f, long v, String s, Throwable throwable0) {
    }

    private final boolean zzb() throws IOException {
    }
}

