package dji.sdksharedlib.hardware.abstractions.camera.zenmuse;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.FileIndexMode;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.StorageLocation;
import dji.common.camera.SettingsDefinitions.ThermalIsothermUnit;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.DJIParamMinMaxCapability;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetPushStorageInfo;
import dji.midware.data.model.P3.DataCameraGetPushTauParam;
import dji.midware.data.model.P3.DataCameraTauParamIsothermValue;
import dji.midware.data.model.P3.DataCameraTauParamer.ParamCmd;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DJICameraWM245DualLightIRAbstraction extends DJICameraTauXT2Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void OO000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.4 implements DJIActionCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.4(DJICameraWM245DualLightIRAbstraction dJICameraWM245DualLightIRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    public void QQOOOOO(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.16 implements DJIGetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.16(DJICameraWM245DualLightIRAbstraction dJICameraWM245DualLightIRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public void Ss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.14 implements DJIGetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.14(DJICameraWM245DualLightIRAbstraction dJICameraWM245DualLightIRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    @Setter("ThermalIsothermLowerValue")
    public void Wwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DataCameraGetPushTauParam.getInstance().getIsothermUnit(this.getExpectedSenderIdByIndex()) == 0) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        if(v > DataCameraGetPushTauParam.getInstance().getIsothermUpper(this.getExpectedSenderIdByIndex())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        DataCameraTauParamIsothermValue dataCameraTauParamIsothermValue0 = new DataCameraTauParamIsothermValue();
        dataCameraTauParamIsothermValue0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamCmd.ISOTHERM_LOWER).Wwwwwwwwwwwwwwww(((short)v)).rH(false);
        dataCameraTauParamIsothermValue0.setReceiverId(this.dTr());
        dataCameraTauParamIsothermValue0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.11 implements DJIDataCallBack {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.11(DJICameraWM245DualLightIRAbstraction dJICameraWM245DualLightIRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.8 implements DJISetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.8(DJICameraWM245DualLightIRAbstraction dJICameraWM245DualLightIRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.7 implements DJISetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.7(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraWM245DualLightIRAbstraction.this = dJICameraWM245DualLightIRAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.15 implements DJISetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.15(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraWM245DualLightIRAbstraction.this = dJICameraWM245DualLightIRAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    @Setter("CUSTOM_INFORMATION")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, "CUSTOM_INFORMATION", s, new DJISetCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.1 implements DJISetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.1(DJICameraWM245DualLightIRAbstraction dJICameraWM245DualLightIRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.2 implements DJISetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.2(DJICameraWM245DualLightIRAbstraction dJICameraWM245DualLightIRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FileIndexMode settingsDefinitions$FileIndexMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.17 implements DJISetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.17(DJICameraWM245DualLightIRAbstraction dJICameraWM245DualLightIRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(0, "PhotoFileFormat", settingsDefinitions$PhotoFileFormat0, new DJISetCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.9 implements DJISetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.9(DJICameraWM245DualLightIRAbstraction dJICameraWM245DualLightIRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StorageLocation settingsDefinitions$StorageLocation0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.3 implements DJISetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.3(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraWM245DualLightIRAbstraction.this = dJICameraWM245DualLightIRAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileFormat settingsDefinitions$VideoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.10 implements DJISetCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.10(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraWM245DualLightIRAbstraction.this = dJICameraWM245DualLightIRAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, StorageLocation settingsDefinitions$StorageLocation0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.5 implements DJIActionCallback {
            final DJICameraWM245DualLightIRAbstraction lTE;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraWM245DualLightIRAbstraction.5(DJICameraWM245DualLightIRAbstraction dJICameraWM245DualLightIRAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public boolean cXN() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction
    protected DJIParamMinMaxCapability dTU() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction
    protected DJIParamMinMaxCapability dTV() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction
    public String getDisplayName() {
        return "Mavic 2 Enterprise Dual-Thermal";
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isInternalStorageSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isPhotoQuickViewSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraTauXT2Abstraction
    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
        super.onEvent3BackgroundThread(dataCameraGetPushShotParams0);
        boolean z = dataCameraGetPushShotParams0.isLockedGimbalWhenShot();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), "isLockedGimbalWhenShot");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), "AutoLockGimbalEnabled");
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio.find(dataCameraGetPushShotParams0.getImageRatio().value()), this.AY("PhotoAspectRatio"));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void onEvent3BackgroundThread(DataCameraGetPushStorageInfo dataCameraGetPushStorageInfo0) {
    }
}

