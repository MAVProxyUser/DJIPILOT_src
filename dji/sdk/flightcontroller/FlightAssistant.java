package dji.sdk.flightcontroller;

import dji.common.flightcontroller.VisionControlState;
import dji.common.flightcontroller.flightassistant.FaceAwareState.Callback;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.common.flightcontroller.flightassistant.PerceptionInformation.DJIFlightAssistantObstacleSensingDirection;
import dji.common.flightcontroller.flightassistant.SmartCaptureFollowingMode;
import dji.common.flightcontroller.flightassistant.SmartCaptureState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.util.Util;
import dji.internal.util.VisionDetectionStateHelper;
import dji.midware.data.model.P3.DataEyeGetPushAdvancedPilotAssistantSystemState;
import dji.midware.data.model.P3.DataEyeGetPushAvoidanceParam;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.midware.data.model.P3.DataEyeGetPushFaceDetectionTakeOffState;
import dji.midware.data.model.P3.DataEyeGetPushFlatCheck;
import dji.midware.data.model.P3.DataEyeGetPushFrontAvoidance;
import dji.midware.data.model.P3.DataEyeGetPushPalmControlNotification;
import dji.midware.data.model.P3.DataEyeGetPushPalmControlState;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus;
import dji.midware.data.model.P3.DataFlycGetPushAvoidParam;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlightAssistant {
    private AtomicBoolean avoidanceDistanceListenerInit;
    private DJIParamAccessListener avoidanceInfoAccessListener;
    private CompletionCallbackWith avoidanceRadarInfoCallback;
    private CompletionCallbackWith avoidanceStateCallback;
    private AtomicBoolean avoidanceStateListenerInit;
    private SmartCaptureState curSmartCaptureState;
    private VisionControlState curVisionControlState;
    private Callback faceDetectionCallback;
    private DJIParamAccessListener flightAssistantListener;
    private boolean hasListenerStarted;
    private boolean isAvoidanceParamInitialized;
    private boolean isFrontAvoidanceInitialized;
    private dji.common.flightcontroller.flightassistant.PalmControlState.Callback palmControlStateCallback;
    private CompletionCallbackWith radarAvoidanceRadarInfoCallback;
    private AtomicBoolean radarStateListenerInit;
    private DJISDKCacheKey smartCaptureFollowModeKey;
    private dji.common.flightcontroller.flightassistant.SmartCaptureState.Callback smartCaptureStateCallback;
    private CompletionCallbackWith tofAvoidanceRadarInfoCallback;
    private AtomicBoolean tofStateListenerInit;
    private dji.common.flightcontroller.VisionControlState.Callback visionControlStateCallback;
    private dji.common.flightcontroller.VisionDetectionState.Callback visionDetectionCallback;

    private void addListener() {
        synchronized(this) {
            if(!this.hasListenerStarted) {
                CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.flightAssistantListener, false, new DJISDKCacheKey[]{this.smartCaptureFollowModeKey});
                this.hasListenerStarted = true;
            }
        }
    }

    public void destroy() {
    }

    public void getActiveObstacleAvoidanceEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getAdvancedGestureControlEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getAdvancedPilotAssistanceSystemEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    private String getAvoidanceDistanceKey(DJIFlightAssistantObstacleSensingDirection perceptionInformation$DJIFlightAssistantObstacleSensingDirection0) {
    }

    public void getCollisionAvoidanceEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getDownwardFillLightMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getDownwardVisualObstacleAvoidanceEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getHorizontalRadarObstacleAvoidanceEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getRadarKey("RadarHorizontalObstacleAvoidanceEnabled"), Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    public void getHorizontalVisionObstacleAvoidanceEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getLandingProtectionEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getIntelligentFlightAssistantKey("LandingProtectionEnabled"), Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    public void getMaxPerceptionDistance(DJIFlightAssistantObstacleSensingDirection perceptionInformation$DJIFlightAssistantObstacleSensingDirection0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getPrecisionLandingEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getRTHObstacleAvoidanceEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getRTHRemoteObstacleAvoidanceEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    private String getRadarDistanceKey(DJIFlightAssistantObstacleSensingDirection perceptionInformation$DJIFlightAssistantObstacleSensingDirection0) {
    }

    public void getSideObstacleAvoidanceEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getSmartCaptureEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("SMART_CAPTURE_ENABLED", Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    public void getSmartCaptureFollowingMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getUpwardFillLightMode(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getUpwardRadarObstacleAvoidanceEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getUpwardVisionObstacleAvoidanceEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void getVisionAssistedPositioningEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getIntelligentFlightAssistantKey("VisionPositioningEnabled"), Util.getDefaultGetCallback(commonCallbacks$CompletionCallbackWith0));
    }

    public void getVisualObstaclesAvoidanceDistance(DJIFlightAssistantObstacleSensingDirection perceptionInformation$DJIFlightAssistantObstacleSensingDirection0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    private void initAvoidanceDistanceListener() {
    }

    private void initAvoidanceStateListener() {
    }

    private void initRadarPerceptionInformationListener() {
    }

    private void initTofPerceptionInformationListener() {
    }

    public boolean isSmartCaptureSupported() {
    }

    public void lambda$new$0$FlightAssistant(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void lambda$new$3$FlightAssistant(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void lambda$onEvent3BackgroundThread$1$FlightAssistant(DataEyeGetPushFaceDetectionTakeOffState dataEyeGetPushFaceDetectionTakeOffState0) {
    }

    public void lambda$onEvent3BackgroundThread$2$FlightAssistant(int v) {
    }

    public void lambda$updateSmartCaptureState$5$FlightAssistant() {
    }

    public void lambda$updateVisionControlState$4$FlightAssistant() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushAdvancedPilotAssistantSystemState dataEyeGetPushAdvancedPilotAssistantSystemState0) {
        if(dataEyeGetPushAdvancedPilotAssistantSystemState0.getRecDataLen() != 0) {
            this.updateVisionControlState();
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushAvoidanceParam dataEyeGetPushAvoidanceParam0) {
        this.isAvoidanceParamInitialized = true;
        if(this.visionDetectionCallback != null) {
            VisionDetectionStateHelper.parseInformationFromDetectionPushedData(DataEyeGetPushAvoidanceParam.getInstance(), DataEyeGetPushFrontAvoidance.getInstance(), this.visionDetectionCallback);
        }
        if(dataEyeGetPushAvoidanceParam0.getRecDataLen() != 0) {
            this.updateVisionControlState();
        }
    }

    public void onEvent3BackgroundThread(DataEyeGetPushException dataEyeGetPushException0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushFaceDetectionTakeOffState dataEyeGetPushFaceDetectionTakeOffState0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushFlatCheck dataEyeGetPushFlatCheck0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushFrontAvoidance dataEyeGetPushFrontAvoidance0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushPalmControlNotification dataEyeGetPushPalmControlNotification0) {
        this.updateSmartCaptureState();
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushPalmControlState dataEyeGetPushPalmControlState0) {
        int v = dataEyeGetPushPalmControlState0.getPalmControllingState();
        if(dataEyeGetPushPalmControlState0.getPalmDetectionState() == 0) {
            v = 5;
        }
        if(dataEyeGetPushPalmControlState0.getPalmDetectionState() == 1) {
            v = 6;
        }
        if(this.palmControlStateCallback != null) {
            CallbackThreadMgr.post(new -..Lambda.FlightAssistant.KDpmXQKCwDM0gWpR2dSFiXG4jjc(this, v));
        }
    }

    public void onEvent3BackgroundThread(DataEyeGetPushTrackStatus dataEyeGetPushTrackStatus0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushAvoidParam dataFlycGetPushAvoidParam0) {
    }

    private void removeListener() {
    }

    public void setActiveObstacleAvoidanceEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        DJISDKCache.getInstance().setValue(KeyHelper.getIntelligentFlightAssistantKey("ActiveAvoidanceEnabled"), Boolean.valueOf(z), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    public void setAdvancedGestureControlEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setAdvancedPilotAssistanceSystemEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setCollisionAvoidanceEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDownwardFillLightMode(FillLightMode fillLightMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setDownwardVisualObstacleAvoidanceEnabled(Boolean boolean0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setFaceAwareStateCallback(Callback faceAwareState$Callback0) {
    }

    public void setHorizontalRadarObstacleAvoidanceEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setHorizontalVisionObstacleAvoidanceEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setLandingProtectionEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setMaxPerceptionDistance(float f, DJIFlightAssistantObstacleSensingDirection perceptionInformation$DJIFlightAssistantObstacleSensingDirection0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setObstacleAvoidanceSensorStateListener(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.initAvoidanceStateListener();
        this.avoidanceStateCallback = commonCallbacks$CompletionCallbackWith0;
    }

    public void setPalmControlStateCallback(dji.common.flightcontroller.flightassistant.PalmControlState.Callback palmControlState$Callback0) {
    }

    public void setPrecisionLandingEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setRTHObstacleAvoidanceEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setRTHRemoteObstacleAvoidanceEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setRadarPerceptionInformationCallback(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.initRadarPerceptionInformationListener();
        this.radarAvoidanceRadarInfoCallback = commonCallbacks$CompletionCallbackWith0;
    }

    public void setSideObstacleAvoidanceEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww("SingleVisionSensorEnabled", Boolean.valueOf(z), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    public void setSmartCaptureEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSmartCaptureFollowingMode(SmartCaptureFollowingMode smartCaptureFollowingMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setSmartCaptureStateCallback(dji.common.flightcontroller.flightassistant.SmartCaptureState.Callback smartCaptureState$Callback0) {
        this.smartCaptureStateCallback = smartCaptureState$Callback0;
        if(this.smartCaptureStateCallback != null) {
            this.addListener();
            this.onEvent3BackgroundThread(DataEyeGetPushPalmControlNotification.getInstance());
            return;
        }
        this.removeListener();
    }

    public void setToFPerceptionInformationCallback(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void setUpwardFillLightMode(FillLightMode fillLightMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setUpwardRadarObstacleAvoidanceEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setUpwardVisionObstacleAvoidanceEnabled(Boolean boolean0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVisionAssistedPositioningEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVisionControlStateUpdatedcallback(dji.common.flightcontroller.VisionControlState.Callback visionControlState$Callback0) {
    }

    public void setVisionDetectionStateUpdatedCallback(dji.common.flightcontroller.VisionDetectionState.Callback visionDetectionState$Callback0) {
    }

    public void setVisualObstaclesAvoidanceDistance(float f, DJIFlightAssistantObstacleSensingDirection perceptionInformation$DJIFlightAssistantObstacleSensingDirection0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setVisualPerceptionInformationCallback(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        this.initAvoidanceDistanceListener();
        this.avoidanceRadarInfoCallback = commonCallbacks$CompletionCallbackWith0;
    }

    private void updateSmartCaptureState() {
    }

    private void updateVisionControlState() {
    }

    class dji.sdk.flightcontroller.FlightAssistant.1 {
        static final int[] $SwitchMap$dji$common$flightcontroller$flightassistant$PerceptionInformation$DJIFlightAssistantObstacleSensingDirection;

        static {
        }
    }

}

