package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.error.DJICameraError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl.PseudoCameraCmdResult;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class SpecialShootRecordModule extends BaseCameraModule {
    private static final String TAG;
    protected PhotoTimeIntervalSettings lRr;

    static {
    }

    public void OO0000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Ooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.SpecialShootRecordModule.2 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final SpecialShootRecordModule mgi;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.SpecialShootRecordModule.2(SpecialShootRecordModule specialShootRecordModule0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lRF.getPseudoCameraCmdResult() != PseudoCameraCmdResult.PSEUDO_CAMERA_ACK_SUCCESS) {
                    CallbackUtils.onFailure(this.val$callback, DJICameraError.COMMON_EXECUTION_FAILED);
                    return;
                }
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public void Wwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.SpecialShootRecordModule.1 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final SpecialShootRecordModule mgi;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.SpecialShootRecordModule.1(SpecialShootRecordModule specialShootRecordModule0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpecialShootRecordModule specialShootRecordModule0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
    }

    protected boolean dTs() {
    }

    protected boolean dTt() {
    }

    private boolean dWp() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
        super.destroy();
    }

    class dji.sdksharedlib.hardware.module.camera.SpecialShootRecordModule.3 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode;

        static {
            dji.sdksharedlib.hardware.module.camera.SpecialShootRecordModule.3.$SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode = new int[FlatCameraMode.values().length];
            try {
                dji.sdksharedlib.hardware.module.camera.SpecialShootRecordModule.3.$SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode[FlatCameraMode.PHOTO_SINGLE.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.SpecialShootRecordModule.3.$SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode[FlatCameraMode.PHOTO_INTERVAL.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.sdksharedlib.hardware.module.camera.SpecialShootRecordModule.3.$SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode[FlatCameraMode.PHOTO_PANORAMA.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

