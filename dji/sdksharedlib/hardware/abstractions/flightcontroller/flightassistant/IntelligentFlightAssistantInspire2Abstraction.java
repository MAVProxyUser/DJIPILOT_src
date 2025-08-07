package dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant;

import dji.common.mission.activetrack.ActiveTrackMode;
import dji.common.util.CallbackUtils;
import dji.internal.airlink.CameraVideoStream;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIProductManager;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataDm368SetActiveTrackCamera;
import dji.midware.data.model.P3.DataSingleVisualParam.TrackingMode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DoubleCameraSupportUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;

public class IntelligentFlightAssistantInspire2Abstraction extends IntelligentFlightAssistant1860Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    protected TrackingMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode activeTrackMode0) {
    }

    @Setter("ActiveTrackCameraStream")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraVideoStream cameraVideoStream0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataDm368SetActiveTrackCamera dataDm368SetActiveTrackCamera0 = new DataDm368SetActiveTrackCamera();
        CameraType dataCameraGetPushStateInfo$CameraType0 = CameraType.find(cameraVideoStream0.cWo().value());
        ((DataDm368SetActiveTrackCamera)dataDm368SetActiveTrackCamera0.setReceiverId(dataDm368SetActiveTrackCamera0.Illlllllllllllllllllllllllll(DJIProductManager.getInstance().dpo()), DataDm368SetActiveTrackCamera.class)).Kkkkkkkkkkkkkkkkkkkkkkkkkk(dataCameraGetPushStateInfo$CameraType0).LP(cameraVideoStream0.cWq()).LO(cameraVideoStream0.cWp().value()).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataCameraGetPushStateInfo$CameraType0) {
            final IntelligentFlightAssistantInspire2Abstraction lXN;
            final CameraType lXP;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dji.common.camera.SettingsDefinitions.CameraType settingsDefinitions$CameraType0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantInspire2Abstraction.2 implements DJIDataCallBack {
            final IntelligentFlightAssistantInspire2Abstraction lXN;
            final dji.common.camera.SettingsDefinitions.CameraType lXO;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantInspire2Abstraction.2(IntelligentFlightAssistantInspire2Abstraction intelligentFlightAssistantInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, dji.common.camera.SettingsDefinitions.CameraType settingsDefinitions$CameraType0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
                if(this.lXO.value() == DataCameraGetPushStateInfo.getInstance().getCameraType(2).value()) {
                    DoubleCameraSupportUtil.Sj(2);
                    return;
                }
                DoubleCameraSupportUtil.Sj(0);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode activeTrackMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantInspire2Abstraction.1 implements DJIDataCallBack {
            final IntelligentFlightAssistantInspire2Abstraction lXN;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantInspire2Abstraction.1(IntelligentFlightAssistantInspire2Abstraction intelligentFlightAssistantInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantInspire2Abstraction.4 {
        static final int[] $SwitchMap$dji$common$mission$activetrack$ActiveTrackMode;

        static {
        }
    }

}

