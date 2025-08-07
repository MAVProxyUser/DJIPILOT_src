package dji.internal.analytics;

import android.os.Build.VERSION;
import android.os.Build;
import com.dji.frame.util.V_JsonUtil;
import dji.common.bus.LogicEventBus;
import dji.common.bus.UXSDKEventBus.UXSDKEvent;
import dji.common.bus.UXSDKEventBus;
import dji.common.error.DJIError;
import dji.common.flightcontroller.FlightControllerState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.analytics.helper.DJIAnalyticsFlightStatusManager;
import dji.internal.analytics.helper.DJIAnalyticsHeaderManager;
import dji.internal.analytics.helper.DJIAnalyticsTimeOutHelper;
import dji.internal.analytics.listener.DJIAnalyticsEventListener;
import dji.internal.analytics.local.DJIAnalyticsDatabaseController.OnCacheStatusChangeListener;
import dji.internal.analytics.local.DJIAnalyticsDatabaseController;
import dji.internal.logics.LogicManager.SDKRegistrationEvent;
import dji.internal.logics.LogicManager;
import dji.internal.network.BaseRemoteService.SDKRemoteServiceCallback;
import dji.internal.network.DJIFeatureFlags;
import dji.internal.network.RemoteServerController;
import dji.publics.DJIObject.DJICrashHandler.CrashCallback;
import dji.sdk.base.BaseProduct;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.retrofit2.Response;
import dji.thirdparty.rx.functions.Action1;
import dji.thirdparty.rx.schedulers.Schedulers;
import dji.thirdparty.rx.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public class DJIAnalyticsEngine {
    class AnalyticsCrashHandler implements CrashCallback {
        final DJIAnalyticsEngine jmn;
        private static final int jmp;
        private static final String jmq;
        private static final String jmr;
        private static final String jms;
        private static final String jmt;

        AnalyticsCrashHandler(DJIAnalyticsEngine dJIAnalyticsEngine0) {
        }

        void destroy() {
        }

        @Override  // dji.publics.DJIObject.DJICrashHandler$CrashCallback
        public void onCallback(String s) {
        }
    }

    static class LazyHolder {
        private static final DJIAnalyticsEngine jmu;

        static {
        }

        static DJIAnalyticsEngine cWB() {
        }
    }

    public static final String AIRCRAFT_BATTERY_LEVEL_EXTRA_KEY;
    public static final String AIRCRAFT_BATTER_LEVEL_EXTRA_KEY;
    public static final String AIRCRAFT_DISPLACEMENT_EXTRA_KEY;
    public static final String ANALYTICS_CATEGORY;
    public static final String ANALYTICS_CHUNK_UPLOAD_ATTEMPT_EVENT_NAME;
    public static final String ANDROID_INFO_EVENT_NAME;
    public static final String AVERAGE_ALTITUDE_EXTRA_KEY;
    public static final String AVERAGE_HORIZONTAL_VELOCITY_EXTRA_KEY;
    public static final String CAMERA_CATEGORY;
    public static final String COMPONENT_INDEX;
    public static final String CONNECTED_SESSION_END_EVENT_NAME;
    public static final String CONNECTED_SESSION_START_EVENT_NAME;
    public static final String DEFAULT_STRING_VALUE;
    public static final String DEVICDE_MODEL_KEY;
    public static final String DID_AIRCRAFT_GO_HOME_EXTRA_KEY;
    public static final String DID_LOW_BATTERY_WARNING_LEVELS_TRIGGER_EXTRA_KEY;
    public static final String DID_VERY_LOW_BATTERY_WARNING_TRIGGER_EXTRA_KEY;
    public static final String DISCONNECTS_COUNT_EXTRA_KEY;
    public static final String DISCONNECT_DURATIONS_EXTRA_KEY;
    public static final String DISCONNECT_DURATION_EXTRA_KEY;
    public static final String DISCONNECT_START_TIME_EXTRA_KEY;
    public static final String ENABLE_CUSTOM_UNLOCK_ZONE_FAILED_EVENT;
    public static final String ENABLE_CUSTOM_UNLOCK_ZONE_SUCCESS_EVENT;
    private static final String EVENT_UPLOAD_FAILED;
    private static final String EVENT_UPLOAD_RETRY;
    private static final String EVENT_UPLOAD_SUCCESS;
    public static final String FLIGHT_CATEGORY;
    public static final String FLIGHT_ENDING_TYPE_EXTRA_KEY;
    public static final String FLIGHT_END_EVENT;
    public static final String FLIGHT_HUB_CATEGORY;
    public static final String FLIGHT_HUB_START_FAILED_EVENT;
    public static final String FLIGHT_HUB_START_STOP_EVENT;
    public static final String FLIGHT_HUB_START_SUCCESS_EVENT;
    public static final String FLIGHT_MODES_EXTRA_KEY;
    public static final String FLIGHT_MODE_EXTRA_KEY;
    public static final String FLIGHT_MODE_TYPE_EXTRA_KEY;
    public static final String FLIGHT_START_EVENT;
    public static final String FLIGHT_TIME_EXTRA_KEY;
    public static final String FLY_SAFE_CATEGORY;
    public static final String FLY_SAFE_DB_LOAD_ERROR;
    public static final String FLY_SAFE_DB_LOAD_ERROR_KEY;
    public static final String FLY_ZONE_STATE_CHECKING_EVENT;
    public static final String FLY_ZONE_UNLOCK_FAILED_EVENT;
    public static final String FLY_ZONE_UNLOCK_SUCCESS_EVENT;
    public static final String HTTP_STATUS_CODE;
    public static final String INTERFACE_CATEGORY;
    public static final String KEY_MANAGER;
    public static final String LDM_CATEGORY;
    public static final String LDM_DISABLE_EVENT;
    public static final String LDM_ENABLE_EVENT;
    public static final String LIVE_STREAM_CATEGORY;
    public static final String LIVE_STREAM_START_FAILED_EVENT;
    public static final String LIVE_STREAM_START_SUCCESS_EVENT;
    public static final String LIVE_STREAM_STOP_EVENT;
    public static final String MAXIMUM_ALTITUDE_EXTRA_KEY;
    public static final String MAXIMUM_HORIZONTAL_VELOCITY_EXTRA_KEY;
    public static final String MAXIMUM_VERTICAL_VELOCITY_EXTRA_KEY;
    public static final String METHOD_NAME;
    public static final String MINIMUM_ALTITUDE_EXTRA_KEY;
    public static final String MINIMUM_VERTICAL_VELOCITY_EXTRA_KEY;
    public static final String NETWORKING_ENABLED;
    public static final String NUMBER_OF_SATELLITES_FROM_AIRCRAFT_EXTRA_KEY;
    public static final String NUMBER_OF_SATELLITES_FROM_RC_EXTRA_KEY;
    public static final String OS_VERSION_KEY;
    public static final String PARAM_EXTRA_KEY;
    public static final String PAYLOAD_CATEGORY;
    public static final String RC_BATTERY_LEVEL_EXTRA_KEY;
    public static final String REGISTERED_SESSION_END_EVENT_NAME;
    public static final String REGISTERED_SESSION_START_EVENT_NAME;
    public static final String REGISTERED_SESSION_SUCCESS_EVENT_NAME;
    public static final String REMOTE_CONTROLLER_BATTER_LEVEL_EXTRA_KEY;
    public static final String RETRY_INTERVAL;
    public static final String SESSION_EVENT_CATEGORY;
    public static final String SET_VALUE;
    public static final String SUB_COMPONENT_INDEX;
    public static final String SUB_COMPONENT_NAME;
    public static final String TIME_ACTIVATED_EXTRA_KEY;
    public static final String TOTAL_FLIGHT_DISTANCE_EXTRA_KEY;
    private AnalyticsCrashHandler analyticsCrashHandler;
    private DJIAnalyticsEventListener analyticsEventListener;
    private DJIParamAccessListener connectionListener;
    private DJIFeatureFlags currentFlags;
    private DJIAnalyticsDatabaseController databaseEngine;
    private PublishSubject databaseEngineSubject;
    private boolean isAnalyticsEngineInited;
    private static AtomicBoolean isEnabled;
    private boolean isProductConnected;
    private boolean isSendingToServer;
    private boolean isSyncingEnabled;
    private OnCacheStatusChangeListener onCacheStatusChangeListener;
    private BaseProduct product;
    private RemoteServerController serverEngine;

    static {
        DJIAnalyticsEngine.isEnabled = new AtomicBoolean(true);
    }

    private DJIAnalyticsEngine() {
        this.isProductConnected = false;
        this.isAnalyticsEngineInited = false;
        this.serverEngine = null;
        this.isSendingToServer = false;
        this.isSyncingEnabled = true;
        this.onCacheStatusChangeListener = new OnCacheStatusChangeListener() {
            final DJIAnalyticsEngine jmn;

            @Override  // dji.internal.analytics.local.DJIAnalyticsDatabaseController$OnCacheStatusChangeListener
            public void cWA() {
            }

            @Override  // dji.internal.analytics.local.DJIAnalyticsDatabaseController$OnCacheStatusChangeListener
            public void cWz() {
                if((DJIAnalyticsEngine.access$000(this.jmn)) && !DJIAnalyticsEngine.access$100(this.jmn)) {
                    DJIAnalyticsTimeOutHelper.startTimer();
                    List list0 = DJIAnalyticsEngine.access$200(this.jmn).cWF();
                    if(list0 != null && !list0.isEmpty()) {
                        this.jmn.sendLocalEventsToServer(list0);
                    }
                }
            }

            @Override  // dji.internal.analytics.local.DJIAnalyticsDatabaseController$OnCacheStatusChangeListener
            public void j(long v) {
            }
        };
        this.currentFlags = new DJIFeatureFlags();
        this.analyticsEventListener = null;
        this.connectionListener = null;
        DJISDKManager dJISDKManager0 = DJISDKManager.getInstance();
        dji.internal.analytics.DJIAnalyticsEngine.2 dJIAnalyticsEngine$20 = new Action1() {
            final DJIAnalyticsEngine jmn;

            {
                DJIAnalyticsEngine.this = dJIAnalyticsEngine0;
                super();
            }

            @Override  // dji.thirdparty.rx.functions.Action1
            public void call(Object object0) {
                if((object0 instanceof UXSDKEvent)) {
                    String s = ((UXSDKEvent)object0).getEventName();
                    String s1 = ((UXSDKEvent)object0).getCategoryName();
                    Map map0 = ((UXSDKEvent)object0).getExtras();
                    DJIAnalyticsEngine.this.track(s, s1, map0);
                }
            }
        };
        dJISDKManager0.addSubscription(UXSDKEventBus.getInstance().register(UXSDKEvent.class).subscribeOn(Schedulers.computation()).subscribe(dJIAnalyticsEngine$20));
        DJIAnalyticsFlightStatusManager.getInstance().init();
        DJIAnalyticsHeaderManager.getInstance().init();
        -..Lambda.DJIAnalyticsEngine.Yy_GpkSRsEF_C4UdSSVef0Xsd-M -$$Lambda$DJIAnalyticsEngine$Yy_GpkSRsEF_C4UdSSVef0Xsd-M0 = new -..Lambda.DJIAnalyticsEngine.Yy_GpkSRsEF_C4UdSSVef0Xsd-M(this);
        LogicManager.getInstance().addSubscription(LogicEventBus.getInstance().register(SDKRegistrationEvent.class).subscribeOn(Schedulers.computation()).subscribe(-$$Lambda$DJIAnalyticsEngine$Yy_GpkSRsEF_C4UdSSVef0Xsd-M0));
    }

    DJIAnalyticsEngine(dji.internal.analytics.DJIAnalyticsEngine.1 dJIAnalyticsEngine$10) {
    }

    static boolean access$000(DJIAnalyticsEngine dJIAnalyticsEngine0) {
    }

    static boolean access$100(DJIAnalyticsEngine dJIAnalyticsEngine0) {
    }

    static boolean access$102(DJIAnalyticsEngine dJIAnalyticsEngine0, boolean z) {
    }

    static DJIAnalyticsDatabaseController access$200(DJIAnalyticsEngine dJIAnalyticsEngine0) {
    }

    public void destroy() {
    }

    public void disableSyncing() {
    }

    private DJIFeatureFlags getCurrentFlags() {
    }

    private List getEventIds(List list0) {
    }

    public static DJIAnalyticsEngine getInstance() {
        return LazyHolder.cWB();
    }

    public BaseProduct getProductInstance() {
    }

    public void init() {

        class dji.internal.analytics.DJIAnalyticsEngine.3 implements DJIParamAccessListener {
            final DJIAnalyticsEngine jmn;

            dji.internal.analytics.DJIAnalyticsEngine.3() {
                DJIAnalyticsEngine.this = dJIAnalyticsEngine0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    public void lambda$new$0$DJIAnalyticsEngine(SDKRegistrationEvent logicManager$SDKRegistrationEvent0) {
    }

    private void sendLocalEventsToServer(List list0) {

        class dji.internal.analytics.DJIAnalyticsEngine.5 implements SDKRemoteServiceCallback {
            final DJIAnalyticsEngine jmn;
            final List jmo;

            dji.internal.analytics.DJIAnalyticsEngine.5(List list0) {
                DJIAnalyticsEngine.this = dJIAnalyticsEngine0;
                this.jmo = list0;
                super();
            }

            @Override  // dji.internal.network.BaseRemoteService$SDKRemoteServiceCallback
            public void onFailure() {
            }

            @Override  // dji.internal.network.BaseRemoteService$SDKRemoteServiceCallback
            public void onSuccess(Object object0) {
                HashMap hashMap0 = new HashMap();
                hashMap0.put("HTTPStatusCode", Integer.valueOf(((Response)object0).code()));
                if(DJIAnalyticsEngine.getInstance().getCurrentFlags() != null) {
                    hashMap0.put("networkingEnabled", Boolean.valueOf(DJIAnalyticsEngine.getInstance().getCurrentFlags().isNetworkingEnabled()));
                }
                hashMap0.put("retryInterval", Long.valueOf(DJIAnalyticsTimeOutHelper.getMinimumWaitTime()));
                DJIAnalyticsEngine.getInstance().track("AnalyticsChunkUploadAttempt", "Analytics", hashMap0);
                DJIAnalyticsEngine.access$200(DJIAnalyticsEngine.this).cWG();
                DJIAnalyticsEngine.access$102(DJIAnalyticsEngine.this, false);
            }
        }

    }

    private void sendLocalEventsToServer(List list0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.internal.analytics.DJIAnalyticsEngine.4 implements SDKRemoteServiceCallback {
            final DJIAnalyticsEngine jmn;
            final CompletionCallback val$callback;

            dji.internal.analytics.DJIAnalyticsEngine.4(DJIAnalyticsEngine dJIAnalyticsEngine0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.internal.network.BaseRemoteService$SDKRemoteServiceCallback
            public void onFailure() {
                CompletionCallback commonCallbacks$CompletionCallback0 = this.val$callback;
                if(commonCallbacks$CompletionCallback0 != null) {
                    commonCallbacks$CompletionCallback0.onResult(DJIError.COMMON_UNKNOWN);
                }
            }

            @Override  // dji.internal.network.BaseRemoteService$SDKRemoteServiceCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void setAnalyticsEventListener(DJIAnalyticsEventListener dJIAnalyticsEventListener0) {
        this.analyticsEventListener = dJIAnalyticsEventListener0;
    }

    public void track(String s) {
        this.track(s, null, null);
    }

    public void track(String s, String s1) {
    }

    public void track(String s, String s1, Map map0) {
    }

    public void track(String s, String s1, Map map0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void track(String s, Map map0) {
    }

    public void trackAppRegisterEnd() {
        if(this.isAnalyticsEngineInited) {
            this.track("RegisteredSessionEnd", "Session", null);
        }
    }

    public void trackAppRegisterStart() {
    }

    public void trackConnectedSessionEnd() {
        this.track("ConnectedSessionEnd", "Session", null);
    }

    public void trackConnectedSessionStart() {
    }

    public void trackFlightControllerStateChanged(FlightControllerState flightControllerState0) {
        DJIAnalyticsFlightStatusManager.getInstance().notifyCurrentFlightControllerStateChange(flightControllerState0);
    }

    public void trackFlySafeLoadingDbError(DJIError dJIError0) {
    }

    public void trackRefreshProductConnectionStatus(boolean z) {
        if(!this.isAnalyticsEngineInited) {
            return;
        }
        if(DJIAnalyticsEngine.isEnabled.get()) {
            if(z != this.isProductConnected) {
                if(z) {
                    this.product = DJISDKManager.getInstance().getProduct();
                    if(this.product != null) {
                        DJIAnalyticsHeaderManager.getInstance().markProductConnect();
                        DJIAnalyticsFlightStatusManager.getInstance().markProductConnect();
                        this.isProductConnected = true;
                    }
                }
                else {
                    DJIAnalyticsHeaderManager.getInstance().markProductDisconnect();
                    this.databaseEngine.cWH();
                    DJIAnalyticsFlightStatusManager.getInstance().markProductDisconnect();
                    this.isProductConnected = false;
                }
            }
            DJIAnalyticsHeaderManager.getInstance().refreshProductInformation();
            DJIAnalyticsFlightStatusManager.getInstance().refreshProductInformation();
        }
    }

    public void trackRegisterSuccess() {
    }

    public void trackSystemInfo() {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("support ABI", (Build.VERSION.SDK_INT < 21 ? "N/A" : V_JsonUtil.toJson(Build.SUPPORTED_ABIS)));
        hashMap0.put("API version", Integer.valueOf(Build.VERSION.SDK_INT));
        this.track("AndroidInfo", "Session", hashMap0);
    }

    public void updateConfigBasedOnFlags(DJIFeatureFlags dJIFeatureFlags0) {
    }
}

