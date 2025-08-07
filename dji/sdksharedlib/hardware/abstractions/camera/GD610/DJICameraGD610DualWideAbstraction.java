package dji.sdksharedlib.hardware.abstractions.camera.GD610;

import android.graphics.RectF;
import dji.common.camera.ZoomRelativeFov.Builder;
import dji.common.error.DJICameraError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetPushZoomRelativeFov;
import dji.midware.data.model.P3.DataCameraSetTimeParams.TYPE;
import dji.midware.data.model.P3.DataCameraSetTimeParams;
import dji.midware.data.model.P3.DataEyeSetPseudoCameraControl;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJICameraGD610DualWideAbstraction extends DJICameraBaseAbstraction {
    private DJIParamAccessListener lTe;

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void OO0000(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Ooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.5 implements DJIDataCallBack {
            final DataEyeSetPseudoCameraControl lRF;
            final DJICameraGD610DualWideAbstraction lTf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.5(DJICameraGD610DualWideAbstraction dJICameraGD610DualWideAbstraction0, DataEyeSetPseudoCameraControl dataEyeSetPseudoCameraControl0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Oooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Ooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(this.lRq == null) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.COMMON_EXECUTION_FAILED);
            return;
        }
        ((DataCameraSetTimeParams)new DataCameraSetTimeParams().setReceiverId(this.dTr(), DataCameraSetTimeParams.class)).KA(this.lRq.getInterval()).KB(this.lRq.getDuration()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE.Timelapse).start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0, DJICameraError.class));
    }

    private void Oooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.4 implements DJIDataCallBack {
            final DJICameraGD610DualWideAbstraction lTf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.4(DJICameraGD610DualWideAbstraction dJICameraGD610DualWideAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Ooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.3 implements InnerCallback {
            final DJICameraGD610DualWideAbstraction lTf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.3(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJICameraGD610DualWideAbstraction.this = dJICameraGD610DualWideAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Oooooooo(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.2 implements InnerCallback {
            final DJICameraGD610DualWideAbstraction lTf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.2(DJICameraGD610DualWideAbstraction dJICameraGD610DualWideAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraGD610DualWideAbstraction dJICameraGD610DualWideAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int dTw() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public int dTx() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void destroy() {
        super.destroy();
        DJIParamAccessListener dJIParamAccessListener0 = this.lTe;
        if(dJIParamAccessListener0 != null) {
            CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIParamAccessListener0);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dt(float f) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isFlatCameraModeSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isInternalStorageSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isMediaDownloadModeSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isTapZoomSupported() {
        return true;
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushZoomRelativeFov dataCameraGetPushZoomRelativeFov0) {
        if(dataCameraGetPushZoomRelativeFov0 != null && (dataCameraGetPushZoomRelativeFov0.isGetted())) {
            Builder zoomRelativeFov$Builder0 = new Builder();
            zoomRelativeFov$Builder0.setCurrentFovRectF(new RectF(dataCameraGetPushZoomRelativeFov0.getCurrentFovLeft(), dataCameraGetPushZoomRelativeFov0.getCurrentFovTop(), dataCameraGetPushZoomRelativeFov0.getCurrentFovRight(), dataCameraGetPushZoomRelativeFov0.getCurrentFovBottom()));
            zoomRelativeFov$Builder0.setTargetFovRectF(new RectF(dataCameraGetPushZoomRelativeFov0.getTargetFovLeft(), dataCameraGetPushZoomRelativeFov0.getTargetFovTop(), dataCameraGetPushZoomRelativeFov0.getTargetFovRight(), dataCameraGetPushZoomRelativeFov0.getTargetFovBottom()));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(zoomRelativeFov$Builder0.build(), this.AY("ZoomBoxRelative"));
        }
    }

    class dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.1 implements DJIParamAccessListener {
        final DJICameraGD610DualWideAbstraction lTf;

        dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.1(DJICameraGD610DualWideAbstraction dJICameraGD610DualWideAbstraction0) {
        }

        @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
        public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        }
    }


    class dji.sdksharedlib.hardware.abstractions.camera.GD610.DJICameraGD610DualWideAbstraction.6 {
        static final int[] $SwitchMap$dji$common$camera$SettingsDefinitions$FlatCameraMode;

        static {
        }
    }

}

