package dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone;

import dji.common.camera.OriginalPhotoSettings;
import dji.common.camera.SaveOriginalPhotoState.Builder;
import dji.common.camera.SaveOriginalPhotoState;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.VideoFileCompressionStandard;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetSaveOriginalPhoto;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DJICameraWM240HasselbladAbstraction extends DJICameraWM230Abstraction {
    @Getter("HyperlapseOriginalPhotoSettings")
    public void Lllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraGetSaveOriginalPhoto dataCameraGetSaveOriginalPhoto0 = new DataCameraGetSaveOriginalPhoto();
        dataCameraGetSaveOriginalPhoto0.setReceiverId(this.dTr());
        dataCameraGetSaveOriginalPhoto0.start(new DJIDataCallBack(dataCameraGetSaveOriginalPhoto0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataCameraGetSaveOriginalPhoto lSN;
            final DJICameraWM240HasselbladAbstraction lSO;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Llllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM240HasselbladAbstraction.1 implements DJIDataCallBack {
            final DataCameraGetSaveOriginalPhoto lSN;
            final DJICameraWM240HasselbladAbstraction lSO;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM240HasselbladAbstraction.1(DJICameraWM240HasselbladAbstraction dJICameraWM240HasselbladAbstraction0, DataCameraGetSaveOriginalPhoto dataCameraGetSaveOriginalPhoto0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                Builder saveOriginalPhotoState$Builder0 = new Builder();
                saveOriginalPhotoState$Builder0.setHyperLapseState(this.lSN.getHyperLapseEnable());
                saveOriginalPhotoState$Builder0.setPanoState(this.lSN.getPanoEnable());
                saveOriginalPhotoState$Builder0.setHyperLapseFileType(PhotoFileFormat.find(this.lSN.getHyperLapseFileType()));
                saveOriginalPhotoState$Builder0.setPanoFileType(PhotoFileFormat.find(this.lSN.getPanoFileType()));
                SaveOriginalPhotoState saveOriginalPhotoState0 = saveOriginalPhotoState$Builder0.build();
                CallbackUtils.onSuccess(this.val$callback, saveOriginalPhotoState0);
            }
        }

    }

    @Setter("HyperlapseOriginalPhotoSettings")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OriginalPhotoSettings originalPhotoSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(originalPhotoSettings0 == null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "PanoOriginalPhotoSettings", new DJIGetCallback(originalPhotoSettings0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraWM240HasselbladAbstraction lSO;
            final OriginalPhotoSettings lSP;
            final InnerCallback val$callback;

            {
                DJICameraWM240HasselbladAbstraction.this = dJICameraWM240HasselbladAbstraction0;
                this.lSP = originalPhotoSettings0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                DJICameraWM240HasselbladAbstraction.this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((dJISDKCacheParamValue0 == null || dJISDKCacheParamValue0.getData() == null ? new OriginalPhotoSettings(false) : ((OriginalPhotoSettings)dJISDKCacheParamValue0.getData())), this.lSP, this.val$callback);
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SaveOriginalPhotoState saveOriginalPhotoState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoPanoramaMode settingsDefinitions$PhotoPanoramaMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM240HasselbladAbstraction.4 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraWM240HasselbladAbstraction lSO;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM240HasselbladAbstraction.4(DJICameraWM240HasselbladAbstraction dJICameraWM240HasselbladAbstraction0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileCompressionStandard settingsDefinitions$VideoFileCompressionStandard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dTD() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction
    protected boolean dTJ() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction
    public boolean dTb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTe() {
        return false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction
    public String getDisplayName() {
        return "Mavic 2 Pro Camera";
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isAdjustableApertureSupported() {
    }
}

