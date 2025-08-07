package dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone;

import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJICameraError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction;

public class DJICameraSparkAbstraction extends DJICameraBaseAbstraction {
    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraSparkAbstraction dJICameraSparkAbstraction0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraSparkAbstraction dJICameraSparkAbstraction0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraSparkAbstraction dJICameraSparkAbstraction0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraSparkAbstraction dJICameraSparkAbstraction0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJICameraSparkAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShootPhotoMode0, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraSparkAbstraction dJICameraSparkAbstraction0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public ShootPhotoMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraSparkAbstraction.1 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraSparkAbstraction lSG;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraSparkAbstraction.1(DJICameraSparkAbstraction dJICameraSparkAbstraction0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraSparkAbstraction.2 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraSparkAbstraction lSG;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraSparkAbstraction.2(DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraSparkAbstraction.this = dJICameraSparkAbstraction0;
                this.lRF = dataEyeSetPseudoCameraControl0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(CacheHelper.AC("ShootPhotoMode") == ShootPhotoMode.PANORAMA) {
                    DJICameraSparkAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraSparkAbstraction.this, ShootPhotoMode.SINGLE, this.val$callback);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJICameraError.COMMON_EXECUTION_FAILED);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }


        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraSparkAbstraction.3 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraSparkAbstraction lSG;
            final ShootPhotoMode lSH;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraSparkAbstraction.3(DJICameraSparkAbstraction dJICameraSparkAbstraction0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean byF() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dSU() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dSV() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTe() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isMediaDownloadModeSupported() {
    }
}

