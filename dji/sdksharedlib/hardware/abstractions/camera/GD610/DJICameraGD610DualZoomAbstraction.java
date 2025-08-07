package dji.sdksharedlib.hardware.abstractions.camera.GD610;

import dji.common.camera.ResolutionAndFrameRate;
import dji.common.camera.SettingsDefinitions.FlatCameraMode;
import dji.common.camera.SettingsDefinitions.VideoFov;
import dji.common.camera.SettingsDefinitions.VideoFrameRate;
import dji.common.camera.SettingsDefinitions.VideoResolution;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.common.util.DJICameraEnumMappingUtil;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataBaseCameraSetting;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo.CameraType;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetPushZoomRelativeFov;
import dji.midware.data.model.P3.DataCameraSetVideoFormat;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJICameraGD610DualZoomAbstraction extends DJICameraGD600Abstraction {
    public static final int CAPTURE;
    public static final int lTg;
    private DJIParamAccessListener listener;

    public DJICameraGD610DualZoomAbstraction() {
        this.listener = new DJIParamAccessListener() {
            final DJICameraGD610DualZoomAbstraction lTh;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
                if((CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheKey0, dJISDKCacheParamValue1)) && ("FlatCameraMode".equals(dJISDKCacheKey0.dXy()))) {
                    FlatCameraMode settingsDefinitions$FlatCameraMode0 = (FlatCameraMode)dJISDKCacheParamValue1.getData();
                }
            }
        };
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void OO0000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Ooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualZoomAbstraction.6 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraGD610DualZoomAbstraction lTh;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualZoomAbstraction.6(DJICameraGD610DualZoomAbstraction dJICameraGD610DualZoomAbstraction0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(DJICameraError.getDJIError(ccode0) == DJIError.COMMON_TIMEOUT) {
                    CallbackUtils.onSuccess(this.val$callback, null);
                    return;
                }
                DJIError dJIError0 = DJICameraError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Oooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Ooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Oooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataBaseCameraSetting dataBaseCameraSetting0 = new DataBaseCameraSetting();
        dataBaseCameraSetting0.setReceiverId(this.dTr());
        dataBaseCameraSetting0.xK("Photo");
        dataBaseCameraSetting0.Ja(1);
        dataBaseCameraSetting0.cv((this.dTr() == 0 ? 1500 : 500), 3);
        dataBaseCameraSetting0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraGD610DualZoomAbstraction lTh;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                if(DJICameraError.getDJIError(ccode0) == DJICameraError.COMMON_TIMEOUT) {
                    CallbackUtils.onSuccess(this.val$callback, null);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    private void Ooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Oooo(new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJICameraGD610DualZoomAbstraction lTh;
            final InnerCallback val$callback;

            {
                DJICameraGD610DualZoomAbstraction.this = dJICameraGD610DualZoomAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    private void Oooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualZoomAbstraction.3 implements InnerCallback {
            final DJICameraGD610DualZoomAbstraction lTh;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualZoomAbstraction.3(DJICameraGD610DualZoomAbstraction dJICameraGD610DualZoomAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean To(int v) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraGD610DualZoomAbstraction dJICameraGD610DualZoomAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        dJICameraGD610DualZoomAbstraction0.Oooooo(dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResolutionAndFrameRate resolutionAndFrameRate0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        VideoResolution settingsDefinitions$VideoResolution0 = resolutionAndFrameRate0.getResolution();
        VideoFrameRate settingsDefinitions$VideoFrameRate0 = resolutionAndFrameRate0.getFrameRate();
        VideoFov settingsDefinitions$VideoFov0 = resolutionAndFrameRate0.getFov();
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(settingsDefinitions$VideoResolution0, settingsDefinitions$VideoFrameRate0)) {
            if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_UNSUPPORTED);
            }
            return;
        }
        int v = DJICameraEnumMappingUtil.getResolutionProtocolValue(settingsDefinitions$VideoResolution0);
        int v1 = DJICameraEnumMappingUtil.getFrameRateProtocolValue(settingsDefinitions$VideoFrameRate0);
        int v2 = settingsDefinitions$VideoFov0 == null ? 0 : settingsDefinitions$VideoFov0.value();
        if(v != -1 && v1 != -1) {
            DataCameraSetVideoFormat dataCameraSetVideoFormat0 = new DataCameraSetVideoFormat();
            dataCameraSetVideoFormat0.setReceiverId(this.dTr());
            dataCameraSetVideoFormat0.dqR();
            dataCameraSetVideoFormat0.KG(v);
            dataCameraSetVideoFormat0.KH(v1);
            dataCameraSetVideoFormat0.KI(v2);
            dataCameraSetVideoFormat0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
                final DJICameraGD610DualZoomAbstraction lTh;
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
        if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
            dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJICameraError.COMMON_PARAM_ILLEGAL);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraType dataCameraGetPushStateInfo$CameraType0, int v) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int dTw() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int dTx() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isAFCSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraZ3Abstraction
    public boolean isAdjustableFocalPointSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isFlatCameraModeSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isInternalStorageSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.GD600.DJICameraGD600Abstraction
    public boolean isTapZoomSupported() {
        return true;
    }

    public void onEvent3BackgroundThread(DataCameraGetPushZoomRelativeFov dataCameraGetPushZoomRelativeFov0) {
    }

    class dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualZoomAbstraction.7 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode;

        static {
        }
    }

}

