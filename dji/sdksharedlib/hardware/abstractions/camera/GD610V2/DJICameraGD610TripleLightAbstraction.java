package dji.sdksharedlib.hardware.abstractions.camera.GD610V2;

import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction;
import dji.sdksharedlib.hardware.module.camera.CameraStateModule;
import dji.sdksharedlib.hardware.module.camera.CustomFileNameModule;
import dji.sdksharedlib.hardware.module.camera.FlatModeModule;
import dji.sdksharedlib.hardware.module.camera.LEDSettingsModule;
import dji.sdksharedlib.hardware.module.camera.LaserMeasureModule;
import dji.sdksharedlib.hardware.module.camera.LaserServicelModule;
import dji.sdksharedlib.hardware.module.camera.LogExportModule;
import dji.sdksharedlib.hardware.module.camera.MediaFileModule;
import dji.sdksharedlib.hardware.module.camera.ShootRecordModule;
import dji.sdksharedlib.hardware.module.camera.SpecialPlaybackModule;
import dji.sdksharedlib.hardware.module.camera.StorageStateModule;
import dji.sdksharedlib.hardware.module.camera.StreamSourceModule;
import dji.sdksharedlib.hardware.module.camera.SuperResolutionModule;
import dji.sdksharedlib.hardware.module.camera.WatermarkSettingsModule;
import dji.sdksharedlib.hardware.module.camera.capability.CameraModeRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.FlatCameraModeRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.StreamSourceRangeModule;
import dji.sdksharedlib.hardware.module.camera.push.CameraStatePushModule;
import dji.sdksharedlib.hardware.module.configs.CameraStateConfig.Builder;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJICameraGD610TripleLightAbstraction extends DJIMultiLensCameraAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJILensGD610TripleZoomLensAbstraction(), "Lens", 0, dJISDKCacheStoreLayer0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJILensGD610TripleWideLensAbstraction(), "Lens", 1, dJISDKCacheStoreLayer0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new DJILensGD610ThermalLensAbstraction(), "Lens", 2, dJISDKCacheStoreLayer0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public boolean byF() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public boolean cXP() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public boolean dOQ() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public void dRY() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CameraStatePushModule());
        this.dTN();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CameraModeRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FlatCameraModeRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new StreamSourceRangeModule());
        this.dTO();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new StorageStateModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MediaFileModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FlatModeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new StreamSourceModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ShootRecordModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SpecialPlaybackModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LEDSettingsModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new SuperResolutionModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LaserMeasureModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LaserServicelModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LogExportModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new WatermarkSettingsModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CustomFileNameModule());
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public void dSh() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public boolean dTI() {
    }

    private void dTN() {
    }

    private void dTO() {
        Builder cameraStateConfig$Builder0 = new Builder();
        cameraStateConfig$Builder0.vZ(true);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CameraStateModule(cameraStateConfig$Builder0.dXi()));
    }

    private void dTP() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public void destroy() {
        synchronized(this) {
            super.destroy();
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public boolean isCaptureInVideoSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public boolean isFlatCameraModeSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public boolean isInternalStorageSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public boolean isMediaDownloadModeSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJIMultiLensCameraAbstraction
    public boolean isMultiVideoStreamSourceSupported() {
    }
}

