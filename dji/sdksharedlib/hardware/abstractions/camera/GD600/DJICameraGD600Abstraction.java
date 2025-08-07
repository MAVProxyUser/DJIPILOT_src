package dji.sdksharedlib.hardware.abstractions.camera.GD600;

import android.graphics.PointF;
import dji.common.camera.CameraUtils;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.AntiFlickerFrequency;
import dji.common.camera.SettingsDefinitions.Aperture;
import dji.common.camera.SettingsDefinitions.CameraColor;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.ISO;
import dji.common.camera.SettingsDefinitions.PhotoAspectRatio;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.VideoFileFormat;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.common.camera.SettingsDefinitions.WhiteBalancePreset;
import dji.common.camera.StabilizationState;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetDefogEnabled;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetPushTapZoomStateInfo;
import dji.midware.data.model.P3.DataCameraIRCEnable;
import dji.midware.data.model.P3.DataCameraSetOpticsZoomMode.OpticsZommMode;
import dji.midware.data.model.P3.DataCameraSetOpticsZoomMode.ZoomSpeed;
import dji.midware.data.model.P3.DataCameraSetOpticsZoomMode;
import dji.midware.data.model.P3.DataCameraSetPhoto.TYPE;
import dji.midware.data.model.P3.DataCameraSetTapZoom;
import dji.midware.data.model.P3.DataEyeGetPushStabilizationState;
import dji.midware.data.model.P3.DataSpecialControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class DJICameraGD600Abstraction extends DJICameraZ3Abstraction implements DJIParamAccessListener {
    private StabilizationState jqw;

    public void Ll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Action("OneKeyZoom")
    public void Lll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataCameraSetOpticsZoomMode().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OpticsZommMode.SETZOOM, ZoomSpeed.FASTEST, 0, 0).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraGD600Abstraction lSQ;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Llll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction.4 implements DJIDataCallBack {
            final DJICameraGD600Abstraction lSQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction.4(DJICameraGD600Abstraction dJICameraGD600Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                Boolean boolean0 = Boolean.valueOf(DataCameraGetDefogEnabled.getInstance().getEnabled());
                CallbackUtils.onSuccess(this.val$callback, boolean0);
            }
        }

    }

    public void Lllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction.3 implements DJIDataCallBack {
            final DJICameraGD600Abstraction lSQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction.3(DJICameraGD600Abstraction dJICameraGD600Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Llllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction.2 implements DJIDataCallBack {
            final DJICameraGD600Abstraction lSQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraGD600Abstraction.this = dJICameraGD600Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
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
    public void Sssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Uuuuuuuuuuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction.7 implements DJIDataCallBack {
            final DJICameraGD600Abstraction lSQ;
            final DataCameraIRCEnable lSR;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction.7(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraIRCEnable dataCameraIRCEnable0) {
                DJICameraGD600Abstraction.this = dJICameraGD600Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lSR = dataCameraIRCEnable0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("TapZoomMultiplier")
    public void Wwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(v >= 1 && v <= 5) {
            ((DataCameraSetTapZoom)DataCameraSetTapZoom.getInstance().Kz(v).setReceiverId(this.dTr(), DataCameraSetTapZoom.class)).start(CallbackUtils.getSetterDJIDataCallback(dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_PARAM_ILLEGAL);
        }
    }

    public void Wwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction.6 implements DJIDataCallBack {
            final DJICameraGD600Abstraction lSQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction.6(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraGD600Abstraction.this = dJICameraGD600Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("TapZoomEnabled")
    public void Wwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        int v = (int)(((Integer)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.AY("TapZoomMultiplier"), Integer.valueOf(0x7FFFFFFF))));
        if(0x7FFFFFFF != v) {
            ((DataCameraSetTapZoom)DataCameraSetTapZoom.getInstance().rA(z).Kz(v).setReceiverId(this.dTr(), DataCameraSetTapZoom.class)).start(CallbackUtils.getSetterDJIDataCallback(dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        this.Lllll(new InnerCallback(z, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraGD600Abstraction lSQ;
            final InnerCallback val$callback;
            final boolean val$enabled;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
                if((object0 instanceof Integer)) {
                    DataCameraSetTapZoom dataCameraSetTapZoom0 = DataCameraSetTapZoom.getInstance().rA(this.val$enabled);
                    int v = DJICameraGD600Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lSQ);
                    DJIDataCallBack dJIDataCallBack0 = CallbackUtils.getSetterDJIDataCallback(this.val$callback);
                    ((DataCameraSetTapZoom)dataCameraSetTapZoom0.Kz(((Integer)object0).intValue()).setReceiverId(v, DataCameraSetTapZoom.class)).start(dJIDataCallBack0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIError.COMMON_SYSTEM_BUSY);
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int Wwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoAspectRatio settingsDefinitions$PhotoAspectRatio0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            if(settingsDefinitions$PhotoAspectRatio0 != PhotoAspectRatio.RATIO_16_9) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_UNSUPPORTED);
                return;
            }
            dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(PhotoAspectRatio.RATIO_16_9);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Aperture settingsDefinitions$Aperture0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraGD600Abstraction dJICameraGD600Abstraction0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        VideoResolution settingsDefinitions$VideoResolution0 = resolutionAndFrameRate0.getResolution();
        VideoFrameRate settingsDefinitions$VideoFrameRate0 = resolutionAndFrameRate0.getFrameRate();
        if(settingsDefinitions$VideoResolution0 != VideoResolution.RESOLUTION_1920x1080) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
            }
            return;
        }
        if(settingsDefinitions$VideoFrameRate0 != VideoFrameRate.FRAME_RATE_25_FPS && settingsDefinitions$VideoFrameRate0 != VideoFrameRate.FRAME_RATE_29_DOT_970_FPS) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_PARAM_ILLEGAL);
            }
            return;
        }
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(KeyHelper.getCameraKey(this.index, "ResolutionFrameRate"));
        if(dJISDKCacheParamValue0 != null && ((dJISDKCacheParamValue0.getData() instanceof ResolutionAndFrameRate))) {
            ResolutionAndFrameRate resolutionAndFrameRate1 = (ResolutionAndFrameRate)dJISDKCacheParamValue0.getData();
            if(resolutionAndFrameRate1.getFrameRate() == settingsDefinitions$VideoFrameRate0 && resolutionAndFrameRate1.getResolution() == settingsDefinitions$VideoResolution0) {
                CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, null);
                return;
            }
        }
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(resolutionAndFrameRate0, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AntiFlickerFrequency settingsDefinitions$AntiFlickerFrequency0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraColor settingsDefinitions$CameraColor0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ISO settingsDefinitions$ISO0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoFileFormat settingsDefinitions$VideoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
        Object object0 = CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getFlightControllerKey("control_gimbal_behavior"));
        if(object0 != null && object0 == ControlGimbalBehavior.BOTH_MOVE) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, settingsDefinitions$ShootPhotoMode0);
            return;
        }
        if(this.dTu()) {
            super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, settingsDefinitions$ShootPhotoMode0);
            return;
        }
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShootPhotoMode0)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        if(DataCameraGetPushStateInfo.getInstance().getIsStoring(this.getExpectedSenderIdByIndex())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.UNSUPPORTED_CMD_STATE);
            return;
        }
        if(!CameraUtils.isSDCardReady(this.index)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.SD_CARD_ERROR);
            return;
        }
        if((CameraUtils.isInActionMode(this.index)) && (CameraUtils.isPhotoActionExecutable(this.index))) {
            int v = 1;
            int v1 = 0;
            TYPE dataCameraSetPhoto$TYPE0 = TYPE.find(settingsDefinitions$ShootPhotoMode0.getInternalTypeValue());
            if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.BURST) {
                Object object1 = CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getCameraKey(this.index, "PhotoBurstCount"));
                if(object1 != null) {
                    v = ((PhotoBurstCount)object1).value();
                    DataSpecialControl.getInstance().setPhotoType(dataCameraSetPhoto$TYPE0, v, v1).start(20L);
                    CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, null);
                    return;
                }
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
                return;
            }
            if(settingsDefinitions$ShootPhotoMode0 == ShootPhotoMode.INTERVAL) {
                Object object2 = CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getCameraKey(this.index, "PhotoTimeIntervalSettings"));
                if(object2 != null) {
                    v1 = ((PhotoTimeIntervalSettings)object2).getTimeIntervalInSeconds();
                    v = 0xFF;
                    DataSpecialControl.getInstance().setPhotoType(dataCameraSetPhoto$TYPE0, v, v1).start(20L);
                    CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, null);
                    return;
                }
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
                return;
            }
            DataSpecialControl.getInstance().setPhotoType(dataCameraSetPhoto$TYPE0, v, v1).start(20L);
            CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, null);
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.UNSUPPORTED_CMD_STATE);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WhiteBalancePreset settingsDefinitions$WhiteBalancePreset0, int v) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean byF() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean cXP() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dSX() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dSY() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction
    public boolean dTb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction
    public boolean dTj() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction
    public boolean dTk() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTp() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void dej() {
        super.dej();
        if(DataCameraGetPushTapZoomStateInfo.getInstance().isGetted()) {
            DataCameraGetPushTapZoomStateInfo.getInstance().swapValidData(this.getExpectedSenderIdByIndex());
            this.onEvent3BackgroundThread(DataCameraGetPushTapZoomStateInfo.getInstance());
        }
        if(DataCameraGetPushShotParams.getInstance().isGetted()) {
            DataCameraGetPushShotParams.getInstance().swapValidData(this.getExpectedSenderIdByIndex());
            this.onEvent3BackgroundThread(DataCameraGetPushShotParams.getInstance());
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dj(int v, int v1) {
        return v1 == 0xFF ? this.Tn(v) : false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isAdjustableApertureSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction
    public boolean isMediaDownloadModeSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction
    public boolean isOpticalZoomSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction
    public boolean isPlaybackSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isTapZoomSupported() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushTapZoomStateInfo dataCameraGetPushTapZoomStateInfo0) {
    }

    public void onEvent3BackgroundThread(DataEyeGetPushStabilizationState dataEyeGetPushStabilizationState0) {
    }
}

