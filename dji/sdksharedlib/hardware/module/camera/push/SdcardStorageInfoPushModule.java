package dji.sdksharedlib.hardware.module.camera.push;

import dji.common.camera.StorageState.Builder;
import dji.midware.data.model.P3.DataCameraGetPushStateInfo;
import dji.midware.data.model.P3.DataCameraGetStateInfo.SDCardState;
import dji.midware.data.model.P3.DataCameraSetStorageInfo.Storage;
import dji.midware.util.DJIEventBusUtil;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction;
import dji.sdksharedlib.hardware.module.camera.BaseCameraModule;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class SdcardStorageInfoPushModule extends BaseCameraModule {
    private static final String TAG;
    private Builder mgV;

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Builder storageState$Builder0, SDCardState dataCameraGetStateInfo$SDCardState0, Storage dataCameraSetStorageInfo$Storage0) {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheHWAbstraction dJISDKCacheHWAbstraction0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, v1, dJISDKCacheKey0, dJISDKCacheHWAbstraction0, dJISDKCacheHWAbstraction$OnValueChangeListener0);
        DJIEventBusUtil.register(this);
        this.mgV = new Builder();
    }

    @Override  // dji.sdksharedlib.hardware.module.BaseModule
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.module.camera.BaseCameraModule
    public void destroy() {
    }

    public void onEvent3BackgroundThread(DataCameraGetPushStateInfo dataCameraGetPushStateInfo0) {
    }
}

