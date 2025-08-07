package com.google.firebase.analytics.connector;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.DataCollectionDefaultChange;
import com.google.firebase.FirebaseApp;
import com.google.firebase.events.Event;
import com.google.firebase.events.Subscriber;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class AnalyticsConnectorImpl implements AnalyticsConnector {
    final Map zza;
    private static volatile AnalyticsConnector zzb;
    private final AppMeasurement zzc;

    private AnalyticsConnectorImpl(AppMeasurement appMeasurement0) {
    }

    @Override  // com.google.firebase.analytics.connector.AnalyticsConnector
    public void clearConditionalUserProperty(String s, String s1, Bundle bundle0) {
    }

    @Override  // com.google.firebase.analytics.connector.AnalyticsConnector
    public List getConditionalUserProperties(String s, String s1) {
    }

    public static AnalyticsConnector getInstance() {
    }

    public static AnalyticsConnector getInstance(FirebaseApp firebaseApp0) {
    }

    public static AnalyticsConnector getInstance(FirebaseApp firebaseApp0, Context context0, Subscriber subscriber0) {
        Preconditions.checkNotNull(firebaseApp0);
        Preconditions.checkNotNull(context0);
        Preconditions.checkNotNull(subscriber0);
        Preconditions.checkNotNull(context0.getApplicationContext());
        if(AnalyticsConnectorImpl.zzb == null) {
            Class class0 = AnalyticsConnectorImpl.class;
            synchronized(class0) {
                if(AnalyticsConnectorImpl.zzb == null) {
                    Bundle bundle0 = new Bundle(1);
                    if(firebaseApp0.isDefaultApp()) {
                        subscriber0.subscribe(DataCollectionDefaultChange.class, zzb.zza, zza.zza);
                        bundle0.putBoolean("dataCollectionDefaultEnabled", firebaseApp0.isDataCollectionDefaultEnabled());
                    }
                    AnalyticsConnectorImpl.zzb = new AnalyticsConnectorImpl(AppMeasurement.zza(context0, bundle0));
                }
                return AnalyticsConnectorImpl.zzb;
            }
        }
        return AnalyticsConnectorImpl.zzb;
    }

    @Override  // com.google.firebase.analytics.connector.AnalyticsConnector
    public int getMaxUserProperties(String s) {
    }

    @Override  // com.google.firebase.analytics.connector.AnalyticsConnector
    public Map getUserProperties(boolean z) {
    }

    @Override  // com.google.firebase.analytics.connector.AnalyticsConnector
    public void logEvent(String s, String s1, Bundle bundle0) {
    }

    @Override  // com.google.firebase.analytics.connector.AnalyticsConnector
    public AnalyticsConnectorHandle registerAnalyticsConnectorListener(String s, AnalyticsConnectorListener analyticsConnector$AnalyticsConnectorListener0) {

        class com.google.firebase.analytics.connector.AnalyticsConnectorImpl.1 implements AnalyticsConnectorHandle {
            private final String zza;
            private final AnalyticsConnectorImpl zzb;

            com.google.firebase.analytics.connector.AnalyticsConnectorImpl.1(String s) {
                AnalyticsConnectorImpl.this = analyticsConnectorImpl0;
                this.zza = s;
                super();
            }

            @Override  // com.google.firebase.analytics.connector.AnalyticsConnector$AnalyticsConnectorHandle
            public void registerEventNames(Set set0) {
            }

            @Override  // com.google.firebase.analytics.connector.AnalyticsConnector$AnalyticsConnectorHandle
            public void unregister() {
            }

            @Override  // com.google.firebase.analytics.connector.AnalyticsConnector$AnalyticsConnectorHandle
            public void unregisterEventNames() {
            }
        }

    }

    @Override  // com.google.firebase.analytics.connector.AnalyticsConnector
    public void setConditionalUserProperty(ConditionalUserProperty analyticsConnector$ConditionalUserProperty0) {
    }

    @Override  // com.google.firebase.analytics.connector.AnalyticsConnector
    public void setUserProperty(String s, String s1, Object object0) {
    }

    static final void zza(Event event0) {
    }

    static boolean zza(AnalyticsConnectorImpl analyticsConnectorImpl0, String s) {
    }

    private final boolean zza(String s) {
    }
}

