package dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant;

import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.StabilizationState;
import dji.common.error.DJIError;
import dji.common.flightcontroller.AdvancedGoHomeState;
import dji.common.flightcontroller.DJIVisionTrackHeadingMode;
import dji.common.flightcontroller.DJIVisionTrackMode;
import dji.common.flightcontroller.FixedWingControl;
import dji.common.flightcontroller.VisionDetectionState.Callback;
import dji.common.flightcontroller.VisionDetectionState;
import dji.common.flightcontroller.VisionDrawHeadingMode;
import dji.common.flightcontroller.VisionDrawStatus;
import dji.common.flightcontroller.flightassistant.AdvancedGoHomeMode;
import dji.common.flightcontroller.flightassistant.FillLightMode;
import dji.common.flightcontroller.flightassistant.NavigationMode;
import dji.common.flightcontroller.flightassistant.NavigationModeException;
import dji.common.flightcontroller.flightassistant.PrecisionLandingMode;
import dji.common.flightcontroller.flightassistant.QuickShotParam;
import dji.common.flightcontroller.flightassistant.SmartEyeMode;
import dji.common.flightcontroller.flightassistant.SmartTrackBoundInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackCameraControl;
import dji.common.flightcontroller.flightassistant.SmartTrackPositionInfo;
import dji.common.flightcontroller.flightassistant.SmartTrackSubMode;
import dji.common.flightcontroller.flightassistant.TimeLapseSubMode;
import dji.common.mission.activetrack.ActiveTrackMode;
import dji.common.mission.activetrack.QuickShotMode;
import dji.common.mission.tapfly.TapFlyMode;
import dji.common.util.CallbackUtils;
import dji.internal.logics.CommonUtil;
import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.Data2100GetPushCheckStatus;
import dji.midware.data.model.P3.DataEyeGetPerceptionGesture;
import dji.midware.data.model.P3.DataEyeGetPushAdvancedPilotAssistantSystemState;
import dji.midware.data.model.P3.DataEyeGetPushAvoidanceParam;
import dji.midware.data.model.P3.DataEyeGetPushDrawState;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.midware.data.model.P3.DataEyeGetPushFaceDetectionTakeOffState;
import dji.midware.data.model.P3.DataEyeGetPushFixedWingState;
import dji.midware.data.model.P3.DataEyeGetPushFlatCheck;
import dji.midware.data.model.P3.DataEyeGetPushFrontAvoidance;
import dji.midware.data.model.P3.DataEyeGetPushMultiTrackingState;
import dji.midware.data.model.P3.DataEyeGetPushNavigationOSD;
import dji.midware.data.model.P3.DataEyeGetPushPOIExecutionParams;
import dji.midware.data.model.P3.DataEyeGetPushPOITargetInformation;
import dji.midware.data.model.P3.DataEyeGetPushPalmControlState;
import dji.midware.data.model.P3.DataEyeGetPushPointState;
import dji.midware.data.model.P3.DataEyeGetPushTimeLapseKeyFrame;
import dji.midware.data.model.P3.DataEyeGetPushTimeLapseOverallData;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus.TargetObjType;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus.TrackMode;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus;
import dji.midware.data.model.P3.DataEyeGetTimeLapseKeyFrameInfoByIndex;
import dji.midware.data.model.P3.DataEyePushVisionTip;
import dji.midware.data.model.P3.DataEyeSetHandGestureEnabled;
import dji.midware.data.model.P3.DataEyeSetPOIParams.ParamType;
import dji.midware.data.model.P3.DataEyeSetPOIParams;
import dji.midware.data.model.P3.DataEyeSetPerceptionGesture.CommandType;
import dji.midware.data.model.P3.DataEyeSetQuickMovieParams.ActionParam;
import dji.midware.data.model.P3.DataEyeSetQuickMovieParams.ActionParamIndex;
import dji.midware.data.model.P3.DataEyeSetQuickMovieParams;
import dji.midware.data.model.P3.DataEyeSmartTrackSelectTarget.ActionType;
import dji.midware.data.model.P3.DataEyeSmartTrackSelectTarget;
import dji.midware.data.model.P3.DataFlycGetPushAvoidParam;
import dji.midware.data.model.P3.DataFlycSetParams;
import dji.midware.data.model.P3.DataSingleSetPointPos.TapMode;
import dji.midware.data.model.P3.DataSingleVisualParam.DrawMode;
import dji.midware.data.model.P3.DataSingleVisualParam.ParamCmdId;
import dji.midware.data.model.P3.DataSingleVisualParam.TrackingMode;
import dji.midware.data.model.P3.DataSingleVisualParam;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class IntelligentFlightAssistant1860Abstraction extends IntelligentFlightAssistantAbstraction {
    private final String LANDING_PROTECTION_ENABLED;
    protected StabilizationState jqw;
    private final String lXA;
    private Callback lXB;
    private Callback lXC;
    protected static final String lXt;
    private static final String lXu;
    private static final String lXv;
    private static final String lXw;
    private static final String lXx;
    private ParamInfo lXy;
    private ParamInfo lXz;

    public void Illlllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.65 implements DJIDataCallBack {
            final boolean cPN;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.65(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.cPN = z;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illllllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illlllllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Illllllllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.61 implements DJIDataCallBack {
            final boolean cPN;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.61(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illlllllllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.55 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final boolean lXJ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.55(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lXJ = z;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("IsPOI2Enabled")
    public void Illllllllllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataSingleVisualParam().setGet(false).setParamCmdId(ParamCmdId.POI_ENABLED).setPOIEnabled(z).start(CallbackUtils.getSetterDJIDataCallback(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void Illlllllllllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.51 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.51(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Illllllllllllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.47 implements DJIDataCallBack {
            final boolean cPN;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.47(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("IsAdvancedPilotAssistantSystemEnabled")
    public void Illlllllllllllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataSingleVisualParam().setGet(false).setParamCmdId(ParamCmdId.OMNI_AVOIDANCE_SWITCH).setOmniAvoidanceEnable(z).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void Illllllllllllllllllllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.44 implements DJIDataCallBack {
            final boolean cPN;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.44(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.42 implements DJIDataCallBack {
            final boolean cPN;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.42(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, Boolean.valueOf(this.cPN));
            }
        }

    }

    public void Kkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.30 implements InnerCallback {
            final IntelligentFlightAssistant1860Abstraction lXD;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.30(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.28 implements InnerCallback {
            final boolean cPN;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.28(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, boolean z) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.cPN = z;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.22 implements InnerCallback {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.22(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Kkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Kkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.20 implements InnerCallback {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.20(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("PalmControlAwayIndoorEnabled")
    public void Kkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataSingleVisualParam().setGet(false).setParamCmdId(ParamCmdId.PALM_CONTROL_AWAY).setPalmControlAway(z).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Setter("HandGestureEnabled")
    public void Kkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataEyeSetHandGestureEnabled.getInstance().sd(z).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Kkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("TrackingMaximumSpeed")
    public void Kkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataSingleVisualParam().setGet(false).setTrackingMaximumSpeed(v).setParamCmdId(ParamCmdId.TRACK_MAXIMUM_SPEED).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Www(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.27 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.27(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSingleVisualParam dataSingleVisualParam0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.19 implements DJISDKCacheCommonMergeCallback {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.19(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.lUQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("g_config.mvo_cfg.mvo_func_en_0", new ParamInfoCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamInfo paramInfo0) {
                boolean z = paramInfo0.value.floatValue() > 0.0f;
                CallbackUtils.onSuccess(this.val$callback, Boolean.valueOf(z));
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void onFailure(Ccode ccode0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.11 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.11(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                Boolean boolean0 = Boolean.valueOf(this.jDY.getTrackIntelligent());
                CallbackUtils.onSuccess(this.val$callback, boolean0);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.9 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.9(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                float f = this.jDY.getCircleY();
                CallbackUtils.onSuccess(this.val$callback, Float.valueOf(f));
            }
        }

    }

    public void Wwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("POICurrentSpeed")
    public void Wwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataEyeSetPOIParams().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamType.VELOCITY).Wwwwwwwwwww(Float.valueOf(f)).start(CallbackUtils.getSetterDJIDataCallback(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void Wwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.53 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final float lXF;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.53(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, float f) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.49 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final float lXF;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.49(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, float f) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.34 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final float lXF;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.34(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, float f) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("ActiveAvoidanceEnabled")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!DJISDKCacheProductConfigManager.getInstance().Bz("ActiveAvoidanceEnabled")) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_UNSUPPORTED);
            return;
        }
        DJISDKCacheProductConfigManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("ActiveAvoidanceEnabled", Integer.valueOf(((int)boolean0.booleanValue())), new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.18 implements InnerCallback {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.18(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.15 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.15(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.16 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.16(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillLightMode fillLightMode0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, String s) {
        return intelligentFlightAssistant1860Abstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.26 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.26(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlycSetParams dataFlycSetParams0 = new DataFlycSetParams();
        dataFlycSetParams0.Kkkkkkkkkkkk(new String[]{"g_config.avoid_obstacle_limit_cfg.user_avoid_enable_0"});
        dataFlycSetParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Integer[]{(z ? ((int)1) : ((int)0))});
        dataFlycSetParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private TapFlyMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TapMode dataSingleSetPointPos$TapMode0) {
    }

    static ParamInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0) {
    }

    static ParamInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, ParamInfo paramInfo0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    protected TrackingMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode activeTrackMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, NavigationMode navigationMode0, FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    @Action("SmartTrackSubMode")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, SmartTrackSubMode smartTrackSubMode0) {
        DataSingleVisualParam dataSingleVisualParam0 = new DataSingleVisualParam().setGet(false).setParamCmdId(ParamCmdId.TRACK_MODE);
        DJIDataCallBack dJIDataCallBack0 = CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0);
        dataSingleVisualParam0.setTrackMode(TrackingMode.find(smartTrackSubMode0.value())).start(dJIDataCallBack0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, SmartTrackSubMode smartTrackSubMode0, SmartTrackPositionInfo smartTrackPositionInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Float float0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Integer integer0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.10 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.10(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        Integer integer0 = (int)1;
        Integer integer1 = (int)0;
        if(z) {
            DataFlycSetParams dataFlycSetParams0 = new DataFlycSetParams();
            dataFlycSetParams0.Kkkkkkkkkkkk(new String[]{"g_config.avoid_obstacle_limit_cfg.avoid_obstacle_enable_0", "g_config.avoid_obstacle_limit_cfg.user_avoid_enable_0", "g_config.go_home.avoid_enable_0"});
            dataFlycSetParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Integer[]{integer0, integer0, integer0});
            dataFlycSetParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final IntelligentFlightAssistant1860Abstraction lXD;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        DataFlycSetParams dataFlycSetParams1 = new DataFlycSetParams();
        dataFlycSetParams1.Kkkkkkkkkkkk(new String[]{"g_config.avoid_obstacle_limit_cfg.avoid_obstacle_enable_0", "g_config.avoid_obstacle_limit_cfg.user_avoid_enable_0", "g_config.go_home.avoid_enable_0"});
        dataFlycSetParams1.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Integer[]{integer1, integer1, integer1});
        dataFlycSetParams1.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    static ParamInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0) {
        return intelligentFlightAssistant1860Abstraction0.lXy;
    }

    static ParamInfo Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, ParamInfo paramInfo0) {
        intelligentFlightAssistant1860Abstraction0.lXy = paramInfo0;
        return paramInfo0;
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    protected ActiveTrackMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode dataSingleVisualParam$TrackingMode0, TargetObjType dataEyeGetPushTrackStatus$TargetObjType0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(long v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.60 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final DataEyeGetTimeLapseKeyFrameInfoByIndex lXK;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.60(DataEyeGetTimeLapseKeyFrameInfoByIndex dataEyeGetTimeLapseKeyFrameInfoByIndex0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.lXK = dataEyeGetTimeLapseKeyFrameInfoByIndex0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVisionTrackHeadingMode dJIVisionTrackHeadingMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.40 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final DJIVisionTrackHeadingMode lXI;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.40(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIVisionTrackHeadingMode dJIVisionTrackHeadingMode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIVisionTrackMode dJIVisionTrackMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.38 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final DJIVisionTrackMode lXH;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.38(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DJIVisionTrackMode dJIVisionTrackMode0) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lXH = dJIVisionTrackMode0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionDrawHeadingMode visionDrawHeadingMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.32 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final VisionDrawHeadingMode lXE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.32(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, VisionDrawHeadingMode visionDrawHeadingMode0) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lXE = visionDrawHeadingMode0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FillLightMode fillLightMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TimeLapseSubMode timeLapseSubMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode activeTrackMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.3 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.3(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawMode dataSingleVisualParam$DrawMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.36 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final DrawMode lXG;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.36(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DrawMode dataSingleVisualParam$DrawMode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, FixedWingControl fixedWingControl0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.62 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.62(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, NavigationMode navigationMode0, FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, SmartEyeMode smartEyeMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, SmartTrackBoundInfo smartTrackBoundInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, SmartTrackCameraControl smartTrackCameraControl0) {
    }

    @Action("SmartTrackConfirmTarget")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, SmartTrackSubMode smartTrackSubMode0) {
        new DataEyeSmartTrackSelectTarget().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionType.CONFIRM_TARGET).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.midware.data.model.P3.DataEyeSmartTrackSelectTarget.TrackingMode.find(smartTrackSubMode0.value())).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, SmartTrackSubMode smartTrackSubMode0, SmartTrackPositionInfo smartTrackPositionInfo0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, SmartTrackSubMode smartTrackSubMode0, Integer integer0) {
    }

    @Action("SWITCH_QUICK_SHOT_MODE")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, QuickShotMode quickShotMode0, QuickShotParam quickShotParam0) {
        float f5;
        boolean z = quickShotParam0.isClockwise();
        float f = quickShotParam0.getDistance();
        float f1 = -5.0f;
        float f2 = 0.0f;
        float f3 = 1.0f;
        float f4 = 60.0f;
        switch(quickShotMode0) {
            case POSITIVE_FLY: {
                f = 0.0f;
                f5 = 0.0f;
                f3 = 0.0f;
                f4 = 0.0f;
                goto label_34;
            }
            case REVERSE_FLY: {
                f5 = 1.0f;
                f3 = -4.0f;
                goto label_34;
            }
            case HEADLESS_PARALLEL: {
                if(!z) {
                    f1 = 4.0f;
                }
                f2 = f1;
                f5 = 0.0f;
                f3 = 0.0f;
                goto label_34;
            }
            case 4: {
                f2 = z ? -5.0f : 4.0f;
                f5 = 1.0f;
                f3 = -4.0f;
                goto label_34;
            }
            case 5: {
                f5 = 2.0f;
                f3 = 0.0f;
                goto label_34;
            }
            case 8: {
                f2 = z ? -5.0f : 4.0f;
                f5 = 1.0f;
            label_34:
                ArrayList arrayList0 = new ArrayList();
                arrayList0.add(new ActionParam(ActionParamIndex.ACTION_TYPE, quickShotMode0.value()));
                arrayList0.add(new ActionParam(ActionParamIndex.IS_START, ((int)0)));
                arrayList0.add(new ActionParam(ActionParamIndex.VELOCITY_X, f3));
                arrayList0.add(new ActionParam(ActionParamIndex.VELOCITY_Y, f2));
                arrayList0.add(new ActionParam(ActionParamIndex.VELOCITY_Z, f5));
                arrayList0.add(new ActionParam(ActionParamIndex.DISTANCE, f));
                arrayList0.add(new ActionParam(ActionParamIndex.TIME, f4));
                arrayList0.add(new ActionParam(ActionParamIndex.END_OF_PARAMS));
                DataEyeSetQuickMovieParams.getInstance().Wwwwwww(arrayList0).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
                return;
            }
            default: {
                f5 = 1.0f;
                f2 = 1.0f;
                goto label_34;
            }
        }
    }

    @Action("SmartTrackCircularVelocity")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Float float0) {
        new DataSingleVisualParam().setGet(false).setParamCmdId(ParamCmdId.TRACK_CIRCLE_Y).setCircleY(float0.floatValue()).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Integer integer0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float float0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.8 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.8(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long long0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.1 implements Callback {
            final IntelligentFlightAssistant1860Abstraction lXD;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.1(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0) {
            }

            @Override  // dji.common.flightcontroller.VisionDetectionState$Callback
            public void onUpdate(VisionDetectionState visionDetectionState0) {
            }
        }


        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.2 implements Callback {
            final IntelligentFlightAssistant1860Abstraction lXD;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.2(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0) {
            }

            @Override  // dji.common.flightcontroller.VisionDetectionState$Callback
            public void onUpdate(VisionDetectionState visionDetectionState0) {
            }
        }

    }

    public void aD(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.5 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.5(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aE(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.7 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.7(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSingleVisualParam dataSingleVisualParam0) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.jDY = dataSingleVisualParam0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("LandingProtectionEnabled")
    public void aF(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!DJISDKCacheProductConfigManager.getInstance().Bz("LandingProtectionEnabled")) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_UNSUPPORTED);
            return;
        }
        DJISDKCacheProductConfigManager.getInstance().Wwwwwwwwww("LandingProtectionEnabled", new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    public void aG(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.23 implements InnerCallback {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.23(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aH(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.25 implements InnerCallback {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.25(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
                ParamInfo paramInfo0 = DJISDKCacheProductConfigManager.getInstance().By("ActiveAvoidanceEnabled");
                IntelligentFlightAssistant1860Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lXD, paramInfo0);
                boolean z = IntelligentFlightAssistant1860Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lXD).value.intValue() != 0;
                CallbackUtils.onSuccess(this.val$callback, Boolean.valueOf(z));
            }
        }

    }

    @Getter("RTHObstacleAvoidanceEnabled")
    public void aI(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DJISDKCacheProductConfigManager.getInstance().Wwwwwwwwww("RTHObstacleAvoidanceEnabled", new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    public void aJ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.31 implements DJISDKCacheCommonMergeCallback {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.31(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aK(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.33 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.33(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aL(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.35 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.35(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSingleVisualParam dataSingleVisualParam0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aM(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.37 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.37(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSingleVisualParam dataSingleVisualParam0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("FlightControllerTrackMode")
    public void aN(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataSingleVisualParam dataSingleVisualParam0 = new DataSingleVisualParam();
        dataSingleVisualParam0.setGet(true).setParamCmdId(ParamCmdId.TRACK_MODE).start(new DJIDataCallBack(dataSingleVisualParam0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void aO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.41 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.41(DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.jDY = dataSingleVisualParam0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aP(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.43 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.43(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSingleVisualParam dataSingleVisualParam0) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.jDY = dataSingleVisualParam0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("FlightControllerTrackAutoFocus")
    public void aQ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataSingleVisualParam dataSingleVisualParam0 = new DataSingleVisualParam();
        dataSingleVisualParam0.setGet(true).setParamCmdId(ParamCmdId.TRACK_AUTO_FOCUS).start(new DJIDataCallBack(dataSingleVisualParam0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                boolean z = this.jDY.getTrackAutoFocus();
                CallbackUtils.onSuccess(this.val$callback, Boolean.valueOf(z));
            }
        });
    }

    @Getter("IsAdvancedPilotAssistantSystemEnabled")
    public void aR(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataSingleVisualParam dataSingleVisualParam0 = new DataSingleVisualParam();
        dataSingleVisualParam0.setGet(true).setParamCmdId(ParamCmdId.OMNI_AVOIDANCE_SWITCH).start(new DJIDataCallBack(dataSingleVisualParam0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void aS(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.48 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.48(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSingleVisualParam dataSingleVisualParam0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aT(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.50 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.50(DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                IntelligentFlightAssistant1860Abstraction.this = intelligentFlightAssistant1860Abstraction0;
                this.jDY = dataSingleVisualParam0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aU(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.54 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.54(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                float f = this.jDY.getCircleY();
                CallbackUtils.onSuccess(this.val$callback, Float.valueOf(f));
            }
        }

    }

    public void aV(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.56 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.56(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aW(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.57 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.57(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aX(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.58 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.58(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aY(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.59 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.59(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void aZ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.63 implements DJIDataCallBack {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final DataEyeGetPerceptionGesture lXL;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.63(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, DataEyeGetPerceptionGesture dataEyeGetPerceptionGesture0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("BottomAuxiliaryLightMode")
    public void ba(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataEyeGetPerceptionGesture dataEyeGetPerceptionGesture0 = new DataEyeGetPerceptionGesture();
        dataEyeGetPerceptionGesture0.setCommand(CommandType.FLASH_LIGHT).start(new DJIDataCallBack(dataEyeGetPerceptionGesture0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final IntelligentFlightAssistant1860Abstraction lXD;
            final DataEyeGetPerceptionGesture lXL;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Getter("FlightControllerDynamicHome")
    public void bb(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(CommonUtil.isSlaveRc(null)) {
            CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, Boolean.valueOf(false));
            return;
        }
        DataSingleVisualParam dataSingleVisualParam0 = new DataSingleVisualParam();
        dataSingleVisualParam0.setGet(true).setParamCmdId(ParamCmdId.DYNAMIC_HOME).start(new DJIDataCallBack(dataSingleVisualParam0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void bc(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.67 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.67(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSingleVisualParam dataSingleVisualParam0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bd(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.68 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.68(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSingleVisualParam dataSingleVisualParam0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void be(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.69 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistant1860Abstraction lXD;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction.69(IntelligentFlightAssistant1860Abstraction intelligentFlightAssistant1860Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSingleVisualParam dataSingleVisualParam0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bf(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private ActiveTrackMode dUT() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    public void onEvent3BackgroundThread(Data2100GetPushCheckStatus data2100GetPushCheckStatus0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushAdvancedPilotAssistantSystemState dataEyeGetPushAdvancedPilotAssistantSystemState0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushAvoidanceParam dataEyeGetPushAvoidanceParam0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushDrawState dataEyeGetPushDrawState0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushException dataEyeGetPushException0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isInPreciseLanding()), this.AY("PreciseLandingState"));
        if(!dataEyeGetPushException0.isInDraw()) {
            DJISDKCacheKey dJISDKCacheKey0 = this.AY("FlightControllerDrawStatus");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionDrawStatus.OTHER, dJISDKCacheKey0);
        }
        if(dataEyeGetPushException0.isInAdvanceHoming()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(true), this.AY("FlightControllerIsInAdvancedGoHome"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdvancedGoHomeState.find(dataEyeGetPushException0.getAdvanceGoHomeState().value()), this.AY("AdvancedGoHomeState"));
        }
        else {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(false), this.AY("FlightControllerIsInAdvancedGoHome"));
            DJISDKCacheKey dJISDKCacheKey1 = this.AY("AdvancedGoHomeState");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdvancedGoHomeState.NONE, dJISDKCacheKey1);
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isInPreciseLanding()), this.AY("IsInPreciseLanding"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isInTapFly()), this.AY("FlightControllerIsInTapFly"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isInTracking()), this.AY("FlightControllerIsInTracking"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataEyeGetPushException0.getTrackStatus(), this.AY("FlightControllerTrackException"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isInDraw()), this.AY("FlightControllerIsInDraw"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Long.valueOf(dataEyeGetPushException0.getVisionVersion()), this.AY("FlightControllerVisionVersion"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isMovingObjectDetectEnable()), this.AY("FlightControllerIsMovingObjDetect"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isMovingObjectDetectEnable()), this.AY("AdvancedGestureControlEnabled"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isQuickMovieExecuting()), this.AY("IsExecutingQuickMovie"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isTimeLapseEnabled()), "TimeLapseEnabled");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushException0.isPoi2Enabled()), this.AY("IsPOI2Enabled"));
    }

    public void onEvent3BackgroundThread(DataEyeGetPushFaceDetectionTakeOffState dataEyeGetPushFaceDetectionTakeOffState0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushFixedWingState dataEyeGetPushFixedWingState0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushFlatCheck dataEyeGetPushFlatCheck0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushFrontAvoidance dataEyeGetPushFrontAvoidance0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushMultiTrackingState dataEyeGetPushMultiTrackingState0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushNavigationOSD dataEyeGetPushNavigationOSD0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(NavigationMode.find(dataEyeGetPushNavigationOSD0.getCurrentNavigationMode().value()), "CurrentNavigationMode");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushNavigationOSD0.isNavigationExecuting()), "IsCurrentNavigationModeExecuting");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushNavigationOSD0.isWaiting()), "IsWaitingForNavigationModeSwitch");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(NavigationModeException.find(dataEyeGetPushNavigationOSD0.getFunctionException()), "EnterNavigationModeException");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(QuickShotMode.find(dataEyeGetPushNavigationOSD0.getQuickShotMode()), "QuickShotMode");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(AdvancedGoHomeMode.find(dataEyeGetPushNavigationOSD0.getGoHomeMode()), "AdvancedGoHomeMode");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(SmartEyeMode.find(dataEyeGetPushNavigationOSD0.getSmartEyeMode()), "SmartEyeMode");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(PrecisionLandingMode.find(dataEyeGetPushNavigationOSD0.getPreciseLandingState()), "PrecisionLandingMode");
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPOIExecutionParams dataEyeGetPushPOIExecutionParams0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPOITargetInformation dataEyeGetPushPOITargetInformation0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPalmControlState dataEyeGetPushPalmControlState0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPointState dataEyeGetPushPointState0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushTimeLapseKeyFrame dataEyeGetPushTimeLapseKeyFrame0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushTimeLapseOverallData dataEyeGetPushTimeLapseOverallData0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushTrackStatus dataEyeGetPushTrackStatus0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataEyeGetPushTrackStatus0.getRectMode() == TrackMode.TRACKING || dataEyeGetPushTrackStatus0.getRectMode() == TrackMode.NORMAL), KeyHelper.getIntelligentFlightAssistantKey("IsTracking"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataEyeGetPushTrackStatus0.getTrackingMode(), dataEyeGetPushTrackStatus0.getTargetType()), KeyHelper.getIntelligentFlightAssistantKey("ActiveTrackMode"));
        PlatformType dJIComponentManager$PlatformType0 = DJIComponentManager.getInstance().dmC();
        if(!PlatformType.WM230.equals(dJIComponentManager$PlatformType0)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataEyeGetPushTrackStatus0.getCurrentTrackingMaximumSpeed()), this.AY("TrackingMaximumSpeed"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataEyeGetPushTrackStatus0.getTrackingSpeedThreshold()), this.AY("TrackingSpeedThreshold"));
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(dataEyeGetPushTrackStatus0.getException(), "PalmControlException");
    }

    public void onEvent3BackgroundThread(DataEyePushVisionTip dataEyePushVisionTip0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushAvoidParam dataFlycGetPushAvoidParam0) {
    }
}

