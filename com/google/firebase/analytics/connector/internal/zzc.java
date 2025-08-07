package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AnalyticsConnector.AnalyticsConnectorListener;
import java.util.HashSet;
import java.util.Set;

public final class zzc implements zza {
    Set zza;
    private AnalyticsConnectorListener zzb;
    private AppMeasurement zzc;
    private zzf zzd;

    public zzc(AppMeasurement appMeasurement0, AnalyticsConnectorListener analyticsConnector$AnalyticsConnectorListener0) {
    }

    static AnalyticsConnectorListener zza(zzc zzc0) {
    }

    @Override  // com.google.firebase.analytics.connector.internal.zza
    public final AnalyticsConnectorListener zza() {
        return this.zzb;
    }

    @Override  // com.google.firebase.analytics.connector.internal.zza
    public final void zza(Set set0) {
        this.zza.clear();
        Set set1 = this.zza;
        HashSet hashSet0 = new HashSet();
        for(Object object0: set0) {
            String s = (String)object0;
            if(hashSet0.size() >= 50) {
                break;
            }
            if(!zzd.zzd(s) || !zzd.zzc(s)) {
                continue;
            }
            hashSet0.add(zzd.zzf(s));
        }
        set1.addAll(hashSet0);
    }

    @Override  // com.google.firebase.analytics.connector.internal.zza
    public final void zzb() {
    }
}

