package dji.sdksharedlib.hardware.module.camera;

import dji.common.camera.SettingsDefinitions.HybridZoomSpec;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo;
import dji.midware.data.model.P3.DataSingleSendAppStateForStabilization.CameraState;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.configs.OpticalZoomConfig;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class HybridZoomModule extends BaseCameraModule {
    private static final String TAG;
    private boolean mfE;

    static {
    }

    public HybridZoomModule(OpticalZoomConfig opticalZoomConfig0) {
    }

    protected boolean To(int v) {
    }

    public void Wwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.HybridZoomModule.1 implements DJIDataCallBack {
            final HybridZoomModule mfF;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.HybridZoomModule.1(HybridZoomModule hybridZoomModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CameraState dataSingleSendAppStateForStabilization$CameraState0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {
        if(dataCameraGetPushShotInfo0 != null && !dataCameraGetPushShotInfo0.isGetted() || !this.Gn(dataCameraGetPushShotInfo0.getSenderId())) {
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(dataCameraGetPushShotInfo0.getCurFocusDistance()), this.AY("HybridZoomFocalLength"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(new HybridZoomSpec(dataCameraGetPushShotInfo0.getMaxFocusDistance(this.getExpectedSenderIdByIndex()), dataCameraGetPushShotInfo0.getMinFocusDistance(this.getExpectedSenderIdByIndex()), dataCameraGetPushShotInfo0.getDigitalZoomStartFocusLength(this.getExpectedSenderIdByIndex()), dataCameraGetPushShotInfo0.getMinFocusDistanceStep(this.getExpectedSenderIdByIndex())), "HybridZoomSpec");
    }
}

