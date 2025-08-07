package dji.sdk.flightcontroller;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import dji.common.SDKUtil;
import dji.common.error.DJIError;
import dji.common.error.DJIFlySafeError;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneState;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.LocationUtils;
import dji.flysafe.RTHTipsEventType;
import dji.fscore.jni.JNICommonCallbacks.JNICommonCallbackWith;
import dji.fscore.jni.db.JNIFSBasicDbUpgradeHelper;
import dji.fscore.jni.unlock.JNIFSUnlockManager;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.JNIUnlockCallback;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.JNIUnlockCommonCallbackWith;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.JNIUnlockError;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.UnlockCallbackWithErrorEnum;
import dji.fscore.jni.unlock.JNIUnlockCommonCallbacks.UnlockCommonCallbackWithInfo;
import dji.fscore.jni.unlock.JNIWarnModelWrappers.ShowCDLWarningWrapper;
import dji.fscore.jni.unlock.JNIWarnModelWrappers.ShowTipsWrapper;
import dji.fscore.jni.unlock.JNIWarnModelWrappers.ShowWarningWrapper;
import dji.internal.FirmwareVersionLoader;
import dji.internal.analytics.mission.MissionAnalytics;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.flyzone.CountDownLandingModel.Callback;
import dji.internal.flyzone.CountDownLandingModel;
import dji.internal.flyzone.FlyZoneTipsModel;
import dji.internal.flyzone.FlyZoneWarningModel;
import dji.internal.geofeature.flyforbid.SDKPublicReflect;
import dji.internal.geofeature.flyforbid.Utils;
import dji.internal.util.FlyZoneUtil;
import dji.log.DJILog;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.data.forbid.FlyForbidProtocol;
import dji.midware.data.forbid.WhiteListMapEvent.WhiteListEvents;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataFlycPushForbidDataInfos;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataRcSetMaster.MODE;
import dji.midware.util.BackgroundLooper;
import dji.midware.util.DJIEventBusUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.nfz.AccManager;
import dji.pilot.flyforbid.ChinaAirportWarnManager.AirportWarningAreaTakeoffState;
import dji.pilot.flyforbid.ChinaAirportWarnManager;
import dji.pilot.flyforbid.sdk.SDKFlyZoneWarningState;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlyZoneManager implements DJIParamAccessListener {
    public interface BasicDatabaseUpgradeProgressUpdatedCallback {
        void onUpdate(float arg1);
    }

    private static final int AIRPORT_WARNING_MAX_HEIGHT;
    private static final double AVALIABLE_PA_LATITUDE_IN_SIMULATOR;
    private static final double AVALIABLE_PA_LONGITUDE_IN_SIMULATOR;
    private static final double AVALIABLE_SZ_LATITUDE_IN_SIMULATOR;
    private static final double AVALIABLE_SZ_LONGITUDE_IN_SIMULATOR;
    private static final int DEBUG_VALID_ZONE_RADIUS;
    private static final long DELAY_RESET;
    private static final int MSG_ID_RESET_GO_HOME_HEIGHT;
    private static final int MSG_ID_RESET_MAXHEIGHT;
    private static final int VALID_ZONE_RADIUS;
    private BasicDatabaseUpgradeProgressUpdatedCallback basicDatabaseUpgradeProgressUpdatedCallback;
    private Callback countDownLandingModelCallback;
    private WhiteListEvents curWlMapEvent;
    private int currentMaxHeight;
    private Handler flyForbidSendHandler;
    private dji.common.flysafe.notification.FlySafeNotification.Callback flySafeNotificationCallback;
    private dji.internal.flyzone.FlyZoneCollisionState.Callback flyZoneCollisionStateCallback;
    private dji.common.flightcontroller.flyzone.FlyZoneState.Callback flyZoneStateCallback;
    private dji.internal.flyzone.FlyZoneTipsModel.Callback flyZoneTipsModelCallback;
    private dji.internal.flyzone.FlyZoneWarningModel.Callback flyZoneWarningModelCallback;
    private boolean isNeedNotifyNfzStuck;
    private DJISDKCacheKey keyGoHomeHeight;
    private DJISDKCacheKey keyRcMode;
    private Context mContext;
    private DJISDKCacheKey mKeyMaxHeight;
    private DJIParamAccessListener paramAccessListener;
    private MODE rcMode;
    private CompletionCallbackWith remotePricesDbVersionCallback;
    private int searchRadius;
    private SharedPreferences sharedPref;

    public FlyZoneManager(Context context0) {
        this.curWlMapEvent = WhiteListEvents.OTHER;
        this.mKeyMaxHeight = null;
        this.keyRcMode = null;
        this.keyGoHomeHeight = null;
        this.isNeedNotifyNfzStuck = false;
        this.mContext = context0;
        this.searchRadius = 20000;
        SDKPublicReflect.getInstance().init();
        this.flyForbidSendHandler = new Handler(BackgroundLooper.getLooper(), new Handler.Callback() {
            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {

                class dji.sdk.flightcontroller.FlyZoneManager.1.1 extends Thread {
                    dji.sdk.flightcontroller.FlyZoneManager.1.1(dji.sdk.flightcontroller.FlyZoneManager.1 flyZoneManager$10) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }
        });
        DJIEventBusUtil.register(this);
        FlyForbidProtocol.SEARCH_RADIUS = 20000.0;
        this.sharedPref = DjiSharedPreferencesManager.bg(DJISDKManager.getInstance().getContext());
        this.paramAccessListener = new DJIParamAccessListener() {
            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        };
        this.initCacheKeys();
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, new DJISDKCacheKey[]{this.keyRcMode, this.mKeyMaxHeight});
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.paramAccessListener, new String[]{"SerialNumber"});
    }

    static void access$000(FlyZoneManager flyZoneManager0) {
    }

    static Context access$100(FlyZoneManager flyZoneManager0) {
    }

    static List access$200(FlyZoneManager flyZoneManager0, List list0) {
    }

    static Handler access$300(FlyZoneManager flyZoneManager0) {
    }

    static DJISDKCacheKey access$400(FlyZoneManager flyZoneManager0) {
    }

    static dji.common.flightcontroller.flyzone.FlyZoneState.Callback access$500(FlyZoneManager flyZoneManager0) {
    }

    static dji.internal.flyzone.FlyZoneWarningModel.Callback access$600(FlyZoneManager flyZoneManager0) {
    }

    static dji.internal.flyzone.FlyZoneTipsModel.Callback access$700(FlyZoneManager flyZoneManager0) {
    }

    static Callback access$800(FlyZoneManager flyZoneManager0) {
        return flyZoneManager0.countDownLandingModelCallback;
    }

    private void changeLimitHeight(int v) {

        class dji.sdk.flightcontroller.FlyZoneManager.19 implements DJISetCallback {
            final int val$height;

            dji.sdk.flightcontroller.FlyZoneManager.19(FlyZoneManager flyZoneManager0, int v) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {

                class dji.sdk.flightcontroller.FlyZoneManager.19.1 implements DJISetCallback {
                    dji.sdk.flightcontroller.FlyZoneManager.19.1(dji.sdk.flightcontroller.FlyZoneManager.19 flyZoneManager$190) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJISetCallback
                    public void onFails(DJIError dJIError0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJISetCallback
                    public void onSuccess() {
                    }
                }

            }
        }


        class dji.sdk.flightcontroller.FlyZoneManager.20 implements DJISetCallback {
            dji.sdk.flightcontroller.FlyZoneManager.20(FlyZoneManager flyZoneManager0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                DJILog.d("HeightLimit", "changeLimitHeight failed: " + dJIError0.getDescription(), new Object[0]);
                if(!FlyZoneManager.access$300(FlyZoneManager.this).hasMessages(3)) {
                    FlyZoneManager.access$300(FlyZoneManager.this).sendEmptyMessageDelayed(3, 200L);
                }
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                DJILog.d("HeightLimit", "changeLimitHeight successful", new Object[0]);
            }
        }

    }

    private void checkWarningFly() {
        if(ChinaAirportWarnManager.getInstance().getAirportWarningAreaTakeoffState() == AirportWarningAreaTakeoffState.INSIDE) {
            DJILog.d("HeightLimit", "check warning fly and reset max high", new Object[0]);
            DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(this.mKeyMaxHeight);
            int v = dJISDKCacheParamValue0 == null ? this.currentMaxHeight : ((int)(((Integer)dJISDKCacheParamValue0.getData())));
            DJILog.d("HeightLimit", "current maxHeight: " + v, new Object[0]);
            if(FlyZoneUtil.transformLimitHeight(DJIUSBWifiSwitchManager.getInstance().Kkkkkkkkkkkkkkkk(DJIProductManager.getInstance().dpo()), v) > 120) {
                this.changeLimitHeight(120);
            }
            DJISDKCacheParamValue dJISDKCacheParamValue1 = DJISDKCache.getInstance().getAvailableValue(this.keyGoHomeHeight);
            if(dJISDKCacheParamValue1 == null) {
                DJISDKCache.getInstance().getValue(this.keyGoHomeHeight, null);
                if(!this.flyForbidSendHandler.hasMessages(4)) {
                    this.flyForbidSendHandler.sendEmptyMessageDelayed(4, 200L);
                }
            }
            else if(((int)(((Integer)dJISDKCacheParamValue1.getData()))) > 120) {
                DJISDKCache.getInstance().setValue(this.keyGoHomeHeight, Integer.valueOf(120), new DJISetCallback() {
                    @Override  // dji.sdksharedlib.listener.DJISetCallback
                    public void onFails(DJIError dJIError0) {
                    }

                    @Override  // dji.sdksharedlib.listener.DJISetCallback
                    public void onSuccess() {
                    }
                });
                return;
            }
        }
    }

    public void deleteAllUnlockingLicenses(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.flightcontroller.FlyZoneManager.17 implements JNIUnlockCallback {
            final CompletionCallback val$callback;

            dji.sdk.flightcontroller.FlyZoneManager.17(FlyZoneManager flyZoneManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onFailure(int v) {
                DJIError dJIError0 = DJIError.getDJIError(JNIUnlockError.ofValue(v));
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCallback
            public void onSuccess() {
            }
        }

    }

    public void destroy() {
    }

    public void enableCustomUnlockZone(CustomUnlockZone customUnlockZone0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.flightcontroller.FlyZoneManager.14 implements CompletionCallbackWith {
            final CompletionCallback val$callback;

            dji.sdk.flightcontroller.FlyZoneManager.14(CompletionCallback commonCallbacks$CompletionCallback0) {
                FlyZoneManager.this = flyZoneManager0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            public void onSuccess(CustomUnlockZone customUnlockZone0) {
                if(customUnlockZone0 != null) {
                    customUnlockZone0.setEnabled(false, this.val$callback);
                    return;
                }
                MissionAnalytics.Kkkkkkkkkkkkkkkkkkkkk("EnableCustomUnlockZoneFailed", "enableCustomUnlockZone", DJIFlySafeError.UNLOCKED_RECORD_NOT_FIND_ON_AIRCRAFT.toString());
                CallbackUtils.onResult(this.val$callback, DJIFlySafeError.UNLOCKED_RECORD_NOT_FIND_ON_AIRCRAFT);
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }
        }

    }

    public void getBasicDatabaseState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getBasicDatabaseVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        String s = JNIFSBasicDbUpgradeHelper.getInstance().getDbVersion();
        if("00.00.00.01".equals(s)) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_EXECUTION_FAILED);
            return;
        }
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, s);
    }

    public Callback getCountDownLandingModelCallback() {
    }

    public void getCustomUnlockZonesFromAircraft(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJIError dJIError0 = this.isCustomUnlockZoneFeatureAvailable();
        if(dJIError0 != null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, dJIError0);
            return;
        }
        if(SDKUtil.isNewProductCustomUnlockFeatureSupported()) {
            JNIFSUnlockManager.getInstance().queryFCLicensesJni(new JNIUnlockCommonCallbackWith(commonCallbacks$CompletionCallbackWith0) {
                final CompletionCallbackWith val$callback;

                @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
                public void onFailure(int v) {
                }

                @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
                public void onSuccess(Object object0) {
                    this.onSuccess(((List)object0));
                }

                public void onSuccess(List list0) {
                }
            });
            return;
        }
        if(SDKUtil.isOldProductCustomUnlockFeatureSupported()) {
            if(TextUtils.isEmpty(FirmwareVersionLoader.getInstance().cVc())) {
                CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, DJIFlySafeError.FLIGHT_CONTROLLER_SERIAL_NUMBER_IS_NOT_READY);
                return;
            }
            JNIFSUnlockManager.getInstance().fetchV1LicenseDataInfo(new JNIUnlockCommonCallbackWith(commonCallbacks$CompletionCallbackWith0) {
                final CompletionCallbackWith val$callback;

                @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
                public void onFailure(int v) {
                }

                @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
                public void onSuccess(Object object0) {
                }

                public void onSuccess(List list0) {
                }
            });
            return;
        }
        CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, DJIFlySafeError.COMMON_UNSUPPORTED);
    }

    public void getEnabledCustomUnlockZone(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJIError dJIError0 = this.isCustomUnlockZoneFeatureAvailable();
        if(dJIError0 != null) {
            CallbackUtils.onFailure(commonCallbacks$CompletionCallbackWith0, dJIError0);
            return;
        }
        this.getCustomUnlockZonesFromAircraft(new CompletionCallbackWith(commonCallbacks$CompletionCallbackWith0) {
            final CompletionCallbackWith val$callback;

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        });
    }

    public void getEnabledCustomUnlockZones(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.flightcontroller.FlyZoneManager.16 implements CompletionCallbackWith {
            final CompletionCallbackWith val$callback;

            dji.sdk.flightcontroller.FlyZoneManager.16(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                FlyZoneManager.this = flyZoneManager0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((List)object0));
            }

            public void onSuccess(List list0) {
            }
        }

    }

    private void getFlyZone(double f, double f1, double f2, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.flightcontroller.FlyZoneManager.3 implements JNICommonCallbackWith {
            final ArrayList val$array;
            final CompletionCallbackWith val$callback;

            dji.sdk.flightcontroller.FlyZoneManager.3(FlyZoneManager flyZoneManager0, ArrayList arrayList0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.fscore.jni.JNICommonCallbacks$JNICommonCallbackWith
            public void onResult(Object object0) {
            }

            public void onResult(List list0) {
            }
        }

    }

    public dji.internal.flyzone.FlyZoneTipsModel.Callback getFlyZoneTipsModelCallback() {
    }

    public dji.internal.flyzone.FlyZoneWarningModel.Callback getFlyZoneWarningModelCallback() {
    }

    public void getFlyZonesInSurroundingArea(double f, double f1, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getFlyZonesInSurroundingArea(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getLoadedUnlockedZoneGroups(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        JNIFSUnlockManager.getInstance().fetchCachedLicenseInfoJni(new JNIUnlockCommonCallbackWith(commonCallbacks$CompletionCallbackWith0) {
            final CompletionCallbackWith val$callback;

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((List)object0));
            }

            public void onSuccess(List list0) {
            }
        });
    }

    public void getPreciseDatabaseState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.flightcontroller.FlyZoneManager.8 implements Runnable {
            final CompletionCallbackWith val$callback;
            final String val$version;

            dji.sdk.flightcontroller.FlyZoneManager.8(FlyZoneManager flyZoneManager0, String s, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void getPreciseDatabaseVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getUnlockedFlyZonesForAircraft(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.flightcontroller.FlyZoneManager.4 implements JNIUnlockCommonCallbackWith {
            final CompletionCallbackWith val$callback;

            dji.sdk.flightcontroller.FlyZoneManager.4(FlyZoneManager flyZoneManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        }


        class dji.sdk.flightcontroller.FlyZoneManager.5 implements JNIUnlockCommonCallbackWith {
            final CompletionCallbackWith val$callback;

            dji.sdk.flightcontroller.FlyZoneManager.5(FlyZoneManager flyZoneManager0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        }

    }

    private void initCacheKeys() {
    }

    private boolean isAircraftCoordinateNotInValidZone() {
        double f = DataOsdGetPushCommon.getInstance().getLatitude();
        double f1 = DataOsdGetPushCommon.getInstance().getLongitude();
        return ((LocationUtils.getDistanceInMeterFromTwoGPSLocations(f, f1, 37.460484, -122.115312) > 50000.0)) && ((LocationUtils.getDistanceInMeterFromTwoGPSLocations(f, f1, 22.5726, 113.81245) > 50000.0));
    }

    private DJIError isCustomUnlockZoneFeatureAvailable() {
    }

    public boolean isCustomUnlockZoneSupported() {
        return (SDKUtil.isOldProductCustomUnlockFeatureSupported()) || (SDKUtil.isNewProductCustomUnlockFeatureSupported());
    }

    private void notifyFlySafeNotification(ShowTipsWrapper jNIWarnModelWrappers$ShowTipsWrapper0, ShowWarningWrapper jNIWarnModelWrappers$ShowWarningWrapper0, ShowCDLWarningWrapper jNIWarnModelWrappers$ShowCDLWarningWrapper0, RTHTipsEventType rTHTipsEventType0) {
    }

    public void onEvent3BackgroundThread(RTHTipsEventType rTHTipsEventType0) {
    }

    public void onEvent3BackgroundThread(ShowCDLWarningWrapper jNIWarnModelWrappers$ShowCDLWarningWrapper0) {

        class dji.sdk.flightcontroller.FlyZoneManager.24 implements Runnable {
            final CountDownLandingModel val$countDownLandingModel;

            dji.sdk.flightcontroller.FlyZoneManager.24(FlyZoneManager flyZoneManager0, CountDownLandingModel countDownLandingModel0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(ShowTipsWrapper jNIWarnModelWrappers$ShowTipsWrapper0) {
        CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneTipsModel(jNIWarnModelWrappers$ShowTipsWrapper0)) {
            final FlyZoneTipsModel val$flyZoneTipsModel;

            @Override
            public void run() {
            }
        });
        this.notifyFlySafeNotification(jNIWarnModelWrappers$ShowTipsWrapper0, null, null, null);
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(ShowWarningWrapper jNIWarnModelWrappers$ShowWarningWrapper0) {
        switch(dji.sdk.flightcontroller.FlyZoneManager.25.$SwitchMap$dji$pilot$flyforbid$FlyfrbTipEventManager$NewFlyFrbUIAction[jNIWarnModelWrappers$ShowWarningWrapper0.mWarnActionType.ordinal()]) {
            case 1: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.OUTSIDE_SPECIAL_UNLOCK_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 2: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.IN_RESTRICTED_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 3: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.SUSPECTED_IN_RESTRICTED_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 4: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.PHONE_IN_RESTRICTED_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 5: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.SUSPECTED_IN_AUTHORIZED_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 6: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.IN_AUTHORIZED_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 7: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.IN_AUTHORIZED_ZONE_WITH_LICENSE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 8: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.NEAR_RESTRICTED_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 9: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.NEAR_HEIGHT_LIMITED_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 10: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.NEAR_AUTHORIZED_ZONE_WITH_LICENSE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 11: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.NEAR_AUTHORIZED_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 12: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.NEAR_MULTIPLE_TYPE_FLY_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            case 13: {
                DJIEventBusUtil.getDefault().post(SDKFlyZoneWarningState.IN_ENHANCE_WARNING_ZONE);
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
            default: {
                CallbackThreadMgr.post(new Runnable(Utils.transformFlyZoneWarningModel(jNIWarnModelWrappers$ShowWarningWrapper0)) {
                    final FlyZoneWarningModel val$flyZoneWarningModel;

                    @Override
                    public void run() {
                    }
                });
                this.notifyFlySafeNotification(null, jNIWarnModelWrappers$ShowWarningWrapper0, null, null);
                return;
            }
        }
    }

    public void onEvent3BackgroundThread(AirportWarningAreaTakeoffState chinaAirportWarnManager$AirportWarningAreaTakeoffState0) {
    }

    public void onEvent3MainThread(DataFlycPushForbidDataInfos dataFlycPushForbidDataInfos0) {
    }

    public void onEvent3MainThread(SDKFlyZoneWarningState sDKFlyZoneWarningState0) {

        class dji.sdk.flightcontroller.FlyZoneManager.21 implements Runnable {
            final FlyZoneState val$currentState;

            dji.sdk.flightcontroller.FlyZoneManager.21(FlyZoneState flyZoneState0) {
                FlyZoneManager.this = flyZoneManager0;
                this.val$currentState = flyZoneState0;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void reloadUnlockedZoneGroupsFromServer(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.flightcontroller.FlyZoneManager.9 implements UnlockCommonCallbackWithInfo {
            final CompletionCallback val$callback;

            dji.sdk.flightcontroller.FlyZoneManager.9(FlyZoneManager flyZoneManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo
            public void onFailure(JNIUnlockError jNIUnlockCommonCallbacks$JNIUnlockError0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCommonCallbackWithInfo
            public void onSuccess(Object object0) {
            }

            public void onSuccess(List list0) {
            }
        }

    }

    public void setBasicDatabaseUpgradeProgressUpdatedCallback(BasicDatabaseUpgradeProgressUpdatedCallback flyZoneManager$BasicDatabaseUpgradeProgressUpdatedCallback0) {
    }

    public void setCountDownLandingModelCallback(Callback countDownLandingModel$Callback0) {
        this.countDownLandingModelCallback = countDownLandingModel$Callback0;
    }

    public void setFlySafeNotificationCallback(dji.common.flysafe.notification.FlySafeNotification.Callback flySafeNotification$Callback0) {
    }

    @Deprecated
    public void setFlyZoneStateCallback(dji.common.flightcontroller.flyzone.FlyZoneState.Callback flyZoneState$Callback0) {
        this.flyZoneStateCallback = flyZoneState$Callback0;
    }

    public void setFlyZoneTipsModelCallback(dji.internal.flyzone.FlyZoneTipsModel.Callback flyZoneTipsModel$Callback0) {
        this.flyZoneTipsModelCallback = flyZoneTipsModel$Callback0;
    }

    public void setFlyZoneWarningModelCallback(dji.internal.flyzone.FlyZoneWarningModel.Callback flyZoneWarningModel$Callback0) {
    }

    public void setPreciseRemoteDbVersionCallback(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void startBasicDatabaseUpgrade(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void stopBasicDatabaseUpgrade(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void syncUnlockedZoneGroupToAircraft(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.flightcontroller.FlyZoneManager.10 implements JNIUnlockCommonCallbackWith {
            final CompletionCallback val$callback;
            final String val$fcSn;

            dji.sdk.flightcontroller.FlyZoneManager.10(FlyZoneManager flyZoneManager0, String s, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onFailure(int v) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$JNIUnlockCommonCallbackWith
            public void onSuccess(Object object0) {
                this.onSuccess(((List)object0));
            }

            public void onSuccess(List list0) {

                class dji.sdk.flightcontroller.FlyZoneManager.10.1 implements UnlockCallbackWithErrorEnum {
                    dji.sdk.flightcontroller.FlyZoneManager.10.1(dji.sdk.flightcontroller.FlyZoneManager.10 flyZoneManager$100) {
                    }

                    @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum
                    public void onFailure(JNIUnlockError jNIUnlockCommonCallbacks$JNIUnlockError0) {
                    }

                    @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum
                    public void onSuccess() {
                    }
                }

            }
        }

    }

    private List translateIndividualUnlockingLicenses(List list0) {
    }

    public void unlockFlyZones(ArrayList arrayList0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(!Utils.isVerified()) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIFlySafeError.ACCOUNT_NOT_LOGGED_IN_OR_NOT_AUTHORIZED);
            MissionAnalytics.Kkkkkkkkkkkkkkkkkkkkk("FlyZoneUnlockFailed", "unlockFlyZones", DJIFlySafeError.ACCOUNT_NOT_LOGGED_IN_OR_NOT_AUTHORIZED.toString());
            return;
        }
        if(TextUtils.isEmpty(AccManager.dKo())) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIFlySafeError.FLIGHT_CONTROLLER_SERIAL_NUMBER_IS_NOT_READY);
            MissionAnalytics.Kkkkkkkkkkkkkkkkkkkkk("FlyZoneUnlockFailed", "unlockFlyZones", DJIFlySafeError.FLIGHT_CONTROLLER_SERIAL_NUMBER_IS_NOT_READY.toString());
            return;
        }
        JNIFSUnlockManager.getInstance().unlockAreasJni(arrayList0, new UnlockCallbackWithErrorEnum(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum
            public void onFailure(JNIUnlockError jNIUnlockCommonCallbacks$JNIUnlockError0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum
            public void onSuccess() {
            }
        });
    }

    public void unlockFlyZonesWithUAVLicense(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.flightcontroller.FlyZoneManager.7 implements UnlockCallbackWithErrorEnum {
            final CompletionCallback val$callback;

            dji.sdk.flightcontroller.FlyZoneManager.7(FlyZoneManager flyZoneManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum
            public void onFailure(JNIUnlockError jNIUnlockCommonCallbacks$JNIUnlockError0) {
            }

            @Override  // dji.fscore.jni.unlock.JNIUnlockCommonCallbacks$UnlockCallbackWithErrorEnum
            public void onSuccess() {
            }
        }

    }

    class dji.sdk.flightcontroller.FlyZoneManager.25 {
        static final int[] $SwitchMap$dji$pilot$flyforbid$FlyfrbTipEventManager$NewFlyFrbUIAction;

        static {
        }
    }

}

