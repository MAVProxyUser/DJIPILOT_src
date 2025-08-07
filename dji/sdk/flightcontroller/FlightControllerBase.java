package dji.sdk.flightcontroller;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import dji.common.error.DJIError;
import dji.common.flightcontroller.CompassCalibrationState;
import dji.common.flightcontroller.ConnectionFailSafeBehavior;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.flightcontroller.ControlMode;
import dji.common.flightcontroller.FlightOrientationMode;
import dji.common.flightcontroller.GoHomeExecutionState;
import dji.common.flightcontroller.IOStateOnBoard;
import dji.common.flightcontroller.LEDsSettings;
import dji.common.flightcontroller.NavigationSystemError.Callback;
import dji.common.flightcontroller.NavigationSystemError;
import dji.common.flightcontroller.OSDKEnabledState;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import dji.common.flightcontroller.adsb.AirSenseAvoidanceAction;
import dji.common.flightcontroller.adsb.AirSenseDirection;
import dji.common.flightcontroller.adsb.AirSenseWarningLevel;
import dji.common.flightcontroller.imu.IMUState;
import dji.common.flightcontroller.virtualstick.FlightControlData;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.common.util.LocationUtils;
import dji.internal.util.CompletionTester.KeyHolder;
import dji.internal.util.CompletionTester;
import dji.internal.util.Util;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.model.P3.DataADSBGetPushWarning;
import dji.midware.data.model.P3.DataFlycGetPushAvoidParam;
import dji.midware.data.model.P3.DataFlycGetPushBoardRecv;
import dji.midware.data.model.P3.DataFlycGetPushDeformStatus;
import dji.midware.data.model.P3.DataFlycGetPushParamsByHash;
import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;
import dji.midware.data.model.P3.DataOnboardGetPushDualGimbals;
import dji.midware.data.model.P3.DataOnboardGetPushMixInfo;
import dji.midware.data.model.P3.DataOsdGetPushCommon.FLYC_STATE;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.data.model.P3.DataUpgradeSelfRequest;
import dji.midware.data.params.P3.ParamInfo;
import dji.sdk.battery.BatteryCheckHelper.BanSN;
import dji.sdk.battery.BatteryCheckHelper.DJIBatteryCheckListener;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey.Builder;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlightControllerBase extends FlightController implements DJIBatteryCheckListener, DJIParamAccessListener {
    public static String TAG;
    private DJIParamAccessListener djiParamAccessListener;
    private static final int ifY;
    private static final int lEA;
    private static final int lEB;
    private static final int lEC;
    private static final int lED;
    private static final int lEE;
    private static final int lEF;
    private static final int lEG;
    private static final int lEH;
    private static final int lEI;
    private static final int lEJ;
    private static final int lEK;
    private static final int lEL;
    private static final int lEM;
    private static final int lEN;
    private static final int lEO;
    private static final int lEP;
    private static final int lEQ;
    private boolean lER;
    private GoHomeExecutionState lES;
    private CompassCalibrationState lET;
    protected String[] lEU;
    protected ParamInfo lEV;
    protected ParamInfo lEW;
    private KeyHolder lEX;
    private KeyHolder lEY;
    protected IMUState lEZ;
    private final KeyHolder lEo;
    private ControlGimbalBehavior lEp;
    private CompletionTester lEq;
    private static final int lEr;
    private static final int lEs;
    private static final int lEt;
    private static final int lEu;
    private static final int lEv;
    private static final int lEw;
    private static final int lEx;
    private static final int lEy;
    private static final int lEz;
    private ParamInfo lFa;
    private boolean lFb;
    private static double lFc;
    private DJISDKCacheKey lFd;
    private DJISDKCacheKey lFe;
    private DJISDKCacheKey lFf;
    private long lFg;
    private static final int lFh;
    private static final int lFi;
    private Handler lFj;
    private Handler.Callback lFk;
    private long lastUpdateTime;

    static {
    }

    static DJISDKCacheKey Al(String s) {
        return new Builder().Bt("FlightController").TQ(0).Bv(s).dXB();
    }

    private AirSenseDirection IIl(double f, double f1) {
    }

    private boolean O0000000000(double f, double f1) {
        return (LocationUtils.checkValidGPSCoordinate(f, f1)) && f1 != 0.0 && f != 0.0;
    }

    private void Vb() {
    }

    private void Wwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Message message0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IMUState iMUState0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerBase flightControllerBase0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerBase flightControllerBase0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerBase flightControllerBase0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataBase dataBase0) {
    }

    static ControlGimbalBehavior Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerBase flightControllerBase0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerBase flightControllerBase0, IMUState iMUState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerBase flightControllerBase0, CompletionCallback commonCallbacks$CompletionCallback0) {
        flightControllerBase0.Wwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
    }

    private int[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FLYC_STATE dataOsdGetPushCommon$FLYC_STATE0, boolean z) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushParamsByHash dataFlycGetPushParamsByHash0) {
    }

    @Override  // dji.sdk.battery.BatteryCheckHelper$DJIBatteryCheckListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BanSN batteryCheckHelper$BanSN0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void addNavigationSystemErrorCallback(Callback navigationSystemError$Callback0) {
    }

    @Override  // dji.sdk.battery.BatteryCheckHelper$DJIBatteryCheckListener
    public void cZl() {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void cancelGoHome(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void cancelLanding(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(FlightControllerBase.Al("CancelAutoLanding"), Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void cancelTakeoff(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void confirmLanding(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(FlightControllerBase.Al("confirmLanding"), Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void confirmSmartReturnToHomeRequest(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(FlightControllerBase.Al("ConfirmSmartReturnToHomeRequest"), Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), new Object[]{Boolean.valueOf(z)});
    }

    private void dND() {
    }

    protected void dNE() {
    }

    private void dNF() {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void destroy() {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getCinematicBrakeSensitivity(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("CinematicBrakeSensitivity", Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getCinematicModeEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getCinematicYawSpeed(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public int getCompassCount() {
        return CacheHelper.toInt(CacheHelper.AG("CompassCount"));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getConnectionFailSafeBehavior(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getControlGimbalBehavior(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getControlMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getESCBeepEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getGoHomeHeightInMeters(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getHomeLocation(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public int getIMUCount() {
        return CacheHelper.toInt(CacheHelper.AG("ImuCount"));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getLEDsEnabledSettings(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getLowBatteryWarningThreshold(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getMultipleFlightModeEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getNoviceModeEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getOnBoardIO(Integer integer0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getOsdkEnabledState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getPPSEnabledState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getPowerSupplyPortEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(FlightControllerBase.Al("PowerSupplyPortEnabled"), Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getQuickSpinEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getRCSwitchFlightModeMapping(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.flightcontroller.FlightControllerBase.4 implements DJIGetCallback {
            final FlightControllerBase lFl;
            final CompletionCallbackWith val$callback;

            dji.sdk.flightcontroller.FlightControllerBase.4(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                FlightControllerBase.this = flightControllerBase0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(FlightControllerBase.Al("SerialNumber"), Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getSeriousLowBatteryWarningThreshold(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getSmartReturnToHomeEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getTerrainFollowModeEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getTripodModeEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getUrgentStopModeEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getVirtualStickModeEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(FlightControllerBase.Al("VirtualStickControlModeEnabled"), Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void getVisionEnabledState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void initOnBoardIO(Integer integer0, IOStateOnBoard iOStateOnBoard0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public boolean isAccessLockerSupported() {
    }

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public boolean isFlightAssistantSupported() {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public boolean isLandingGearMovable() {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public boolean isOnboardFChannelAvailable() {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public boolean isOnboardSDKDeviceAvailable() {
        return DJISDKCache.getInstance().getAvailableValue(FlightControllerBase.Al("IsOnBoardSDKAvailable")) == null || DJISDKCache.getInstance().getAvailableValue(FlightControllerBase.Al("IsOnBoardSDKAvailable")).getData() == null ? false : ((Boolean)DJISDKCache.getInstance().getAvailableValue(FlightControllerBase.Al("IsOnBoardSDKAvailable")).getData()).booleanValue();
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public boolean isPropellerCalibrationSupported() {
        return CacheHelper.toBool(CacheHelper.AG("IsPropellerCalibrationSupported"));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public boolean isRTKSupported() {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public boolean isVirtualFenceSupported() {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public boolean isVirtualStickControlModeAvailable() {
    }

    public static void lambda$9BJw4baCSCjGevC3SbysOPJ5mzg(FlightControllerBase flightControllerBase0) {
        flightControllerBase0.Vb();
    }

    public static void lambda$SOM2AsVeZWK1bLCBjKjmS4rWkz0(FlightControllerBase flightControllerBase0, IMUState iMUState0) {
    }

    public static boolean lambda$hOZ2JlQoNmY8XJKqH7yCxvOxqog(FlightControllerBase flightControllerBase0, Message message0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void lockCourseUsingCurrentHeading(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(FlightControllerBase.Al("LockCourseUsingCurrentDirection"), Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }

    public void onEvent3BackgroundThread(DataADSBGetPushWarning dataADSBGetPushWarning0) {

        class dji.sdk.flightcontroller.FlightControllerBase.3 implements Runnable {
            final FlightControllerBase lFl;
            final AirSenseWarningLevel lFm;
            final AirSenseAirplaneState[] lFn;

            dji.sdk.flightcontroller.FlightControllerBase.3(FlightControllerBase flightControllerBase0, AirSenseWarningLevel airSenseWarningLevel0, AirSenseAirplaneState[] arr_airSenseAirplaneState) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void onEvent3BackgroundThread(DataFlycGetPushAvoidParam dataFlycGetPushAvoidParam0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushBoardRecv dataFlycGetPushBoardRecv0) {
        if(dataFlycGetPushBoardRecv0.getRecvData().length != 0 && this.onboardSDKDeviceDataCallback != null) {
            this.onboardSDKDeviceDataCallback.onReceive(dataFlycGetPushBoardRecv0.getRecvData());
        }
    }

    public void onEvent3BackgroundThread(DataFlycGetPushDeformStatus dataFlycGetPushDeformStatus0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushParamsByHash dataFlycGetPushParamsByHash0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
    }

    public void onEvent3BackgroundThread(DataOnboardGetPushDualGimbals dataOnboardGetPushDualGimbals0) {
    }

    public void onEvent3BackgroundThread(DataOnboardGetPushMixInfo dataOnboardGetPushMixInfo0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataUpgradeSelfRequest dataUpgradeSelfRequest0) {
        if(dataUpgradeSelfRequest0 == null) {
            return;
        }
        if(this.upgradeSelfCallback != null) {
            Boolean boolean0 = Boolean.valueOf(dataUpgradeSelfRequest0.anL());
            this.upgradeSelfCallback.onSuccess(boolean0);
        }
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void reboot(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void removeNavigationSystemErrorCallback(Callback navigationSystemError$Callback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void sendDataToOnboardSDKDevice(byte[] arr_b, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(FlightControllerBase.Al("SendDataToOnboardSDKDevice"), Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), new Object[]{arr_b});
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void sendVirtualStickFlightControlData(FlightControlData flightControlData0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setASBInformationCallback(dji.common.flightcontroller.adsb.AirSenseSystemInformation.Callback airSenseSystemInformation$Callback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setAutoQuickSpinEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setCinematicBrakeSensitivity(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("CinematicBrakeSensitivity", Integer.valueOf(v), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setCinematicModeEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setCinematicYawSpeed(float f, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setConnectionFailSafeBehavior(ConnectionFailSafeBehavior connectionFailSafeBehavior0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setControlGimbalBehavior(ControlGimbalBehavior controlGimbalBehavior0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.flightcontroller.FlightControllerBase.5 implements DJISetCallback {
            final FlightControllerBase lFl;
            final CompletionCallback val$callback;

            dji.sdk.flightcontroller.FlightControllerBase.5(FlightControllerBase flightControllerBase0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setControlMode(ControlMode controlMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setESCBeepEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setFlightOrientationMode(FlightOrientationMode flightOrientationMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(FlightControllerBase.Al("IocMode"), flightOrientationMode0, Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setGoHomeHeightInMeters(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(FlightControllerBase.Al("GoHomeAltitude"), Integer.valueOf(v), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setHomeLocation(LocationCoordinate2D locationCoordinate2D0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setHomeLocationUsingAircraftCurrentLocation(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setIMUStateCallback(dji.common.flightcontroller.imu.IMUState.Callback iMUState$Callback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setLEDsEnabledSettings(LEDsSettings lEDsSettings0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setLowBatteryWarningThreshold(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setMultipleFlightModeEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setNoviceModeEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setOnBoardIO(Integer integer0, IOStateOnBoard iOStateOnBoard0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setOsdkEnabledState(OSDKEnabledState oSDKEnabledState0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setPPSEnabledState(OSDKEnabledState oSDKEnabledState0, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(FlightControllerBase.Al("EnablePPS"), oSDKEnabledState0, Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setPowerSupplyPortEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setSeriousLowBatteryWarningThreshold(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setSmartReturnToHomeEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(FlightControllerBase.Al("SmartReturnToHomeEnabled"), Boolean.valueOf(z), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setStateCallback(dji.common.flightcontroller.FlightControllerState.Callback flightControllerState$Callback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setTerrainFollowModeEnabled(Boolean boolean0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setTripodModeEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setUpgradeSelfCallback(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setUrgentStopModeEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setVirtualStickModeEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void setVisionEnabledState(OSDKEnabledState oSDKEnabledState0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void startGoHome(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void startGravityCenterCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void startIMUCalibration(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void startIMUCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void startLanding(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void startPrecisionTakeoff(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void startPropellerCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void startTakeoff(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void stopGravityCenterCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void stopPropellerCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void turnOffMotors(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.flightcontroller.FlightController
    public void turnOnMotors(CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().performAction(FlightControllerBase.Al("TurnOnMotors"), Util.getDefaultActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }

    class dji.sdk.flightcontroller.FlightControllerBase.2 implements DJIParamAccessListener {
        final FlightControllerBase lFl;

        dji.sdk.flightcontroller.FlightControllerBase.2(FlightControllerBase flightControllerBase0) {
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            for(Object object0: this.lFl.navigationSystemErrorCallbacks) {
                Callback navigationSystemError$Callback0 = (Callback)object0;
                if(this.lFl.navigationSystemErrorCallbacks == null) {
                    continue;
                }
                navigationSystemError$Callback0.onNavigationSystemErrorUpdate(((NavigationSystemError)dJISDKCacheParamValue0.getData()));
            }
        }

        private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseAvoidanceAction airSenseAvoidanceAction0) {
        }

        public static void lambda$NsTLOSDyEGd_8H5Vz0k910t8pcI(dji.sdk.flightcontroller.FlightControllerBase.2 flightControllerBase$20, AirSenseAvoidanceAction airSenseAvoidanceAction0) {
            flightControllerBase$20.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(airSenseAvoidanceAction0);
        }

        public static void lambda$tK7jAv6SsUenMvlnEtcXcOUyYp0(dji.sdk.flightcontroller.FlightControllerBase.2 flightControllerBase$20, DJISDKCacheParamValue dJISDKCacheParamValue0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }


    class dji.sdk.flightcontroller.FlightControllerBase.1 extends CompletionTester {
        final FlightControllerBase lFl;

        dji.sdk.flightcontroller.FlightControllerBase.1(FlightControllerBase flightControllerBase0, CompletionCallback commonCallbacks$CompletionCallback0, int v, KeyHolder completionTester$KeyHolder0) {
        }

        @Override  // dji.internal.util.CompletionTester
        public boolean Verify() {
        }

        private boolean dNG() {
        }

        private boolean dNH() {
        }
    }

}

