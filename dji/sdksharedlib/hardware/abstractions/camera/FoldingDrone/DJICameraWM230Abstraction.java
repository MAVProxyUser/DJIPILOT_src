package dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone;

import dji.common.camera.OriginalPhotoSettings;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoPanoramaMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetSaveOriginalPhoto;
import dji.midware.data.model.P3.DataCameraGetSensorID;
import dji.midware.data.model.P3.DataEyeGetPushPseudoCameraParams;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl.PseudoCameraCmd;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.data.model.P3.DataSingleVisualParam.ParamCmdId;
import dji.midware.data.model.P3.DataSingleVisualParam;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.camera.multistorage.DJICameraMultiStorageAbstraction;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DJICameraWM230Abstraction extends DJICameraMultiStorageAbstraction {
    private InnerCallback lSI;
    private PhotoPanoramaMode lSJ;
    private Runnable lSK;
    private Object lSs;

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    @Getter("SerialNumber")
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraGetSensorID dataCameraGetSensorID0 = new DataCameraGetSensorID();
        dataCameraGetSensorID0.setReceiverId(this.dTr());
        dataCameraGetSensorID0.start(new DJIDataCallBack(dataCameraGetSensorID0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataCameraGetSensorID bIU;
            final DJICameraWM230Abstraction lSL;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = this.bIU.getSensorId();
                CallbackUtils.onSuccess(this.val$callback, s);
            }
        });
    }

    protected void Lllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction.4 implements DJIDataCallBack {
            final DJICameraWM230Abstraction lSL;
            final DataCameraGetSaveOriginalPhoto lSN;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction.4(DJICameraWM230Abstraction dJICameraWM230Abstraction0, DataCameraGetSaveOriginalPhoto dataCameraGetSaveOriginalPhoto0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Llllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataSingleVisualParam dataSingleVisualParam0 = new DataSingleVisualParam().setGet(true).setParamCmdId(ParamCmdId.PANORAMA_SAVE_ORG);
        dataSingleVisualParam0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, dataSingleVisualParam0) {
            final DataSingleVisualParam jDY;
            final DJICameraWM230Abstraction lSL;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Lllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int Wwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OriginalPhotoSettings originalPhotoSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction.2 implements DJIGetCallback {
            final DJICameraWM230Abstraction lSL;
            final OriginalPhotoSettings lSM;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction.2(DJICameraWM230Abstraction dJICameraWM230Abstraction0, OriginalPhotoSettings originalPhotoSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
                OriginalPhotoSettings originalPhotoSettings0 = new OriginalPhotoSettings(false);
                this.lSL.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lSM, originalPhotoSettings0, this.val$callback);
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraWM230Abstraction dJICameraWM230Abstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraWM230Abstraction dJICameraWM230Abstraction0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OriginalPhotoSettings originalPhotoSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraWM230Abstraction dJICameraWM230Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraWM230Abstraction dJICameraWM230Abstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraWM230Abstraction dJICameraWM230Abstraction0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OriginalPhotoSettings originalPhotoSettings0, OriginalPhotoSettings originalPhotoSettings1, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OriginalPhotoSettings originalPhotoSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    @Setter("PhotoPanoramaMode")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoPanoramaMode settingsDefinitions$PhotoPanoramaMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.Tl(settingsDefinitions$PhotoPanoramaMode0.value())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMAND_NOT_SUPPORTED_BY_FIRMWARE);
            return;
        }
        DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0 = new DataEyeSetPseudoCameraControl();
        if(this.lSI != null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_SYSTEM_BUSY);
            return;
        }
        this.lSI = dJISDKCacheHWAbstraction$InnerCallback0;
        this.lSJ = settingsDefinitions$PhotoPanoramaMode0;
        this.dTK();
        dataEyeSetPseudoCameraControl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PseudoCameraCmd.find(settingsDefinitions$PhotoPanoramaMode0.value())).start(null);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction.1 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraWM230Abstraction lSL;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction.1(DJICameraWM230Abstraction dJICameraWM230Abstraction0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction
    public boolean byF() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean cXP() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dSU() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dSV() {
        return true;
    }

    protected boolean dTJ() {
    }

    private void dTK() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneXAbstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isInternalStorageSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraFoldingDroneSAbstraction
    public boolean isMediaDownloadModeSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void onEvent3BackgroundThread(DataEyeGetPushPseudoCameraParams dataEyeGetPushPseudoCameraParams0) {
    }

    class dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction.5 implements Runnable {
        final DJICameraWM230Abstraction lSL;

        dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM230Abstraction.5(DJICameraWM230Abstraction dJICameraWM230Abstraction0) {
        }

        @Override
        public void run() {
        }
    }

}

