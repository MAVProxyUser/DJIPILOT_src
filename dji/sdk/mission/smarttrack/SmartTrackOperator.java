package dji.sdk.mission.smarttrack;

import dji.common.airlink.PhysicalSource;
import dji.common.error.DJIError;
import dji.common.flightcontroller.flightassistant.NavigationMode;
import dji.common.flightcontroller.flightassistant.SmartTrackBoundInfo.Builder;
import dji.common.flightcontroller.flightassistant.SmartTrackBoundInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackCameraControl;
import dji.common.flightcontroller.flightassistant.SmartTrackInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackPositionInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackState;
import dji.common.flightcontroller.flightassistant.SmartTrackSubMode;
import dji.common.flightcontroller.flightassistant.SmartTrackTargetMode;
import dji.common.flightcontroller.flightassistant.SmartTrackTrackingObjType;
import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.midware.data.model.P3.DataEyeGetPushMultiTargetInfo.TargetInfo;
import dji.midware.data.model.P3.DataEyeGetPushMultiTargetInfo;
import dji.midware.data.model.P3.DataEyePushSmartTrackStatePush;
import dji.sdk.mission.error.SmartTrackError;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class SmartTrackOperator {
    private DJIParamAccessListener accessListener;
    private Builder boundInfoBuilder;
    private NavigationMode currentNavigationMode;
    private SmartTrackState currentState;
    private boolean isNavigationExecuting;
    private ArrayList listeners;
    private dji.common.flightcontroller.flightassistant.SmartTrackPositionInfo.Builder positionInfoBuilder;
    private dji.common.flightcontroller.flightassistant.SmartTrackInfo.Builder smartTrackInfoBuilder;
    private dji.common.flightcontroller.flightassistant.SmartTrackTrackInfo.Builder targetInfoBuilder;
    private dji.common.flightcontroller.flightassistant.SmartTrackVelocityInfo.Builder velocityInfoBuilder;

    static boolean access$002(SmartTrackOperator smartTrackOperator0, boolean z) {
    }

    static NavigationMode access$102(SmartTrackOperator smartTrackOperator0, NavigationMode navigationMode0) {
    }

    static void access$200(SmartTrackOperator smartTrackOperator0, DataEyePushSmartTrackStatePush dataEyePushSmartTrackStatePush0) {
    }

    public void addListener(SmartTrackOperatorListener smartTrackOperatorListener0) {
    }

    public void confirmTarget(SmartTrackSubMode smartTrackSubMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.smarttrack.SmartTrackOperator.5 implements DJIActionCallback {
            final CompletionCallback val$callback;

            dji.sdk.mission.smarttrack.SmartTrackOperator.5(SmartTrackOperator smartTrackOperator0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onResult(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void destroy() {
    }

    public void enterSmartTrack(CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.currentNavigationMode == NavigationMode.SMART_TRACK) {
            CallbackUtils.onResult(commonCallbacks$CompletionCallback0, null);
            return;
        }
        if(this.currentNavigationMode == NavigationMode.UNKNOWN) {
            CallbackUtils.onResult(commonCallbacks$CompletionCallback0, SmartTrackError.COMMON_UNSUPPORTED);
            return;
        }
        if(this.currentNavigationMode != NavigationMode.NONE) {
            CallbackUtils.onResult(commonCallbacks$CompletionCallback0, SmartTrackError.ALREADY_IN_OTHER_NAVIGATION_MODE);
            return;
        }
        CacheHelper.performAction(KeyHelper.getIntelligentFlightAssistantKey("EnterNavigationMode"), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onResult(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[]{NavigationMode.SMART_TRACK, null});
    }

    public void exitSmartTrack(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.smarttrack.SmartTrackOperator.3 implements DJIActionCallback {
            final CompletionCallback val$callback;

            dji.sdk.mission.smarttrack.SmartTrackOperator.3(CompletionCallback commonCallbacks$CompletionCallback0) {
                SmartTrackOperator.this = smartTrackOperator0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public NavigationMode getCurrentNavigationMode() {
    }

    public SmartTrackState getCurrentState() {
    }

    private void init() {

        class dji.sdk.mission.smarttrack.SmartTrackOperator.1 implements DJIParamAccessListener {
            dji.sdk.mission.smarttrack.SmartTrackOperator.1(SmartTrackOperator smartTrackOperator0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        }

    }

    private boolean isInSmartTrackNavigationMode() {
    }

    public void lookAt(SmartTrackPositionInfo smartTrackPositionInfo0, SmartTrackSubMode smartTrackSubMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.performAction(KeyHelper.getIntelligentFlightAssistantKey("NavigationLookAt"), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onResult(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                CallbackUtils.onResult(this.val$callback, null);
            }
        }, new Object[]{smartTrackSubMode0, smartTrackPositionInfo0});
    }

    private void notifyStateInfo(SmartTrackInfo smartTrackInfo0) {
    }

    private void notifyTargetInfo(List list0) {
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onEvent3BackgroundThread(DataEyeGetPushMultiTargetInfo dataEyeGetPushMultiTargetInfo0) {
        if(!dataEyeGetPushMultiTargetInfo0.isGetted()) {
            return;
        }
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: dataEyeGetPushMultiTargetInfo0.getTargetInfoList()) {
            TargetInfo dataEyeGetPushMultiTargetInfo$TargetInfo0 = (TargetInfo)object0;
            if(dataEyeGetPushMultiTargetInfo$TargetInfo0 == null) {
                continue;
            }
            this.targetInfoBuilder.clear();
            this.targetInfoBuilder.id(dataEyeGetPushMultiTargetInfo$TargetInfo0.id);
            this.targetInfoBuilder.mode(SmartTrackTargetMode.find(dataEyeGetPushMultiTargetInfo$TargetInfo0.state));
            this.targetInfoBuilder.type(SmartTrackTrackingObjType.find(dataEyeGetPushMultiTargetInfo$TargetInfo0.type));
            if(dataEyeGetPushMultiTargetInfo$TargetInfo0.boundInfo != null) {
                this.boundInfoBuilder.centerX(dataEyeGetPushMultiTargetInfo$TargetInfo0.boundInfo.centerX);
                this.boundInfoBuilder.centerY(dataEyeGetPushMultiTargetInfo$TargetInfo0.boundInfo.centerY);
                this.boundInfoBuilder.width(dataEyeGetPushMultiTargetInfo$TargetInfo0.boundInfo.width);
                this.boundInfoBuilder.height(dataEyeGetPushMultiTargetInfo$TargetInfo0.boundInfo.height);
                this.targetInfoBuilder.boundInfo(this.boundInfoBuilder.build());
            }
            if(dataEyeGetPushMultiTargetInfo$TargetInfo0.positionInfo != null) {
                this.positionInfoBuilder.alt(dataEyeGetPushMultiTargetInfo$TargetInfo0.positionInfo.alt);
                this.positionInfoBuilder.lat(dataEyeGetPushMultiTargetInfo$TargetInfo0.positionInfo.lat);
                this.positionInfoBuilder.lng(dataEyeGetPushMultiTargetInfo$TargetInfo0.positionInfo.lng);
                this.targetInfoBuilder.positionInfo(this.positionInfoBuilder.build());
            }
            if(dataEyeGetPushMultiTargetInfo$TargetInfo0.velocityInfo != null) {
                this.velocityInfoBuilder.east(dataEyeGetPushMultiTargetInfo$TargetInfo0.velocityInfo.east);
                this.velocityInfoBuilder.north(dataEyeGetPushMultiTargetInfo$TargetInfo0.velocityInfo.north);
                this.velocityInfoBuilder.up(dataEyeGetPushMultiTargetInfo$TargetInfo0.velocityInfo.up);
                this.targetInfoBuilder.velocityInfo(this.velocityInfoBuilder.build());
            }
            arrayList0.add(this.targetInfoBuilder.build());
        }
        this.notifyTargetInfo(arrayList0);
    }

    public void onEvent3BackgroundThread(DataEyePushSmartTrackStatePush dataEyePushSmartTrackStatePush0) {
    }

    private void refreshSmartTrackState(DataEyePushSmartTrackStatePush dataEyePushSmartTrackStatePush0) {
        synchronized(this) {
            if(!this.isInSmartTrackNavigationMode()) {
                this.smartTrackInfoBuilder = dji.common.flightcontroller.flightassistant.SmartTrackInfo.Builder.aSmartTrackInfo();
                this.currentState = SmartTrackState.UNKNOWN;
                this.smartTrackInfoBuilder.state(this.currentState);
                this.notifyStateInfo(this.smartTrackInfoBuilder.build());
                return;
            }
            goto label_8;
        }
        return;
        try {
        label_8:
            if(dataEyePushSmartTrackStatePush0.isGetted()) {
                this.currentState = SmartTrackState.find(dataEyePushSmartTrackStatePush0.dtm());
                this.smartTrackInfoBuilder.state(this.currentState);
                this.smartTrackInfoBuilder.mode(SmartTrackSubMode.find(dataEyePushSmartTrackStatePush0.getSubMode()));
                this.smartTrackInfoBuilder.isHandlingCommand(dataEyePushSmartTrackStatePush0.isHandlingCommand());
                this.smartTrackInfoBuilder.isControllingDrone(dataEyePushSmartTrackStatePush0.isControllingDrone());
                this.smartTrackInfoBuilder.isControllingPayload0(dataEyePushSmartTrackStatePush0.isControllingPayload0());
                this.smartTrackInfoBuilder.isControllingPayload1(dataEyePushSmartTrackStatePush0.isControllingPayload1());
                this.smartTrackInfoBuilder.isControllingPayload2(dataEyePushSmartTrackStatePush0.isControllingPayload2());
                this.smartTrackInfoBuilder.maxEquivalentFocalLength(dataEyePushSmartTrackStatePush0.getMaxEquivalentFocalLength());
                this.smartTrackInfoBuilder.minEquivalentFocalLength(dataEyePushSmartTrackStatePush0.getMinEquivalentFocalLength());
                this.smartTrackInfoBuilder.desiredCircleRadius(dataEyePushSmartTrackStatePush0.getDesiredCircleRadius());
                this.smartTrackInfoBuilder.maxCircleRadius(dataEyePushSmartTrackStatePush0.getMaxCircleRadius());
                this.smartTrackInfoBuilder.minCircleRadius(dataEyePushSmartTrackStatePush0.getMinCircleRadius());
                this.smartTrackInfoBuilder.desiredCircleVelocity(dataEyePushSmartTrackStatePush0.getDesiredCircleVelocity());
                this.smartTrackInfoBuilder.maxCircleVelocity(dataEyePushSmartTrackStatePush0.getMaxCircleVelocity());
                this.notifyStateInfo(this.smartTrackInfoBuilder.build());
            }
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    public void removeListener(SmartTrackOperatorListener smartTrackOperatorListener0) {
    }

    public void selectAutoTarget(int v, SmartTrackSubMode smartTrackSubMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.currentState != SmartTrackState.WAIT_TO_SELECT) {
            CallbackUtils.onResult(commonCallbacks$CompletionCallback0, SmartTrackError.CAN_NOT_EXECUTE_IN_CURRENT_MODE);
            return;
        }
        CacheHelper.performAction(KeyHelper.getIntelligentFlightAssistantKey("SmartTrackSelectAutoTarget"), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[]{smartTrackSubMode0, v});
    }

    public void selectGPSTarget(SmartTrackPositionInfo smartTrackPositionInfo0, SmartTrackSubMode smartTrackSubMode0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.smarttrack.SmartTrackOperator.8 implements DJIActionCallback {
            final CompletionCallback val$callback;

            dji.sdk.mission.smarttrack.SmartTrackOperator.8(SmartTrackOperator smartTrackOperator0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void selectManualTarget(SmartTrackBoundInfo smartTrackBoundInfo0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.smarttrack.SmartTrackOperator.4 implements DJIActionCallback {
            final CompletionCallback val$callback;

            dji.sdk.mission.smarttrack.SmartTrackOperator.4(CompletionCallback commonCallbacks$CompletionCallback0) {
                SmartTrackOperator.this = smartTrackOperator0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void setCameraControl(SmartTrackCameraControl smartTrackCameraControl0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.smarttrack.SmartTrackOperator.12 implements DJIActionCallback {
            final CompletionCallback val$callback;

            dji.sdk.mission.smarttrack.SmartTrackOperator.12(SmartTrackOperator smartTrackOperator0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void setCameraFocalLength(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.currentState == SmartTrackState.UNKNOWN) {
            CallbackUtils.onResult(commonCallbacks$CompletionCallback0, SmartTrackError.CAN_NOT_EXECUTE_IN_CURRENT_MODE);
            return;
        }
        CacheHelper.performAction(KeyHelper.getIntelligentFlightAssistantKey("SmartTrackCameraFocalLength"), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[]{v});
    }

    public void setCircularRadius(Float float0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.smarttrack.SmartTrackOperator.14 implements DJIActionCallback {
            final CompletionCallback val$callback;

            dji.sdk.mission.smarttrack.SmartTrackOperator.14(SmartTrackOperator smartTrackOperator0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void setCircularVelocity(Float float0, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.smarttrack.SmartTrackOperator.13 implements DJIActionCallback {
            final CompletionCallback val$callback;

            dji.sdk.mission.smarttrack.SmartTrackOperator.13(CompletionCallback commonCallbacks$CompletionCallback0) {
                SmartTrackOperator.this = smartTrackOperator0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onResult(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void setTrackPhysicalSource(PhysicalSource physicalSource0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void setTrackingVideoStreamId(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.currentState == SmartTrackState.UNKNOWN) {
            CallbackUtils.onResult(commonCallbacks$CompletionCallback0, SmartTrackError.CAN_NOT_EXECUTE_IN_CURRENT_MODE);
            return;
        }
        CacheHelper.performAction(KeyHelper.getIntelligentFlightAssistantKey("SmartTrackTrackingVideoStreamId"), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            {
                SmartTrackOperator.this = smartTrackOperator0;
                this.val$callback = commonCallbacks$CompletionCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[]{v});
    }

    public void stopSpotlight(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.mission.smarttrack.SmartTrackOperator.6 implements DJIActionCallback {
            final CompletionCallback val$callback;

            dji.sdk.mission.smarttrack.SmartTrackOperator.6(SmartTrackOperator smartTrackOperator0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void switchTrackMode(SmartTrackSubMode smartTrackSubMode0, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(this.currentState == SmartTrackState.UNKNOWN) {
            CallbackUtils.onResult(commonCallbacks$CompletionCallback0, SmartTrackError.CAN_NOT_EXECUTE_IN_CURRENT_MODE);
            return;
        }
        CacheHelper.performAction(KeyHelper.getIntelligentFlightAssistantKey("SmartTrackSubMode"), new DJIActionCallback(commonCallbacks$CompletionCallback0) {
            final CompletionCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }, new Object[]{smartTrackSubMode0});
    }
}

