package dji.sdksharedlib.hardware.abstractions.camera.TP1810;

import android.text.TextUtils;
import dji.common.camera.CameraUtils;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.ThermalScene;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetMediaFileCustomInfo;
import dji.midware.data.model.P3.DataCameraGetPushShotParams.RcWheelMode;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushTauParam;
import dji.midware.data.model.P3.DataCameraTauParamIsothermValue;
import dji.midware.data.model.P3.DataCameraTauParamer.ParamCmd;
import dji.midware.data.model.P3.DataSpecialControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction;

public class DJICameraTP1810Abstraction extends DJICameraXTBaseAbstraction {
    @Getter("CUSTOM_INFORMATION")
    public void Ss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        ((DataCameraGetMediaFileCustomInfo)DataCameraGetMediaFileCustomInfo.getInstance().setReceiverId(this.dTr(), DataCameraGetMediaFileCustomInfo.class)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraTP1810Abstraction lTj;
            final InnerCallback val$callback;

            {
                DJICameraTP1810Abstraction.this = dJICameraTP1810Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = DataCameraGetMediaFileCustomInfo.getInstance().getCustomInformation();
                if(TextUtils.isEmpty(s)) {
                    CallbackUtils.onFailure(this.val$callback, DJICameraError.PARAMETERS_GET_FAILED);
                    return;
                }
                CallbackUtils.onSuccess(this.val$callback, s);
            }
        });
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
        dataCameraTauParamIsothermValue0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    @Action("StartRecordVideo")
    public void Wwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        Object object0 = CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getFlightControllerKey("control_gimbal_behavior"));
        if(object0 != null && object0 == ControlGimbalBehavior.BOTH_MOVE) {
            super.Wwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        if(this.dTu()) {
            super.Wwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        if(CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "Mode") != CameraMode.RECORD_VIDEO && CacheHelper.Kkkkkkkkkkkkkkkkkk(this.index, "Mode") != CameraMode.BROADCAST) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.UNSUPPORTED_CMD_STATE);
            return;
        }
        if(!CameraUtils.isSDCardReady(this.index)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.SD_CARD_ERROR);
            return;
        }
        if((CameraUtils.isInActionMode(this.index)) && (CameraUtils.isRecordActionExecutable(this.index))) {
            DataSpecialControl.getInstance().setRecordType(true).start(20L);
            CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, null);
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.UNSUPPORTED_CMD_STATE);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.TP1810.DJICameraTP1810Abstraction.4 implements DJIDataCallBack {
            final DJICameraTP1810Abstraction lTj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.TP1810.DJICameraTP1810Abstraction.4(DJICameraTP1810Abstraction dJICameraTP1810Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
        return settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.SINGLE || settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.INTERVAL || settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.BURST;
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
        PhotoBurstCount settingsDefinitions$PhotoBurstCount0 = PhotoBurstCount.find(dataCameraGetPushShotParams0.getContinuous());
        PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0 = PhotoAspectRatio.find(dataCameraGetPushShotParams0.getImageRatio().value());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoBurstCount0, this.AY("PhotoBurstCount"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoAspectRatio0, this.AY("PhotoAspectRatio"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataCameraGetPushShotParams0.getTimeCountdown()), this.AY("IntervalShootCountdown"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcWheelMode.find(dataCameraGetPushShotParams0.getCtrObjectForOne()), this.AY("RcWheelMode"));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.TP1810.DJICameraTP1810Abstraction.1 implements DJIDataCallBack {
            final DJICameraTP1810Abstraction lTj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.TP1810.DJICameraTP1810Abstraction.1(DJICameraTP1810Abstraction dJICameraTP1810Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, object0);
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.TP1810.DJICameraTP1810Abstraction.3 implements DJIDataCallBack {
            final DJICameraTP1810Abstraction lTj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.TP1810.DJICameraTP1810Abstraction.3(DJICameraTP1810Abstraction dJICameraTP1810Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.TP1810.DJICameraTP1810Abstraction.2 implements DJIDataCallBack {
            final DJICameraTP1810Abstraction lTj;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.TP1810.DJICameraTP1810Abstraction.2(DJICameraTP1810Abstraction dJICameraTP1810Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalScene settingsDefinitions$ThermalScene0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileFormat settingsDefinitions$VideoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalScene settingsDefinitions$ThermalScene0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public boolean cXN() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction
    public void onEvent3BackgroundThread(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
    }
}

