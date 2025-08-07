package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoStandard;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataBaseCameraSetting;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class VideoSettingsModule extends BaseCameraModule {
    private static final String TAG;

    static {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VideoSettingsModule.3 implements DJIDataCallBack {
            final VideoSettingsModule mgr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VideoSettingsModule.3(VideoSettingsModule videoSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileFormat settingsDefinitions$VideoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.VideoSettingsModule.2 implements DJIDataCallBack {
            final VideoSettingsModule mgr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.VideoSettingsModule.2(VideoSettingsModule videoSettingsModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("VideoStandard")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStandard settingsDefinitions$VideoStandard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(settingsDefinitions$VideoStandard0 != null && settingsDefinitions$VideoStandard0 != VideoStandard.UNKNOWN) {
            DataBaseCameraSetting dataBaseCameraSetting0 = new DataBaseCameraSetting();
            dataBaseCameraSetting0.xK("Standard");
            dataBaseCameraSetting0.setReceiverId(this.dTr());
            dataBaseCameraSetting0.Ja(settingsDefinitions$VideoStandard0.value());
            dataBaseCameraSetting0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, settingsDefinitions$VideoStandard0) {
                final VideoStandard lSo;
                final VideoSettingsModule mgr;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                    int v = DataCameraGetPushShotParams.getInstance().getVideoStandard(this.mgr.getExpectedSenderIdByIndex());
                    if(this.lSo.value() == v) {
                        CallbackUtils.onSuccess(this.val$callback, null);
                        return;
                    }
                    DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                    CallbackUtils.onFailure(this.val$callback, dJIError0);
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_PARAM_ILLEGAL);
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }
}

