package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.zzl;
import com.google.android.gms.internal.measurement.zzn;
import com.google.android.gms.internal.measurement.zzs;
import com.google.android.gms.internal.measurement.zzt;
import com.google.android.gms.internal.measurement.zzv;
import java.util.Map;

public class AppMeasurementDynamiteService extends zzl {
    final class zza implements zzhq {
        private zzs zza;
        private final AppMeasurementDynamiteService zzb;

        zza(AppMeasurementDynamiteService appMeasurementDynamiteService0, zzs zzs0) {
        }

        @Override  // com.google.android.gms.measurement.internal.zzhq
        public final void interceptEvent(String s, String s1, Bundle bundle0, long v) {
        }
    }

    final class zzb implements zzhp {
        private zzs zza;
        private final AppMeasurementDynamiteService zzb;

        zzb(AppMeasurementDynamiteService appMeasurementDynamiteService0, zzs zzs0) {
        }

        @Override  // com.google.android.gms.measurement.internal.zzhp
        public final void onEvent(String s, String s1, Bundle bundle0, long v) {
        }
    }

    zzgq zza;
    private Map zzb;

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void beginAdUnitExposure(String s, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void clearConditionalUserProperty(String s, String s1, Bundle bundle0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void endAdUnitExposure(String s, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void generateEventId(zzn zzn0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void getAppInstanceId(zzn zzn0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void getCachedAppInstanceId(zzn zzn0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void getConditionalUserProperties(String s, String s1, zzn zzn0) throws RemoteException {
        this.zza();
        this.zza.zzq().zza(new zzj(this, zzn0, s, s1));
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void getCurrentScreenClass(zzn zzn0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void getCurrentScreenName(zzn zzn0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void getGmpAppId(zzn zzn0) throws RemoteException {
        this.zza();
        this.zza(zzn0, this.zza.zzh().zzal());
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void getMaxUserProperties(String s, zzn zzn0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void getTestFlag(zzn zzn0, int v) throws RemoteException {
        this.zza();
        switch(v) {
            case 0: {
                this.zza.zzi().zza(zzn0, this.zza.zzh().zzad());
                return;
            }
            case 1: {
                this.zza.zzi().zza(zzn0, this.zza.zzh().zzae().longValue());
                return;
            }
            case 2: {
                zzla zzla0 = this.zza.zzi();
                double f = (double)this.zza.zzh().zzag();
                Bundle bundle0 = new Bundle();
                bundle0.putDouble("r", f);
                try {
                    zzn0.zza(bundle0);
                }
                catch(RemoteException remoteException0) {
                    zzla0.zzx.zzr().zzi().zza("Error returning double value to wrapper", remoteException0);
                }
                return;
            }
            case 3: {
                this.zza.zzi().zza(zzn0, this.zza.zzh().zzaf().intValue());
                return;
            }
            case 4: {
                this.zza.zzi().zza(zzn0, this.zza.zzh().zzac().booleanValue());
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void getUserProperties(String s, String s1, boolean z, zzn zzn0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void initForTests(Map map0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void initialize(IObjectWrapper iObjectWrapper0, zzv zzv0, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void isDataCollectionEnabled(zzn zzn0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void logEvent(String s, String s1, Bundle bundle0, boolean z, boolean z1, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void logEventAndBundle(String s, String s1, Bundle bundle0, zzn zzn0, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void logHealthData(int v, String s, IObjectWrapper iObjectWrapper0, IObjectWrapper iObjectWrapper1, IObjectWrapper iObjectWrapper2) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void onActivityCreated(IObjectWrapper iObjectWrapper0, Bundle bundle0, long v) throws RemoteException {
        this.zza();
        zzio zzio0 = this.zza.zzh().zza;
        if(zzio0 != null) {
            this.zza.zzh().zzab();
            zzio0.onActivityCreated(((Activity)ObjectWrapper.unwrap(iObjectWrapper0)), bundle0);
        }
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void onActivityDestroyed(IObjectWrapper iObjectWrapper0, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void onActivityPaused(IObjectWrapper iObjectWrapper0, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void onActivityResumed(IObjectWrapper iObjectWrapper0, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void onActivitySaveInstanceState(IObjectWrapper iObjectWrapper0, zzn zzn0, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void onActivityStarted(IObjectWrapper iObjectWrapper0, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void onActivityStopped(IObjectWrapper iObjectWrapper0, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void performAction(Bundle bundle0, zzn zzn0, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void registerOnMeasurementEventListener(zzs zzs0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void resetAnalyticsData(long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void setConditionalUserProperty(Bundle bundle0, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void setCurrentScreen(IObjectWrapper iObjectWrapper0, String s, String s1, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void setDataCollectionEnabled(boolean z) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void setEventInterceptor(zzs zzs0) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void setInstanceIdProvider(zzt zzt0) throws RemoteException {
        this.zza();
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void setMeasurementEnabled(boolean z, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void setMinimumSessionDuration(long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void setSessionTimeoutDuration(long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void setUserId(String s, long v) throws RemoteException {
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void setUserProperty(String s, String s1, IObjectWrapper iObjectWrapper0, boolean z, long v) throws RemoteException {
        this.zza();
        Object object0 = ObjectWrapper.unwrap(iObjectWrapper0);
        this.zza.zzh().zza(s, s1, object0, z, v);
    }

    @Override  // com.google.android.gms.internal.measurement.zzm
    public void unregisterOnMeasurementEventListener(zzs zzs0) throws RemoteException {
        this.zza();
        zzhp zzhp0 = (zzhp)this.zzb.remove(Integer.valueOf(zzs0.zza()));
        if(zzhp0 == null) {
            zzhp0 = new zzb(this, zzs0);
        }
        this.zza.zzh().zzb(zzhp0);
    }

    private final void zza() {
    }

    private final void zza(zzn zzn0, String s) {
        this.zza.zzi().zza(zzn0, s);
    }
}

