package dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant;

import dji.common.error.DJIError;
import dji.common.flightcontroller.flightassistant.SmartCaptureFollowingMode;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataEyeGetPushException;
import dji.midware.data.model.P3.DataEyeGetPushMultiTrackingInformation.MultiTrackingTargetInformation;
import dji.midware.data.model.P3.DataEyeGetPushMultiTrackingInformation;
import dji.midware.data.model.P3.DataEyeGetPushMultiTrackingState;
import dji.midware.data.model.P3.DataEyeGetPushPalmControlNotification;
import dji.midware.data.model.P3.DataEyeGetPushTrackStatus.TrackMode;
import dji.midware.data.model.P3.DataSingleVisualParam.ParamCmdId;
import dji.midware.data.model.P3.DataSingleVisualParam;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.ArrayList;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class IntelligentFlightAssistantWM230Abstraction extends IntelligentFlightAssistantMavicProAbstraction {
    public void Wwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SmartCaptureFollowingMode smartCaptureFollowingMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void br(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantWM230Abstraction.1 implements DJIDataCallBack {
            final DataSingleVisualParam jDY;
            final IntelligentFlightAssistantWM230Abstraction lYh;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantWM230Abstraction.1(IntelligentFlightAssistantWM230Abstraction intelligentFlightAssistantWM230Abstraction0, DataSingleVisualParam dataSingleVisualParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("SmartCaptureFollowingMode")
    public void bs(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataSingleVisualParam dataSingleVisualParam0 = new DataSingleVisualParam();
        dataSingleVisualParam0.setParamCmdId(ParamCmdId.PALM_CONTROL_MODE).setGet(true).start(new DJIDataCallBack(dataSingleVisualParam0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataSingleVisualParam jDY;
            final InnerCallback lPZ;
            final IntelligentFlightAssistantWM230Abstraction lYh;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.lPZ, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void bt(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void bu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void bv(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void bw(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantWM230Abstraction.3 implements DJIDataCallBack {
            final IntelligentFlightAssistantWM230Abstraction lYh;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantWM230Abstraction.3(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                IntelligentFlightAssistantWM230Abstraction.this = intelligentFlightAssistantWM230Abstraction0;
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

    private DJISDKCacheCommonMergeCallback bx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        return new DJISDKCacheCommonMergeCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final InnerCallback lPZ;
            final IntelligentFlightAssistantWM230Abstraction lYh;

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        };
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    public void onEvent3BackgroundThread(DataEyeGetPushException dataEyeGetPushException0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEyeGetPushMultiTrackingInformation dataEyeGetPushMultiTrackingInformation0) {
        ArrayList arrayList0 = dataEyeGetPushMultiTrackingInformation0.getMultiTrackingTargetsInformation();
        if(arrayList0.size() > 0) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackMode.find(((MultiTrackingTargetInformation)arrayList0.get(0)).mode), KeyHelper.getIntelligentFlightAssistantKey("MultiTrackingTrackMode"));
            return;
        }
        DJISDKCacheKey dJISDKCacheKey0 = KeyHelper.getIntelligentFlightAssistantKey("MultiTrackingTrackMode");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackMode.LOST, dJISDKCacheKey0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    public void onEvent3BackgroundThread(DataEyeGetPushMultiTrackingState dataEyeGetPushMultiTrackingState0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushPalmControlNotification dataEyeGetPushPalmControlNotification0) {
    }
}

