package dji.sdksharedlib.hardware.module.camera.push;

import dji.midware.data.model.P3.DataCameraGetPushTauParam;
import dji.midware.data.model.P3.DataCameraGetPushZoomRelativeFov;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class ZoomFovModule extends BaseCameraModule {
    private static final String TAG;

    static {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        DJIEventBusUtil.register(this);
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
        super.dej();
        if(DataCameraGetPushTauParam.getInstance().isGetted()) {
            DataCameraGetPushTauParam.getInstance().swapValidData(this.getExpectedSenderIdByIndex());
            this.onEvent3BackgroundThread(DataCameraGetPushZoomRelativeFov.getInstance());
        }
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushZoomRelativeFov dataCameraGetPushZoomRelativeFov0) {
    }
}

