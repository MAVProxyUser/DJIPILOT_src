package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzgq;
import com.google.android.gms.measurement.internal.zzhl;
import com.google.android.gms.measurement.internal.zzhn;
import com.google.android.gms.measurement.internal.zzho;
import com.google.android.gms.measurement.internal.zzhp;
import com.google.android.gms.measurement.internal.zzhq;
import com.google.android.gms.measurement.internal.zziq;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class AppMeasurement {
    public static class ConditionalUserProperty {
        public boolean mActive;
        public String mAppId;
        public long mCreationTimestamp;
        public String mExpiredEventName;
        public Bundle mExpiredEventParams;
        public String mName;
        public String mOrigin;
        public long mTimeToLive;
        public String mTimedOutEventName;
        public Bundle mTimedOutEventParams;
        public String mTriggerEventName;
        public long mTriggerTimeout;
        public String mTriggeredEventName;
        public Bundle mTriggeredEventParams;
        public long mTriggeredTimestamp;
        public Object mValue;

        public ConditionalUserProperty() {
        }

        private ConditionalUserProperty(Bundle bundle0) {
        }

        ConditionalUserProperty(Bundle bundle0, zza zza0) {
        }

        public ConditionalUserProperty(ConditionalUserProperty appMeasurement$ConditionalUserProperty0) {
        }

        private final Bundle zza() {
        }

        static Bundle zza(ConditionalUserProperty appMeasurement$ConditionalUserProperty0) {
        }
    }

    public static final class Event extends zzhl {
        public static final String AD_REWARD;
        public static final String APP_EXCEPTION;

    }

    public interface EventInterceptor extends zzhq {
        @Override  // com.google.android.gms.measurement.internal.zzhq
        void interceptEvent(String arg1, String arg2, Bundle arg3, long arg4);
    }

    public interface OnEventListener extends zzhp {
        @Override  // com.google.android.gms.measurement.internal.zzhp
        void onEvent(String arg1, String arg2, Bundle arg3, long arg4);
    }

    public static final class Param extends zzho {
        public static final String FATAL;
        public static final String TIMESTAMP;
        public static final String TYPE;

    }

    public static final class UserProperty extends zzhn {
        public static final String FIREBASE_LAST_NOTIFICATION;

    }

    public static final String CRASH_ORIGIN;
    public static final String FCM_ORIGIN;
    public static final String FIAM_ORIGIN;
    private static volatile AppMeasurement zza;
    private final zzgq zzb;
    private final zziq zzc;
    private final boolean zzd;

    private AppMeasurement(zzgq zzgq0) {
    }

    private AppMeasurement(zziq zziq0) {
    }

    public void beginAdUnitExposure(String s) {
        if(this.zzd) {
            this.zzc.zza(s);
            return;
        }
        this.zzb.zzz().zza(s, this.zzb.zzm().elapsedRealtime());
    }

    public void clearConditionalUserProperty(String s, String s1, Bundle bundle0) {
    }

    protected void clearConditionalUserPropertyAs(String s, String s1, String s2, Bundle bundle0) {
    }

    public void endAdUnitExposure(String s) {
    }

    public long generateEventId() {
    }

    public String getAppInstanceId() {
    }

    public Boolean getBoolean() {
    }

    public List getConditionalUserProperties(String s, String s1) {
        List list0 = this.zzd ? this.zzc.zza(s, s1) : this.zzb.zzh().zza(s, s1);
        List list1 = new ArrayList((list0 == null ? 0 : list0.size()));
        for(Object object0: list0) {
            ((ArrayList)list1).add(new ConditionalUserProperty(((Bundle)object0), null));
        }
        return list1;
    }

    protected List getConditionalUserPropertiesAs(String s, String s1, String s2) {
    }

    public String getCurrentScreenClass() {
    }

    public String getCurrentScreenName() {
    }

    public Double getDouble() {
    }

    public String getGmpAppId() {
    }

    public static AppMeasurement getInstance(Context context0) {
    }

    public Integer getInteger() {
    }

    public Long getLong() {
    }

    public int getMaxUserProperties(String s) {
    }

    public String getString() {
    }

    protected Map getUserProperties(String s, String s1, boolean z) {
    }

    public Map getUserProperties(boolean z) {
    }

    protected Map getUserPropertiesAs(String s, String s1, String s2, boolean z) {
    }

    public void logEventInternal(String s, String s1, Bundle bundle0) {
    }

    public void logEventInternalNoInterceptor(String s, String s1, Bundle bundle0, long v) {
        if(this.zzd) {
            this.zzc.zza(s, s1, bundle0, v);
            return;
        }
        this.zzb.zzh().zza(s, s1, bundle0, true, false, v);
    }

    public void registerOnMeasurementEventListener(OnEventListener appMeasurement$OnEventListener0) {
    }

    public void setConditionalUserProperty(ConditionalUserProperty appMeasurement$ConditionalUserProperty0) {
    }

    protected void setConditionalUserPropertyAs(ConditionalUserProperty appMeasurement$ConditionalUserProperty0) {
    }

    public void setEventInterceptor(EventInterceptor appMeasurement$EventInterceptor0) {
    }

    public void setMeasurementEnabled(boolean z) {
    }

    public void setUserPropertyInternal(String s, String s1, Object object0) {
        Preconditions.checkNotEmpty(s);
        if(this.zzd) {
            this.zzc.zza(s, s1, object0);
            return;
        }
        this.zzb.zzh().zza(s, s1, object0, true);
    }

    public void unregisterOnMeasurementEventListener(OnEventListener appMeasurement$OnEventListener0) {
    }

    public static AppMeasurement zza(Context context0, Bundle bundle0) {
    }

    private static AppMeasurement zza(Context context0, String s, String s1) {
    }

    public final void zza(boolean z) {
        if(this.zzd) {
            this.zzc.zzb(z);
            return;
        }
        this.zzb.zzh().zzb(z);
    }

    private static zziq zzb(Context context0, Bundle bundle0) {
    }
}

