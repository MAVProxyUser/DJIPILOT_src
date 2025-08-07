package dji.sdksharedlib.hardware.module.camera.push;

import dji.midware.data.model.P3.DataCameraGetPushTauParam;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class ThermalFFCPushModule extends BaseCameraModule {
    private static final String TAG;

    static {
        ThermalFFCPushModule.TAG = ThermalFFCPushModule.class.getSimpleName();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
        DJIEventBusUtil.fj(this);
        super.destroy();
    }

    public void onEvent3BackgroundThread(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
    }
}

