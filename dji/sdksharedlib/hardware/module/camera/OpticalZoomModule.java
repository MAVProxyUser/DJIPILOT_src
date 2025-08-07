package dji.sdksharedlib.hardware.module.camera;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo;
import dji.midware.data.model.P3.DataCameraGetPushShotParams;
import dji.midware.data.model.P3.DataSingleSendAppStateForStabilization.CameraState;
import dji.midware.data.model.P3.DataSingleSendAppStateForStabilization;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.configs.OpticalZoomConfig;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class OpticalZoomModule extends BaseCameraModule {
    private static final String TAG;
    private boolean mfE;

    static {
    }

    public OpticalZoomModule(OpticalZoomConfig opticalZoomConfig0) {
    }

    protected boolean To(int v) {
        int v1 = DataCameraGetPushShotInfo.getInstance().getMinFocusDistance(this.getExpectedSenderIdByIndex());
        int v2 = DataCameraGetPushShotInfo.getInstance().getMaxFocusDistance(this.getExpectedSenderIdByIndex());
        int v3 = DataCameraGetPushShotInfo.getInstance().getMinFocusDistanceStep(this.getExpectedSenderIdByIndex());
        if(v >= v1 && v <= v2) {
            return this.mfE ? true : v % v3 == 0;
        }
        return false;
    }

    public void Wwwwwwwwwwwwwwwwww(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.module.camera.OpticalZoomModule.1 implements DJIDataCallBack {
            final OpticalZoomModule mfS;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.module.camera.OpticalZoomModule.1(OpticalZoomModule opticalZoomModule0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        DJIEventBusUtil.register(this);
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, CameraState dataSingleSendAppStateForStabilization$CameraState0) {
        new DataSingleSendAppStateForStabilization().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataSingleSendAppStateForStabilization$CameraState0).start();
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushShotParams dataCameraGetPushShotParams0) {
    }
}

