package dji.sdksharedlib.hardware.abstractions.camera;

import dji.common.camera.SettingsDefinitions.CameraMode;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.ShootPhotoMode;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.flightcontroller.flightassistant.NavigationMode;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraSetCameraTopMode.CameraTopMode;
import dji.midware.data.model.P3.DataCameraSetCameraTopMode;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl.PseudoCameraCmdResult;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public abstract class DJICameraTopModeAbstraction extends DJICameraBaseAbstraction {
    public static final int lSp;
    private InnerCallback lSq;
    private InnerCallback lSr;
    private Object lSs;
    private Runnable lSt;
    private DJIParamAccessListener listener;

    public DJICameraTopModeAbstraction() {
        this.lSs = new Object();
        this.listener = new -..Lambda.DJICameraTopModeAbstraction.J6AIr8b0TZx0E1d8MWb52y8P7JM(this);
        this.lSt = new Runnable() {
            final DJICameraTopModeAbstraction lSu;

            {
                DJICameraTopModeAbstraction.this = dJICameraTopModeAbstraction0;
                super();
            }

            @Override
            public void run() {
            }
        };
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void OO0000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void OO0000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    @Action("enterPlayback")
    public void OO00000000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwww(true, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    private void Ooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.6 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraTopModeAbstraction lSu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.6(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lRF.getPseudoCameraCmdResult() != PseudoCameraCmdResult.PSEUDO_CAMERA_ACK_SUCCESS) {
                    CallbackUtils.onFailure(this.val$callback, DJICameraError.COMMON_EXECUTION_FAILED);
                }
            }
        }

    }

    private void Oooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Ooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Oooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.5 implements DJIDataCallBack {
            final DJICameraTopModeAbstraction lSu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.5(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    private void Ooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.4 implements InnerCallback {
            final DJICameraTopModeAbstraction lSu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.4(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Oooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.3 implements InnerCallback {
            final DJICameraTopModeAbstraction lSu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.3(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0) {
        Object object0 = this.lSs;
        synchronized(object0) {
            if(this.lSq != null && CameraMode.PLAYBACK == settingsDefinitions$CameraMode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.lSq;
                this.lSq = null;
                this.handler.removeCallbacks(this.lSt);
                CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback0, null);
            }
            if(this.lSr != null && CameraMode.PLAYBACK != settingsDefinitions$CameraMode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback1 = this.lSr;
                this.lSr = null;
                this.handler.removeCallbacks(this.lSt);
                CallbackUtils.onSuccess(dJISDKCacheHWAbstraction$InnerCallback1, null);
            }
            return;
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCameraSetCameraTopMode dataCameraSetCameraTopMode0 = new DataCameraSetCameraTopMode();
        dataCameraSetCameraTopMode0.setReceiverId(this.dTr());
        dataCameraSetCameraTopMode0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraTopMode.find(v));
        dataCameraSetCameraTopMode0.start(CallbackUtils.getSetterDJIDataCallback(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJICameraTopModeAbstraction0.Oooooo(dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NavigationMode navigationMode0, FlatCameraMode settingsDefinitions$FlatCameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.2 implements DJIActionCallback {
            final DJICameraTopModeAbstraction lSu;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.2(DJICameraTopModeAbstraction dJICameraTopModeAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraMode[] arr_settingsDefinitions$FlatCameraMode, FlatCameraMode settingsDefinitions$FlatCameraMode0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraMode settingsDefinitions$CameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlatCameraMode settingsDefinitions$FlatCameraMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ShootPhotoMode settingsDefinitions$ShootPhotoMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean bdN();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean byF();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean cXN();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean cXO();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean cXP();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dSU();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dSV();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dSW();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dSX();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dSY();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dSZ();

    private void dTF() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTa();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTb();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTc();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    protected abstract boolean dTd();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTe();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTf();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public abstract boolean dTg();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTh();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTi();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTj();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTk();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTl();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTn();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTo();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean dTp();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void dej() {
        super.dej();
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.listener, false, new DJISDKCacheKey[]{KeyHelper.getCameraKey(this.index, "Mode")});
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void destroy() {
        this.handler.removeCallbacksAndMessages(null);
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.listener);
        super.destroy();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract String getDisplayName();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isAdjustableApertureSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isAdjustableFocalPointSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isEIModeSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected boolean isFlatCameraModeSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isInternalStorageSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isMechanicalShutterSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isMediaDownloadModeSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isNDFilterModeSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    protected abstract boolean isOpticalZoomSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    protected abstract boolean isPhotoQuickViewSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isPlaybackSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isSSDSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isTapZoomSupported();

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    protected abstract boolean isTimeLapseSupported();

    public void lambda$new$0$DJICameraTopModeAbstraction(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    class dji.sdksharedlib.hardware.abstractions.camera.DJICameraTopModeAbstraction.7 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode;

        static {
        }
    }

}

