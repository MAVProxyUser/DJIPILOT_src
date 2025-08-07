package dji.sdksharedlib.hardware.module.camera;

import dji.midware.data.model.P3.DataCameraGetPushTauParam;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class SunburnDetectSwitchModule extends BaseCameraModule {
    public void O0000000(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
        super.dej();
        if(DataCameraGetPushTauParam.getInstance().isGetted()) {
            DataCameraGetPushTauParam.getInstance().swapValidData(this.getExpectedSenderIdByIndex());
            this.onEvent3BackgroundThread(DataCameraGetPushTauParam.getInstance());
        }
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushTauParam dataCameraGetPushTauParam0) {
    }
}

