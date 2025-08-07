package dji.internal.network;

import dji.internal.DJIAnalyticsSharedPrefs;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public class DJIFeatureFlags implements Serializable {
    public class AnalyticsFlags implements Serializable {
        private int eventCountPerUpload;
        private int eventUploadMaximumFrequency;
        private boolean isDiskPersistenceEnabled;
        private boolean isEnabled;
        private boolean isFleetManagementEnabled;
        private boolean isNetworkingEnabled;
        private int maximumCacheSize;
        private int periodicCacheFlushTimerInterval;
        private int sessionReconnectionGracePeriodTimeInterval;
        private Map throttledKeypaths;

        public AnalyticsFlags() {
            this.isEnabled = true;
            this.isFleetManagementEnabled = true;
            this.isNetworkingEnabled = true;
            this.isDiskPersistenceEnabled = true;
            this.eventCountPerUpload = 20;
            this.periodicCacheFlushTimerInterval = 0;
            this.eventUploadMaximumFrequency = 2;
            this.maximumCacheSize = 2000000;
            this.sessionReconnectionGracePeriodTimeInterval = 300;
        }

        public AnalyticsFlags(boolean z, boolean z1, boolean z2, boolean z3, int v, int v1, int v2, int v3, int v4, Map map0) {
            this.isEnabled = true;
            this.isFleetManagementEnabled = true;
            this.isNetworkingEnabled = true;
            this.isDiskPersistenceEnabled = true;
            this.eventCountPerUpload = 20;
            this.periodicCacheFlushTimerInterval = 0;
            this.eventUploadMaximumFrequency = 2;
            this.maximumCacheSize = 2000000;
            this.sessionReconnectionGracePeriodTimeInterval = 300;
            this.isEnabled = z;
            this.isFleetManagementEnabled = z1;
            this.isNetworkingEnabled = z2;
            this.isDiskPersistenceEnabled = z3;
            this.eventCountPerUpload = v;
            this.periodicCacheFlushTimerInterval = v1;
            this.eventUploadMaximumFrequency = v2;
            this.maximumCacheSize = v3;
            this.sessionReconnectionGracePeriodTimeInterval = v4;
            this.throttledKeypaths = map0;
        }

        static boolean access$1200(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0) {
        }

        static boolean access$1202(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0, boolean z) {
            dJIFeatureFlags$AnalyticsFlags0.isEnabled = z;
            return z;
        }

        static boolean access$1300(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0) {
        }

        static boolean access$1400(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0) {
        }

        static boolean access$1500(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0) {
        }

        static int access$1600(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0) {
        }

        static int access$1602(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0, int v) {
        }

        static int access$1700(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0) {
        }

        static int access$1802(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0, int v) {
        }

        static int access$1900(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0) {
        }

        static int access$1902(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0, int v) {
        }

        static Map access$2000(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0) {
            return dJIFeatureFlags$AnalyticsFlags0.throttledKeypaths;
        }

        static Map access$2002(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0, Map map0) {
        }

        static int access$2102(AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0, int v) {
        }
    }

    public class SDKLogsFlags implements Serializable {
        private List cacheBlackList;
        private List cacheWhiteList;
        private boolean isCollectionOfDelegateCallbackEnabled;
        private boolean isCollectionOfPackListenerEnabled;
        private boolean isCollectionOfPackReceptionEnabled;
        private boolean isCollectionOfPackSendEnabled;
        private boolean isCollectionOfPublicAPIEnabled;
        private boolean isCollectionOfSDKCacheEnabled;
        private boolean isEnabled;
        private int numberOfBookEntriesBeforeSave;
        private List packBlackList;
        private List packWhiteList;

        public SDKLogsFlags(DJIFeatureFlags dJIFeatureFlags0) {
        }

        public SDKLogsFlags(DJIFeatureFlags dJIFeatureFlags0, int v, boolean z, boolean z1, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, List list0, List list1, List list2, List list3) {
        }

        static boolean access$000(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static boolean access$002(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0, boolean z) {
        }

        static int access$100(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static List access$1000(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static List access$1100(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static boolean access$200(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static boolean access$300(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static boolean access$400(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static boolean access$500(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static boolean access$600(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static boolean access$700(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static List access$800(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }

        static List access$900(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0) {
        }
    }

    public static final boolean DEFAULT_ANALYTICS_ENABLED;
    public static final boolean DEFAULT_BOOLEAN_VALUE;
    public static final int DEFAULT_EVENT_BLOCK_SIZE;
    public static final int DEFAULT_EVENT_UPLOAD_MAXIMUM_FREQUENCY;
    public static final int DEFAULT_INT_VALUE;
    public static final int DEFAULT_MAXIMUM_CACHE_SIZE;
    public static final boolean DEFAULT_SDKLOG_ENABLED;
    public static final int DEFAULT_SESSION_TIMEOUT;
    private static final String EVENT_COUNT_PER_UPLOAD_KEY;
    private static final String EVENT_UPLOAD_MAXIMUM_FREQUENCY_KEY;
    private static final String IS_ANALYTICS_ENABLED_KEY;
    private static final String IS_COLLECTION_ENABLED_KEY;
    private static final String MAXIMUM_CACHE_SIZE_KEY;
    private static final String SESSION_TIME_INTERVAL;
    private static final String THROTTLING_PATH_KEY;
    private static final String THROTTLING_VALUE_KEY;
    private AnalyticsFlags analyticFlags;
    private SDKLogsFlags sdkLogsFlags;
    private static final long serialVersionUID;

    public DJIFeatureFlags() {
    }

    public DJIFeatureFlags(SDKLogsFlags dJIFeatureFlags$SDKLogsFlags0, AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0) {
    }

    public List getCacheBlackList() {
    }

    public List getCacheWhiteList() {
    }

    public int getEventCountPerUpload() {
    }

    public int getEventUploadMaximumFrequency() {
    }

    public int getMaximumCacheSize() {
        return this.analyticFlags == null ? 2000000 : AnalyticsFlags.access$1900(this.analyticFlags);
    }

    public int getNumberOfBookEntriesBeforeSave() {
    }

    public List getPackBlackList() {
    }

    public List getPackWhiteList() {
    }

    public int getPeriodicCacheFlushTimerInterval() {
        return this.analyticFlags == null ? 0 : AnalyticsFlags.access$1700(this.analyticFlags);
    }

    public int getSessionReconnectionGracePeriodTimeInterval() {
        return this.analyticFlags == null ? 300 : this.analyticFlags.sessionReconnectionGracePeriodTimeInterval;
    }

    public Map getThrottling() {
    }

    public boolean hasFlags() {
    }

    public boolean isAnalyticsEnabled() {
        return this.analyticFlags == null ? true : AnalyticsFlags.access$1200(this.analyticFlags);
    }

    public boolean isCollectionOfDelegateCallbackEnabled() {
    }

    public boolean isCollectionOfPackListenerEnabled() {
    }

    public boolean isCollectionOfPackReceptionEnabled() {
    }

    public boolean isCollectionOfPackSendEnabled() {
    }

    public boolean isCollectionOfPublicAPIEnabled() {
    }

    public boolean isCollectionOfSDKCacheEnabled() {
        return this.sdkLogsFlags == null ? true : SDKLogsFlags.access$400(this.sdkLogsFlags);
    }

    public boolean isDiskPersistenceEnabled() {
    }

    public boolean isFleetManagementEnabled() {
    }

    public boolean isNetworkingEnabled() {
    }

    public boolean isSDKLogsEnabled() {
    }

    public static DJIFeatureFlags loadFromLocal() {
        DJIFeatureFlags dJIFeatureFlags0 = new DJIFeatureFlags();
        if(DJIAnalyticsSharedPrefs.containsKey("is_analytics_enable")) {
            AnalyticsFlags.access$1202(dJIFeatureFlags0.analyticFlags, DJIAnalyticsSharedPrefs.vr("is_analytics_enable"));
        }
        else {
            AnalyticsFlags.access$1202(dJIFeatureFlags0.analyticFlags, true);
        }
        if(DJIAnalyticsSharedPrefs.containsKey("is_collection_enabled")) {
            SDKLogsFlags.access$002(dJIFeatureFlags0.sdkLogsFlags, DJIAnalyticsSharedPrefs.vr("is_collection_enabled"));
        }
        else {
            SDKLogsFlags.access$002(dJIFeatureFlags0.sdkLogsFlags, true);
        }
        if(DJIAnalyticsSharedPrefs.containsKey("event_count_per_upload")) {
            AnalyticsFlags.access$1602(dJIFeatureFlags0.analyticFlags, DJIAnalyticsSharedPrefs.vp("event_count_per_upload"));
        }
        else {
            AnalyticsFlags.access$1602(dJIFeatureFlags0.analyticFlags, 20);
        }
        if(DJIAnalyticsSharedPrefs.containsKey("event_upload_maximum_frequency")) {
            AnalyticsFlags.access$1802(dJIFeatureFlags0.analyticFlags, DJIAnalyticsSharedPrefs.vp("event_upload_maximum_frequency"));
        }
        else {
            AnalyticsFlags.access$1802(dJIFeatureFlags0.analyticFlags, 2);
        }
        if(DJIAnalyticsSharedPrefs.containsKey("maximum_cache_size")) {
            AnalyticsFlags.access$1902(dJIFeatureFlags0.analyticFlags, DJIAnalyticsSharedPrefs.vp("maximum_cache_size"));
        }
        else {
            AnalyticsFlags.access$1902(dJIFeatureFlags0.analyticFlags, 2000000);
        }
        if(DJIAnalyticsSharedPrefs.containsKey("session_reconnection_grace_period_time_interval")) {
            AnalyticsFlags.access$2102(dJIFeatureFlags0.analyticFlags, DJIAnalyticsSharedPrefs.vp("session_reconnection_grace_period_time_interval"));
        }
        else {
            AnalyticsFlags.access$2102(dJIFeatureFlags0.analyticFlags, 300);
        }
        for(int v = 0; DJIAnalyticsSharedPrefs.containsKey(("throttling_path_" + v)); ++v) {
            if(AnalyticsFlags.access$2000(dJIFeatureFlags0.analyticFlags) == null) {
                AnalyticsFlags.access$2002(dJIFeatureFlags0.analyticFlags, new HashMap());
            }
            AnalyticsFlags.access$2000(dJIFeatureFlags0.analyticFlags).put(DJIAnalyticsSharedPrefs.vo(("throttling_path_" + v)), Double.valueOf(DJIAnalyticsSharedPrefs.vo(("throttling_value_" + v))));
        }
        return dJIFeatureFlags0;
    }

    public void saveToLocal() {
        AnalyticsFlags dJIFeatureFlags$AnalyticsFlags0 = this.analyticFlags;
        if(dJIFeatureFlags$AnalyticsFlags0 != null) {
            DJIAnalyticsSharedPrefs.Wwwwww("is_analytics_enable", AnalyticsFlags.access$1200(dJIFeatureFlags$AnalyticsFlags0));
            DJIAnalyticsSharedPrefs.Kkk("event_count_per_upload", AnalyticsFlags.access$1600(this.analyticFlags));
            DJIAnalyticsSharedPrefs.Wwwwww("is_collection_enabled", SDKLogsFlags.access$000(this.sdkLogsFlags));
            DJIAnalyticsSharedPrefs.Kkk("event_upload_maximum_frequency", this.analyticFlags.eventUploadMaximumFrequency);
            DJIAnalyticsSharedPrefs.Kkk("maximum_cache_size", AnalyticsFlags.access$1900(this.analyticFlags));
            DJIAnalyticsSharedPrefs.Kkk("session_reconnection_grace_period_time_interval", this.analyticFlags.sessionReconnectionGracePeriodTimeInterval);
            Map map0 = this.getThrottling();
            if(map0 != null) {
                int v = 0;
                for(Object object0: map0.entrySet()) {
                    String s = (String)((Map.Entry)object0).getKey();
                    Object object1 = ((Map.Entry)object0).getValue();
                    DJIAnalyticsSharedPrefs.Cc(("throttling_path_" + v), s);
                    DJIAnalyticsSharedPrefs.Cc(("throttling_value_" + v), object1.toString());
                    ++v;
                }
            }
        }
    }
}

