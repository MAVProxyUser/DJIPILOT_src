package dji.sdksharedlib.hardware.abstractions.camera.zenmuse;

import android.os.Handler;
import dji.common.camera.ColorWaveformSettings.ColorWaveformDisplayMode;
import dji.common.camera.ColorWaveformSettings.ColorWaveformDisplayState;
import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.EIColor;
import dji.common.camera.SettingsDefinitions.ExposureSensitivityMode;
import dji.common.camera.SettingsDefinitions.NDFilterMode;
import dji.common.camera.SettingsDefinitions.PhotoBurstCount;
import dji.common.camera.SettingsDefinitions.SSDLegacyColor;
import dji.common.camera.SettingsDefinitions.SensorCleaningState;
import dji.common.error.DJICameraError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetCalibrationControl;
import dji.midware.data.model.P3.DataCameraGetCapabilityRange;
import dji.midware.data.model.P3.DataCameraGetPushRawNewParam;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraSetSSDRawVideoDigitalFilter;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.media.colors.ColorOscilloscopeDisplayView.OscilloscopeDisplayEvent;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class DJICameraInspire2Abstraction extends DJICameraX5BaseAbstraction {
    private static final String TAG;
    private int ejf;
    private static final int jOG;
    protected static final int lSS;
    protected SensorCleaningState lTv;
    protected ExposureSensitivityMode lTw;
    private long lastUpdateTime;

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Ssssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.2 implements DJIDataCallBack {
            final DJICameraInspire2Abstraction lTx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.2(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Uuuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.5 implements DJIDataCallBack {
            final DJICameraInspire2Abstraction lTx;
            final DataCameraGetCapabilityRange lTz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.5(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetCapabilityRange dataCameraGetCapabilityRange0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Uuuuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.4 implements DJIDataCallBack {
            final DJICameraInspire2Abstraction lTx;
            final DataCameraGetCapabilityRange lTz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.4(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetCapabilityRange dataCameraGetCapabilityRange0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("ColorWaveformDisplayMode")
    public void Uuuuuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Uuuuuuuuu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.6 implements DJIDataCallBack {
            final DataCameraGetCalibrationControl lTs;
            final DJICameraInspire2Abstraction lTx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.6(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataCameraGetCalibrationControl dataCameraGetCalibrationControl0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                Boolean boolean0 = Boolean.valueOf(this.lTs.isDeWarpCalibrationEnabled());
                CallbackUtils.onSuccess(this.val$callback, boolean0);
            }
        }

    }

    public void Wwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.1 implements DJIDataCallBack {
            final DJICameraInspire2Abstraction lTx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.1(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int Wwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
        if(CameraMode.MEDIA_DOWNLOAD == settingsDefinitions$CameraMode0) {
            return 2;
        }
        return CameraMode.BROADCAST == settingsDefinitions$CameraMode0 ? 8 : settingsDefinitions$CameraMode0.value();
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0) {
        dJICameraInspire2Abstraction0.dTL();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, Object object0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoBurstCount settingsDefinitions$PhotoBurstCount0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, int v) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0, Object object0, String s) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorWaveformDisplayMode colorWaveformSettings$ColorWaveformDisplayMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ColorWaveformDisplayState colorWaveformSettings$ColorWaveformDisplayState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EIColor settingsDefinitions$EIColor0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExposureSensitivityMode settingsDefinitions$ExposureSensitivityMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("SSDLegacyColor")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SSDLegacyColor settingsDefinitions$SSDLegacyColor0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.isSSDSupported()) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_UNSUPPORTED);
            }
            return;
        }
        if(settingsDefinitions$SSDLegacyColor0 == SSDLegacyColor.UNKNOWN) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_PARAM_ILLEGAL);
            }
            return;
        }
        DataCameraSetSSDRawVideoDigitalFilter dataCameraSetSSDRawVideoDigitalFilter0 = DataCameraSetSSDRawVideoDigitalFilter.getInstance();
        dataCameraSetSSDRawVideoDigitalFilter0.setReceiverId(this.dTr());
        dataCameraSetSSDRawVideoDigitalFilter0.Kt(settingsDefinitions$SSDLegacyColor0.value()).start(CallbackUtils.getSetterDJIDataCallback(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean byF() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean cXP() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void dSh() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dTC() {
    }

    private void dTL() {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.3 implements DJIDataCallBack {
            final DJICameraInspire2Abstraction lTx;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.3(DJICameraInspire2Abstraction dJICameraInspire2Abstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {

                class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.3.1 implements Runnable {
                    final dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.3 lTy;

                    dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.3.1(dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.3 dJICameraInspire2Abstraction$30) {
                    }

                    @Override
                    public void run() {
                    }
                }

            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                boolean z = ((DataCameraGetCapabilityRange)object0).isSupportMechShutter();
                boolean z1 = ((DataCameraGetCapabilityRange)object0).isSupportNDFilter();
                DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx, Boolean.valueOf(z), "isMechanicalShutterSupported");
                if(z) {
                    Boolean boolean0 = Boolean.valueOf(DataCameraGetPushShotParams.getInstance().isMechanicShutterEnable(DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx)));
                    DJISDKCacheKey dJISDKCacheKey0 = DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx, "MechanicalShutterEnabled");
                    this.lTx.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean0, dJISDKCacheKey0);
                }
                else {
                    DJISDKCacheKey dJISDKCacheKey1 = DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx, "MechanicalShutterEnabled");
                    DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx, Boolean.valueOf(false), dJISDKCacheKey1);
                }
                DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx, Boolean.valueOf(z1), "isNDFilterModeSupported");
                if(z1) {
                    NDFilterMode settingsDefinitions$NDFilterMode0 = NDFilterMode.find(DataCameraGetPushStateInfo.getInstance().getNDFilter(DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx)).getCMD());
                    DJISDKCacheKey dJISDKCacheKey2 = DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx, "NDFilterMode");
                    DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx, settingsDefinitions$NDFilterMode0, dJISDKCacheKey2);
                }
                else {
                    DJISDKCacheKey dJISDKCacheKey3 = DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx, "NDFilterMode");
                    DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx, NDFilterMode.UNKNOWN, dJISDKCacheKey3);
                }
                DJICameraInspire2Abstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTx, 0);
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTc() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTe() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTf() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTl() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTn() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTp() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void dTv() {
        super.dTv();
        this.handler.postDelayed(new Runnable() {
            final DJICameraInspire2Abstraction lTx;

            @Override
            public void run() {
            }
        }, 1000L);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dj(int v, int v1) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isEIModeSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isMediaDownloadModeSupported() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushRawNewParam dataCameraGetPushRawNewParam0) {
    }

    public void onEvent3BackgroundThread(OscilloscopeDisplayEvent colorOscilloscopeDisplayView$OscilloscopeDisplayEvent0) {
    }

    class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2Abstraction.8 {
        static final int[] lTA;

        static {
        }
    }

}

