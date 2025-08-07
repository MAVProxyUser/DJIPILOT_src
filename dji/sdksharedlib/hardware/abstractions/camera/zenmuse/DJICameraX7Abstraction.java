package dji.sdksharedlib.hardware.abstractions.camera.zenmuse;

import dji.common.camera.SettingsDefinitions.NDFilterMode;
import dji.midware.data.model.P3.DataCameraGetPushShotInfo;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJICameraX7Abstraction extends DJICameraInspire2RawAbstraction {
    private static final String TAG;

    public void Uu(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NDFilterMode settingsDefinitions$NDFilterMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Xxxxxxxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Xxxxxxxxxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean dTo() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction
    public boolean dTy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isMechanicalShutterSupported() {
        return ((Boolean)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.AY("isMechanicalShutterSupported"), Boolean.valueOf(false))).booleanValue();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isNDFilterModeSupported() {
        return ((Boolean)CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.AY("isNDFilterModeSupported"), Boolean.valueOf(false))).booleanValue();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.zenmuse.DJICameraInspire2RawAbstraction
    public void onEvent3BackgroundThread(DataCameraGetPushShotInfo dataCameraGetPushShotInfo0) {
    }
}

