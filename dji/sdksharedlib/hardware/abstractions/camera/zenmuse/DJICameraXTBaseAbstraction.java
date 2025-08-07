package dji.sdksharedlib.hardware.abstractions.camera.zenmuse;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.RectF;
import dji.common.camera.CameraUtils.RecordVideoTimeoutLock;
import dji.common.camera.CameraUtils.ShootPhotoTimeoutLock;
import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.PhotoFileFormat;
import dji.common.camera.SettingsDefinitions.PhotoTimeIntervalSettings;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.camera.SettingsDefinitions.TemperatureUnit;
import dji.common.camera.SettingsDefinitions.ThermalCustomExternalSceneSettingsProfile;
import dji.common.camera.SettingsDefinitions.ThermalDigitalZoomFactor;
import dji.common.camera.SettingsDefinitions.ThermalFFCMode;
import dji.common.camera.SettingsDefinitions.ThermalGainMode;
import dji.common.camera.SettingsDefinitions.ThermalIsothermUnit;
import dji.common.camera.SettingsDefinitions.ThermalPalette;
import dji.common.camera.SettingsDefinitions.ThermalProfile.Builder;
import dji.common.camera.SettingsDefinitions.ThermalProfile;
import dji.common.camera.SettingsDefinitions.ThermalROI;
import dji.common.camera.SettingsDefinitions.ThermalScene;
import dji.common.camera.SettingsDefinitions.VideoStandard;
import dji.common.camera.TauVideoFormat;
import dji.common.camera.ThermalAreaTemperatureAggregations;
import dji.common.camera.ThermalMeasurementMode;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.util.CallbackUtils;
import dji.common.util.DJICameraEnumMappingUtil;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.CmdIdCamera.CmdIdType;
import dji.midware.data.model.P3.DataBaseCameraSetting;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.RecordType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetPushTauParam;
import dji.midware.data.model.P3.DataCameraGetStateInfo.PhotoState;
import dji.midware.data.model.P3.DataCameraSetFocusParam.ZoomMode;
import dji.midware.data.model.P3.DataCameraSetFocusParam;
import dji.midware.data.model.P3.DataCameraSetPhoto.TYPE;
import dji.midware.data.model.P3.DataCameraTauExterParamType.ExterParamType;
import dji.midware.data.model.P3.DataCameraTauExterParamType;
import dji.midware.data.model.P3.DataCameraTauParamBrightness;
import dji.midware.data.model.P3.DataCameraTauParamIsothermValue;
import dji.midware.data.model.P3.DataCameraTauParamROI.ROIType;
import dji.midware.data.model.P3.DataCameraTauParamROI;
import dji.midware.data.model.P3.DataCameraTauParamThermometricEnable.ThermometricType;
import dji.midware.data.model.P3.DataCameraTauParamer.ParamCmd;
import dji.midware.data.model.P3.DataSingleSendAppStateForStabilization.CameraState;
import dji.midware.data.model.P3.DataSpecialControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJICameraXTBaseAbstraction extends DJICameraAbstraction {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class InternalState extends Enum {
        public static final enum InternalState lUh;
        public static final enum InternalState lUi;
        private static final InternalState[] lUj;

        static {
        }

        private InternalState(String s, int v) {
        }

        public static InternalState valueOf(String s) {
        }

        public static InternalState[] values() {
        }
    }

    static class PhotoShootingState {
        private int index;
        private InternalState lUk;
        private boolean lUl;

        private PhotoShootingState() {
            this.lUl = false;
        }

        public static PhotoShootingState Tt(int v) {
        }

        static InternalState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoShootingState dJICameraXTBaseAbstraction$PhotoShootingState0) {
        }

        public void dUe() {
        }

        public void dUf() {
        }
    }

    static class VideoRecordingState {
        private int index;
        private InternalState lUk;
        private boolean lUl;

        private VideoRecordingState() {
            this.lUl = false;
            this.index = 0;
        }

        public static VideoRecordingState Tu(int v) {
        }

        static InternalState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoRecordingState dJICameraXTBaseAbstraction$VideoRecordingState0) {
        }

        public void dUe() {
            if(this.lUk == InternalState.lUh) {
                this.lUk = InternalState.lUi;
            }
        }

        public void dUf() {
            if(this.lUk == InternalState.lUi) {
                this.lUk = InternalState.lUh;
            }
        }
    }

    private float jqn;
    private static float lTN;
    private static int lTO;
    protected PhotoShootingState lTP;
    protected VideoRecordingState lTQ;
    private PhotoState lTR;
    private RecordType lTS;
    private static final int lTT;
    private static final int lTU;
    private static final int lTV;
    private static final int lTW;
    private static final int lTX;
    private static final int lTY;
    private static final int lTZ;
    private static final int lUa;
    private static final int lUb;
    private static final int lUc;

    static {
    }

    public void Ssssssss(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.5 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.5(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private PhotoTimeIntervalSettings Tq(int v) {
    }

    private CameraMode Tr(int v) {
    }

    private PhotoFileFormat Ts(int v) {
    }

    @Setter("ThermalIsothermMiddleValue")
    public void Www(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DataCameraGetPushTauParam.getInstance().getIsothermUnit(this.getExpectedSenderIdByIndex()) == 0 && (v < 0 || v > 100)) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            return;
        }
        if(DataCameraGetPushTauParam.getInstance().getIsothermUnit(this.getExpectedSenderIdByIndex()) == 1 && (v < -40 || v > 1000)) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            return;
        }
        if(v >= DataCameraGetPushTauParam.getInstance().getIsothermLower(this.getExpectedSenderIdByIndex()) && v <= DataCameraGetPushTauParam.getInstance().getIsothermUpper(this.getExpectedSenderIdByIndex())) {
            DataCameraTauParamIsothermValue dataCameraTauParamIsothermValue0 = new DataCameraTauParamIsothermValue();
            dataCameraTauParamIsothermValue0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamCmd.ISOTHERM_MIDDLE).Wwwwwwwwwwwwwwww(((short)v)).rH(false);
            dataCameraTauParamIsothermValue0.setReceiverId(this.dTr());
            dataCameraTauParamIsothermValue0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraXTBaseAbstraction lUd;
                final InnerCallback val$callback;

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
            });
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
    }

    @Setter("ThermalBrightness")
    public void Wwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DataCameraGetPushTauParam.getInstance().getAGC(this.getExpectedSenderIdByIndex()).value() != 5) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.UNSUPPORTED_CMD_STATE);
            return;
        }
        if(v >= 0 && v <= 0x3FFF) {
            DataCameraTauParamBrightness dataCameraTauParamBrightness0 = new DataCameraTauParamBrightness();
            dataCameraTauParamBrightness0.La(v).rH(false);
            dataCameraTauParamBrightness0.setReceiverId(this.dTr());
            dataCameraTauParamBrightness0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraXTBaseAbstraction lUd;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
    }

    public void Wwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.12 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.12(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
        }

    }

    public void Wwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.11 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.11(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraXTBaseAbstraction.this = dJICameraXTBaseAbstraction0;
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

    public void Wwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.10 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.10(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("ThermalContrast")
    public void Wwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(DataCameraGetPushTauParam.getInstance().getAGC(this.getExpectedSenderIdByIndex()).value() != 5) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.UNSUPPORTED_CMD_STATE);
            }
            return;
        }
        if(v >= 0 && v <= 0xFF) {
            DataBaseCameraSetting dataBaseCameraSetting0 = new DataBaseCameraSetting();
            dataBaseCameraSetting0.setReceiverId(this.dTr());
            dataBaseCameraSetting0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CmdIdType.SetContrast).Ja(v);
            dataBaseCameraSetting0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraXTBaseAbstraction lUd;
                final InnerCallback val$callback;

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
            return;
        }
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
        }
    }

    public void Wwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.14 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.14(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.17 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.17(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraXTBaseAbstraction.this = dJICameraXTBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                this.val$callback.onFails(dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                this.val$callback.onSuccess(null);
            }
        }

    }

    public void Wwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.37 extends Thread {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.37(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraXTBaseAbstraction.this = dJICameraXTBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super(s);
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.36 extends Thread {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.36(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override
            public void run() {
                try {
                    RecordVideoTimeoutLock.getInstance(DJICameraXTBaseAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwww(this.lUd)).reset();
                    DataSpecialControl.getInstance().setRecordType(true).start(20L);
                    RecordVideoTimeoutLock.getInstance(DJICameraXTBaseAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwww(this.lUd)).waitResult();
                    if(RecordVideoTimeoutLock.getInstance(DJICameraXTBaseAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwww(this.lUd)).getResult()) {
                        this.lUd.lTQ.dUe();
                        if(this.val$callback != null) {
                            this.val$callback.onSuccess(null);
                            return;
                        }
                    }
                    else if(this.val$callback != null) {
                        this.val$callback.onFails(DJICameraError.EXEC_TIMEOUT);
                        return;
                    }
                }
                catch(Exception exception0) {
                    exception0.printStackTrace();
                    return;
                }
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    @Action("StopShootPhoto")
    public void Wwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        Object object0 = CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(KeyHelper.getFlightControllerKey("control_gimbal_behavior"));
        if(object0 != null && object0 == ControlGimbalBehavior.BOTH_MOVE) {
            super.Wwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        DJIError dJIError0 = this.dTY();
        if(dJIError0 != null) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(dJIError0);
            }
            return;
        }
        if(this.dTu()) {
            super.Wwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0);
            return;
        }
        if(PhotoShootingState.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTP) == InternalState.lUh) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.UNSUPPORTED_CMD_STATE);
            }
            return;
        }
        new Thread("XTBaseAbs3", dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            {
                DJICameraXTBaseAbstraction.this = dJICameraXTBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super(s);
            }

            @Override
            public void run() {
            }
        }.start();
    }

    public void Wwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.21 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.21(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
        return dJICameraXTBaseAbstraction0.index;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.33 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.33(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.32 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.32(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.31 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.31(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraXTBaseAbstraction.this = dJICameraXTBaseAbstraction0;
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
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.30 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.30(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraXTBaseAbstraction.this = dJICameraXTBaseAbstraction0;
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

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.29 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.29(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.28 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.28(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {
        return ShootPhotoMode.SINGLE == settingsDefinitions$ShootPhotoMode0 || ShootPhotoMode.INTERVAL == settingsDefinitions$ShootPhotoMode0;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.27 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.27(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0) {
    }

    private ThermalProfile Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder settingsDefinitions$ThermalProfile$Builder0, int v, int v1, int v2) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0) {
        boolean z = DataCameraGetPushStateInfo.getInstance().getVerstion(this.getExpectedSenderIdByIndex()) >= 3;
        int v = DataCameraGetPushStateInfo.getInstance().getVerstion(this.getExpectedSenderIdByIndex()) < 4 ? 0 : 1;
        boolean z1 = DataCameraGetPushTauParam.getInstance().supportSpotThermometric(this.getExpectedSenderIdByIndex());
        int v1 = dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.39.lUg[settingsDefinitions$PhotoFileFormat0.ordinal()];
        if(v1 != 1) {
            switch(v1) {
                case 2: {
                    return true;
                }
                case 3: {
                    return z;
                }
                case 4: {
                    return v == 0 ? z1 : false;
                }
                default: {
                    if(v1 == 5) {
                        return v == 0 ? z1 : false;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.26 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.26(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointF pointF0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.22 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.22(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RectF rectF0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.24 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.24(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.1 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.1(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("PhotoFileFormat")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoFileFormat settingsDefinitions$PhotoFileFormat0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoFileFormat0)) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            }
            return;
        }
        int v = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoFileFormat0);
        DataBaseCameraSetting dataBaseCameraSetting0 = new DataBaseCameraSetting();
        dataBaseCameraSetting0.xK("ImageFormat");
        dataBaseCameraSetting0.Ja(v);
        dataBaseCameraSetting0.setReceiverId(this.dTr());
        dataBaseCameraSetting0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.4 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.4(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.38 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.38(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraXTBaseAbstraction.this = dJICameraXTBaseAbstraction0;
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TemperatureUnit settingsDefinitions$TemperatureUnit0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Setter("ThermalCustomExternalSceneSettingsProfile")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCustomExternalSceneSettingsProfile settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(this.cXO()) {
            if(settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0 != ThermalCustomExternalSceneSettingsProfile.UNKNOWN) {
                goto label_5;
            }
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
                return;
            label_5:
                DataCameraTauExterParamType dataCameraTauExterParamType0 = new DataCameraTauExterParamType();
                dataCameraTauExterParamType0.setReceiverId(this.dTr());
                dataCameraTauExterParamType0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ExterParamType.find(settingsDefinitions$ThermalCustomExternalSceneSettingsProfile0.value()));
                dataCameraTauExterParamType0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                    final DJICameraXTBaseAbstraction lUd;
                    final InnerCallback val$callback;

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                });
                return;
            }
        }
        else if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.COMMON_UNSUPPORTED);
        }
    }

    @Setter("ThermalDigitalZoomFactor")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalDigitalZoomFactor settingsDefinitions$ThermalDigitalZoomFactor0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(settingsDefinitions$ThermalDigitalZoomFactor0 == ThermalDigitalZoomFactor.UNKNOWN) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            }
            return;
        }
        if((this.dTh()) && settingsDefinitions$ThermalDigitalZoomFactor0 == ThermalDigitalZoomFactor.X_8) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
            }
            return;
        }
        int v = 4;
        switch(dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.39.jOV[settingsDefinitions$ThermalDigitalZoomFactor0.ordinal()]) {
            case 1: {
                v = 1;
                break;
            }
            case 2: {
                v = 2;
                break;
            }
            case 3: {
                break;
            }
            case 4: {
                v = 8;
                break;
            }
            default: {
                v = -1;
            }
        }
        if(v != -1) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, CameraState.ZOOM_IN);
            DataCameraSetFocusParam dataCameraSetFocusParam0 = DataCameraSetFocusParam.getInstance();
            dataCameraSetFocusParam0.ri(true).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomMode.POSITION).cV(((float)v));
            dataCameraSetFocusParam0.setReceiverId(this.dTr());
            dataCameraSetFocusParam0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraXTBaseAbstraction lUd;
                final InnerCallback val$callback;

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onFailure(Ccode ccode0) {
                }

                @Override  // dji.midware.interfaces.DJIDataCallBack
                public void onSuccess(Object object0) {
                }
            });
            return;
        }
        dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.INVALID_PARAMETERS);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalFFCMode settingsDefinitions$ThermalFFCMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.20 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.20(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalGainMode settingsDefinitions$ThermalGainMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.19 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.19(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraXTBaseAbstraction.this = dJICameraXTBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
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
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onSuccess(null);
                }
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.15 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.15(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalPalette settingsDefinitions$ThermalPalette0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.8 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.8(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraXTBaseAbstraction.this = dJICameraXTBaseAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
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

    @Setter("ThermalROI")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalROI settingsDefinitions$ThermalROI0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(settingsDefinitions$ThermalROI0 == ThermalROI.UNKNOWN) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.INVALID_PARAMETERS);
            return;
        }
        DataCameraTauParamROI dataCameraTauParamROI0 = new DataCameraTauParamROI();
        dataCameraTauParamROI0.setReceiverId(this.dTr());
        dataCameraTauParamROI0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ROIType.find(settingsDefinitions$ThermalROI0.getInnerValue())).rH(false);
        dataCameraTauParamROI0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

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
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalScene settingsDefinitions$ThermalScene0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.9 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.9(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VideoStandard settingsDefinitions$VideoStandard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.3 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.3(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode thermalMeasurementMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.23 implements DJIDataCallBack {
            final DJICameraXTBaseAbstraction lUd;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.23(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ShootPhotoMode settingsDefinitions$ShootPhotoMode0) {

        class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.34 extends Thread {
            final DJICameraXTBaseAbstraction lUd;
            final ShootPhotoMode lUe;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.34(DJICameraXTBaseAbstraction dJICameraXTBaseAbstraction0, String s, ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void Xxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Xxxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Xxxxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Xxxxxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Xxxxxxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean byF() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean cXN() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean cXO() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean cXP() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void dSh() {
    }

    private DJIError dTX() {
    }

    private DJIError dTY() {
    }

    private DJIError dTZ() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTp() {
    }

    private DJIError dUa() {
    }

    private DJIError dUb() {
    }

    protected void dUc() {
        if(PhotoShootingState.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTP) == InternalState.lUh && this.lTR == PhotoState.NO) {
            if(DataCameraGetPushStateInfo.getInstance().getIsTimePhotoing(this.getExpectedSenderIdByIndex())) {
                if(ShootPhotoTimeoutLock.getInstance(this.index).getThreadInitiatedState()) {
                    ShootPhotoTimeoutLock.getInstance(this.index).setResult(true);
                }
                else {
                    this.lTP.dUe();
                }
                this.lTR = PhotoState.OTHER;
            }
            else if(DataCameraGetPushStateInfo.getInstance().getPhotoState(this.getExpectedSenderIdByIndex()) == PhotoState.Single) {
                if(ShootPhotoTimeoutLock.getInstance(this.index).getThreadInitiatedState()) {
                    ShootPhotoTimeoutLock.getInstance(this.index).setResult(true);
                }
                else {
                    this.lTP.dUe();
                }
                this.lTR = PhotoState.Single;
            }
        }
        if(PhotoShootingState.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lTP) == InternalState.lUi && this.lTR != PhotoState.NO) {
            if(this.lTR != PhotoState.OTHER) {
                if(DataCameraGetPushStateInfo.getInstance().getPhotoState(this.getExpectedSenderIdByIndex()) != PhotoState.Single) {
                    if(ShootPhotoTimeoutLock.getInstance(this.index).getThreadInitiatedState()) {
                        ShootPhotoTimeoutLock.getInstance(this.index).setResult(true);
                    }
                    this.lTP.dUf();
                }
            }
            else if(!DataCameraGetPushStateInfo.getInstance().getIsTimePhotoing(this.getExpectedSenderIdByIndex())) {
                if(ShootPhotoTimeoutLock.getInstance(this.index).getThreadInitiatedState()) {
                    ShootPhotoTimeoutLock.getInstance(this.index).setResult(true);
                }
                this.lTP.dUf();
            }
        }
        if(!DataCameraGetPushStateInfo.getInstance().getIsTimePhotoing(this.getExpectedSenderIdByIndex())) {
            this.lTR = DataCameraGetPushStateInfo.getInstance().getPhotoState(this.getExpectedSenderIdByIndex());
            return;
        }
        this.lTR = PhotoState.OTHER;
    }

    protected void dUd() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void dej() {
    }

    private VideoStandard dk(int v, int v1) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isMediaDownloadModeSupported() {
    }

    private boolean isThermometricValid() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
        ShootPhotoMode settingsDefinitions$ShootPhotoMode0;
        if((dataCameraGetPushShotParams0.isGetted()) && (this.Gn(dataCameraGetPushShotParams0.getSenderId()))) {
            if(dataCameraGetPushShotParams0.getPhotoType() != TYPE.TIME) {
                settingsDefinitions$ShootPhotoMode0 = ShootPhotoMode.find(dataCameraGetPushShotParams0.getPhotoType());
            }
            else if(dataCameraGetPushShotParams0.getTimeParamsType() == dji.midware.data.model.P3.DataCameraSetTimeParams.TYPE.Timelapse.value()) {
                settingsDefinitions$ShootPhotoMode0 = ShootPhotoMode.TIME_LAPSE;
            }
            else {
                settingsDefinitions$ShootPhotoMode0 = ShootPhotoMode.INTERVAL;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ShootPhotoMode0, this.AY("ShootPhotoMode"));
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
        if(dataCameraGetPushTauParam0 != null && (this.Gn(dataCameraGetPushTauParam0.getSenderId()))) {
            if(dataCameraGetPushTauParam0.getThermometricType() == ThermometricType.SPOT) {
                this.jqn = dataCameraGetPushTauParam0.getThermometricTemp();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(this.jqn), this.AY("ThermalTemperatureData"));
            }
            PhotoFileFormat settingsDefinitions$PhotoFileFormat0 = this.Ts(dataCameraGetPushTauParam0.getImageFormat());
            VideoStandard settingsDefinitions$VideoStandard0 = this.dk(dataCameraGetPushTauParam0.getVideoFormat(), dataCameraGetPushTauParam0.getVideoFps());
            PhotoTimeIntervalSettings settingsDefinitions$PhotoTimeIntervalSettings0 = this.Tq(dataCameraGetPushTauParam0.getPhotoInterval());
            ThermalROI settingsDefinitions$ThermalROI0 = ThermalROI.innerFind(dataCameraGetPushTauParam0.getROIType().value());
            int v = dataCameraGetPushTauParam0.getLenFocusLength().value();
            int v1 = dataCameraGetPushTauParam0.getVideoResolution().value();
            int v2 = dataCameraGetPushTauParam0.getLenFps().value();
            ThermalProfile settingsDefinitions$ThermalProfile0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Builder(), v, v1, v2);
            int v3 = dataCameraGetPushTauParam0.getZoomScale();
            int v4 = dataCameraGetPushTauParam0.getIsothermLower();
            int v5 = dataCameraGetPushTauParam0.getIsothermMiddle();
            int v6 = dataCameraGetPushTauParam0.getIsothermUpper();
            ThermalIsothermUnit settingsDefinitions$ThermalIsothermUnit0 = ThermalIsothermUnit.find(dataCameraGetPushTauParam0.getIsothermUnit());
            boolean z = dataCameraGetPushTauParam0.isIsothermEnable();
            ThermalScene settingsDefinitions$ThermalScene0 = ThermalScene.innerFind(dataCameraGetPushTauParam0.getAGC().value());
            ThermalPalette settingsDefinitions$ThermalPalette0 = ThermalPalette.innerFind(dataCameraGetPushTauParam0.getDigitalFilter());
            ThermalGainMode settingsDefinitions$ThermalGainMode0 = ThermalGainMode.values()[dataCameraGetPushTauParam0.getGainMode().value()];
            int v7 = dataCameraGetPushTauParam0.getImageFormat();
            boolean z1 = dataCameraGetPushTauParam0.supportSpotThermometric();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalMeasurementMode.find(dataCameraGetPushTauParam0.getThermometricType().value()), "ThermalMeasurementMode");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new TauVideoFormat(dataCameraGetPushTauParam0.getVideoFormat(), dataCameraGetPushTauParam0.getVideoFps()), "ThermalVideoFormat");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraEnumMappingUtil.wrapResolutionAndFrameRate(dataCameraGetPushTauParam0.getVideoFormat(), dataCameraGetPushTauParam0.getVideoFps()), this.AY("ResolutionFrameRate"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z1), "supportSpotThermometric");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v7), "PhotoFormat");
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TemperatureUnit.find(dataCameraGetPushTauParam0.getTemperatureMode()), this.AY("temperatureUnitInSpot"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoFileFormat0, this.AY("PhotoFileFormat"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$VideoStandard0, this.AY("VideoStandard"));
            if(!(this instanceof DJICameraTauXT2Abstraction)) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$PhotoTimeIntervalSettings0, this.AY("PhotoTimeIntervalSettings"));
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalROI0, this.AY("ThermalROI"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalProfile0, this.AY("ThermalProfile"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.Tk(v3), this.AY("ThermalDigitalZoomFactor"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v4), this.AY("ThermalIsothermLowerValue"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v5), this.AY("ThermalIsothermMiddleValue"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(v6), this.AY("ThermalIsothermUpperValue"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalIsothermUnit0, this.AY("ThermalIsothermUnit"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), this.AY("ThermalIsothermEnabled"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalScene0, this.AY("ThermalScene"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalPalette0, this.AY("ThermalPalette"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$ThermalGainMode0, this.AY("ThermalGainMode"));
            if(this.cXN()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalFFCMode.find(dataCameraGetPushTauParam0.getFFCMode().value()), this.AY("ThermalFFCMode"));
            }
            if(this.cXO()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.cXO()), this.AY("ThermalIsOverallTemperatureMeterSupported"));
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PointF(dataCameraGetPushTauParam0.getThermometricXAxis(), dataCameraGetPushTauParam0.getThermometricYAxis()), this.AY("ThermalSpotMeteringTargetPoint"));
                float f = ((float)dataCameraGetPushTauParam0.getAreaThermometricLeft()) / DJICameraXTBaseAbstraction.lTN;
                float f1 = ((float)dataCameraGetPushTauParam0.getAreaThermometricRight()) / DJICameraXTBaseAbstraction.lTN;
                float f2 = ((float)dataCameraGetPushTauParam0.getAreaThermometricBottom()) / DJICameraXTBaseAbstraction.lTN;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new RectF(f, ((float)dataCameraGetPushTauParam0.getAreaThermometricTop()) / DJICameraXTBaseAbstraction.lTN, f1, f2), this.AY("ThermalMeteringArea"));
                float f3 = dataCameraGetPushTauParam0.getAreaThermometricAverage();
                float f4 = dataCameraGetPushTauParam0.getAreaThermometricMin();
                int v8 = dataCameraGetPushTauParam0.getAreaThermometricMinX();
                int v9 = dataCameraGetPushTauParam0.getAreaThermometricMinY();
                float f5 = dataCameraGetPushTauParam0.getAreaThermometricMax();
                int v10 = dataCameraGetPushTauParam0.getAreaThermometricMaxX();
                int v11 = dataCameraGetPushTauParam0.getAreaThermometricMaxY();
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalAreaTemperatureAggregations(f3, f4, new Point(v8, v9), f5, new Point(v10, v11)), this.AY("ThermalAreaTemperatureAggregations"));
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(ThermalCustomExternalSceneSettingsProfile.find(dataCameraGetPushTauParam0.getExterParamType().value()), "ThermalCustomExternalSceneSettingsProfile");
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)dataCameraGetPushTauParam0.getAtmosphereTemperature()) / 100.0f), "ThermalAtmosphericTemperature");
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)dataCameraGetPushTauParam0.getAtmosphereTransmission()) / 100.0f), "ThermalAtmosphericTransmissionCoefficient");
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)dataCameraGetPushTauParam0.getBackgroundTemperature()) / 100.0f), "ThermalBackgroundTemperature");
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)dataCameraGetPushTauParam0.getTargetEmissivity()) / 100.0f), "ThermalSceneEmissivity");
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)dataCameraGetPushTauParam0.getWindowReflection()) / 100.0f), "ThermalWindowReflection");
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)dataCameraGetPushTauParam0.getWindowReflectedTemperature()) / 100.0f), "ThermalWindowReflectedTemperature");
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)dataCameraGetPushTauParam0.getWindowTemperature()) / 100.0f), "ThermalWindowTemperature");
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Float.valueOf(((float)dataCameraGetPushTauParam0.getWindowTransmission()) / 100.0f), "ThermalWindowTransmissionCoefficient");
            }
        }
    }

    class dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraXTBaseAbstraction.39 {
        static final int[] jOV;
        static final int[] lUf;
        static final int[] lUg;

        static {
        }
    }

}

