package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.error.DJICameraError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class PhotoPanoramaModeModule extends BaseCameraModule {
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoPanoramaMode settingsDefinitions$PhotoPanoramaMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.PhotoPanoramaModeModule.1 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final PhotoPanoramaModeModule mfU;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.PhotoPanoramaModeModule.1(PhotoPanoramaModeModule photoPanoramaModeModule0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, DJICameraError.COMMON_EXECUTION_FAILED);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

