package dji.sdksharedlib.hardware.abstractions.camera.GD600;

import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJICameraError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataBaseCameraSetting;
import dji.midware.data.model.P3.DataCameraGetImageSize.RatioType;
import dji.midware.data.model.P3.DataCameraGetImageSize.SizeType;
import dji.midware.data.model.P3.DataCameraGetSensorID;
import dji.midware.data.model.P3.DataCameraSetImageSize;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl.PseudoCameraCmdResult;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;

public class DJICameraWM245DualLightVLAbstraction extends DJICameraXT2Abstraction {
    private static final int lTb;

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraWM245DualLightVLAbstraction.2 implements DJIDataCallBack {
            final DataCameraGetSensorID bIU;
            final DJICameraWM245DualLightVLAbstraction lTc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraWM245DualLightVLAbstraction.2(DJICameraWM245DualLightVLAbstraction dJICameraWM245DualLightVLAbstraction0, DataCameraGetSensorID dataCameraGetSensorID0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = this.bIU.getSensorId();
                CallbackUtils.onSuccess(this.val$callback, s);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public void Wwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraWM245DualLightVLAbstraction.6 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraWM245DualLightVLAbstraction lTc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraWM245DualLightVLAbstraction.6(DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraWM245DualLightVLAbstraction.this = dJICameraWM245DualLightVLAbstraction0;
                this.lRF = dataEyeSetPseudoCameraControl0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(CacheHelper.Kkkkkkkkkkkkkkkkkk(DJICameraWM245DualLightVLAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraWM245DualLightVLAbstraction.this), "ShootPhotoMode") == ShootPhotoMode.PANORAMA) {
                    CallbackUtils.onSuccess(this.val$callback, null);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJICameraError.COMMON_EXECUTION_FAILED);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraWM245DualLightVLAbstraction dJICameraWM245DualLightVLAbstraction0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJICameraWM245DualLightVLAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShootPhotoMode0, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    @Setter("PhotoAspectRatio")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        SizeType dataCameraGetImageSize$SizeType0 = SizeType.DEFAULT;
        PhotoAspectRatio[] arr_settingsDefinitions$PhotoAspectRatio = (PhotoAspectRatio[])CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "PhotoAspectRatioRange");
        int v = 1;
        if(arr_settingsDefinitions$PhotoAspectRatio != null) {
            int v1 = 0;
            while(v1 < arr_settingsDefinitions$PhotoAspectRatio.length) {
                if(arr_settingsDefinitions$PhotoAspectRatio[v1] == settingsDefinitions$PhotoAspectRatio0) {
                    goto label_10;
                }
                ++v1;
            }
            v = 0;
        }
    label_10:
        if(v == 0) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        DataCameraSetImageSize dataCameraSetImageSize0 = DataCameraSetImageSize.getInstance();
        dataCameraSetImageSize0.setReceiverId(this.dTr());
        dataCameraSetImageSize0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataCameraGetImageSize$SizeType0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RatioType.find(settingsDefinitions$PhotoAspectRatio0.value())).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraWM245DualLightVLAbstraction lTc;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraWM245DualLightVLAbstraction dJICameraWM245DualLightVLAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraWM245DualLightVLAbstraction dJICameraWM245DualLightVLAbstraction0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    @Setter("PhotoBurstCount")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataBaseCameraSetting dataBaseCameraSetting0 = new DataBaseCameraSetting();
        dataBaseCameraSetting0.xK("Continuous");
        dataBaseCameraSetting0.Ja(settingsDefinitions$PhotoBurstCount0.value());
        dataBaseCameraSetting0.setReceiverId(this.dTr());
        dataBaseCameraSetting0.cv(0, 1);
        dataBaseCameraSetting0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraWM245DualLightVLAbstraction lTc;
            final InnerCallback val$callback;

            {
                DJICameraWM245DualLightVLAbstraction.this = dJICameraWM245DualLightVLAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                }
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoPanoramaMode settingsDefinitions$PhotoPanoramaMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraWM245DualLightVLAbstraction.4 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraWM245DualLightVLAbstraction lTc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraWM245DualLightVLAbstraction.4(DJICameraWM245DualLightVLAbstraction dJICameraWM245DualLightVLAbstraction0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraWM245DualLightVLAbstraction.5 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraWM245DualLightVLAbstraction lTc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraWM245DualLightVLAbstraction.5(DJICameraWM245DualLightVLAbstraction dJICameraWM245DualLightVLAbstraction0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lRF.getPseudoCameraCmdResult() == PseudoCameraCmdResult.PSEUDO_CAMERA_ACK_SUCCESS) {
                    DJICameraWM245DualLightVLAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTc, ShootPhotoMode.SINGLE, this.val$callback);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJICameraError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dSU() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int dTE() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction
    public int dTw() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction
    public int dTx() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean dj(int v, int v1) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraXT2Abstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isHybridZoomSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isInternalStorageSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean isPhotoQuickViewSupported() {
    }
}

