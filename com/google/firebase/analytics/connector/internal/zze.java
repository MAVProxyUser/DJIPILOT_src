package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.analytics.connector.AnalyticsConnector.AnalyticsConnectorListener;
import java.util.Set;

public final class zze implements zza {
    private AnalyticsConnectorListener zza;
    private AppMeasurement zzb;
    private zzg zzc;

    public zze(AppMeasurement appMeasurement0, AnalyticsConnectorListener analyticsConnector$AnalyticsConnectorListener0) {
        this.zza = analyticsConnector$AnalyticsConnectorListener0;
        this.zzb = appMeasurement0;
        this.zzc = new zzg(this);
        this.zzb.registerOnMeasurementEventListener(this.zzc);
    }

    static AnalyticsConnectorListener zza(zze zze0) {
    }

    @Override  // com.google.firebase.analytics.connector.internal.zza
    public final AnalyticsConnectorListener zza() {
    }

    @Override  // com.google.firebase.analytics.connector.internal.zza
    public final void zza(Set set0) {
    }

    @Override  // com.google.firebase.analytics.connector.internal.zza
    public final void zzb() {
    }
}

