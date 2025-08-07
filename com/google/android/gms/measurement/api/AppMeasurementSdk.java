package com.google.android.gms.measurement.api;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.zzx;
import com.google.android.gms.measurement.internal.zzhp;
import com.google.android.gms.measurement.internal.zzhq;
import java.util.List;
import java.util.Map;

public class AppMeasurementSdk {
    public static final class ConditionalUserProperty {
        public static final String ACTIVE;
        public static final String CREATION_TIMESTAMP;
        public static final String EXPIRED_EVENT_NAME;
        public static final String EXPIRED_EVENT_PARAMS;
        public static final String NAME;
        public static final String ORIGIN;
        public static final String TIMED_OUT_EVENT_NAME;
        public static final String TIMED_OUT_EVENT_PARAMS;
        public static final String TIME_TO_LIVE;
        public static final String TRIGGERED_EVENT_NAME;
        public static final String TRIGGERED_EVENT_PARAMS;
        public static final String TRIGGERED_TIMESTAMP;
        public static final String TRIGGER_EVENT_NAME;
        public static final String TRIGGER_TIMEOUT;
        public static final String VALUE;

    }

    public interface EventInterceptor extends zzhq {
        @Override  // com.google.android.gms.measurement.internal.zzhq
        void interceptEvent(String arg1, String arg2, Bundle arg3, long arg4);
    }

    public interface OnEventListener extends zzhp {
        @Override  // com.google.android.gms.measurement.internal.zzhp
        void onEvent(String arg1, String arg2, Bundle arg3, long arg4);
    }

    private final zzx zza;

    public AppMeasurementSdk(zzx zzx0) {
    }

    public void beginAdUnitExposure(String s) {
    }

    public void clearConditionalUserProperty(String s, String s1, Bundle bundle0) {
    }

    public void endAdUnitExposure(String s) {
        this.zza.zzc(s);
    }

    public long generateEventId() {
    }

    public String getAppIdOrigin() {
    }

    public String getAppInstanceId() {
    }

    public List getConditionalUserProperties(String s, String s1) {
    }

    public String getCurrentScreenClass() {
    }

    public String getCurrentScreenName() {
        return this.zza.zzf();
    }

    public String getGmpAppId() {
    }

    public static AppMeasurementSdk getInstance(Context context0) {
    }

    public static AppMeasurementSdk getInstance(Context context0, String s, String s1, String s2, Bundle bundle0) {
    }

    public int getMaxUserProperties(String s) {
    }

    public Map getUserProperties(String s, String s1, boolean z) {
    }

    public void logEvent(String s, String s1, Bundle bundle0) {
    }

    public void logEventNoInterceptor(String s, String s1, Bundle bundle0, long v) {
    }

    public void performAction(Bundle bundle0) {
    }

    public Bundle performActionWithResponse(Bundle bundle0) {
    }

    public void registerOnMeasurementEventListener(OnEventListener appMeasurementSdk$OnEventListener0) {
        this.zza.zza(appMeasurementSdk$OnEventListener0);
    }

    public void setConditionalUserProperty(Bundle bundle0) {
        this.zza.zza(bundle0);
    }

    public void setCurrentScreen(Activity activity0, String s, String s1) {
    }

    public void setEventInterceptor(EventInterceptor appMeasurementSdk$EventInterceptor0) {
    }

    public void setMeasurementEnabled(boolean z) {
    }

    public void setUserProperty(String s, String s1, Object object0) {
        this.zza.zza(s, s1, object0);
    }

    public void unregisterOnMeasurementEventListener(OnEventListener appMeasurementSdk$OnEventListener0) {
    }
}

