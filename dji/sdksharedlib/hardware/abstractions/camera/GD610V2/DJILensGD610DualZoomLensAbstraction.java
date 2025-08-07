package dji.sdksharedlib.hardware.abstractions.camera.GD610V2;

import dji.common.camera.SettingsDefinitions.LensType;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction;
import dji.sdksharedlib.hardware.module.camera.ContinuousZoomModule;
import dji.sdksharedlib.hardware.module.camera.FocusModule;
import dji.sdksharedlib.hardware.module.camera.HybridZoomModule;
import dji.sdksharedlib.hardware.module.camera.IRFilterModule;
import dji.sdksharedlib.hardware.module.camera.MeteringLightModule;
import dji.sdksharedlib.hardware.module.camera.PhotoSettingsModule;
import dji.sdksharedlib.hardware.module.camera.PhotoTimeIntervalModule;
import dji.sdksharedlib.hardware.module.camera.TapZoomModule;
import dji.sdksharedlib.hardware.module.camera.VideoSettingsModule;
import dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule;
import dji.sdksharedlib.hardware.module.camera.capability.ApertureRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.ExposureRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.ISORangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.LensParamsRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.PhotoParamsRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.ShutterSpeedRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.VideoParamsRangeModule;
import dji.sdksharedlib.hardware.module.camera.push.CommonParamsPushModule;
import dji.sdksharedlib.hardware.module.camera.push.LaserMeasurePushModule;
import dji.sdksharedlib.hardware.module.camera.push.LaserServicePushModule;
import dji.sdksharedlib.hardware.module.camera.push.VisableParamsPushModule;
import dji.sdksharedlib.hardware.module.camera.push.ZoomFovModule;
import dji.sdksharedlib.hardware.module.configs.MeteringLightConfig.Builder;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJILensGD610DualZoomLensAbstraction extends DJILensAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dRY() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CommonParamsPushModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VisableParamsPushModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LaserMeasurePushModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LaserServicePushModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LensParamsRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PhotoParamsRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VideoParamsRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ExposureRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ApertureRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ShutterSpeedRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ISORangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PhotoSettingsModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PhotoTimeIntervalModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VideoSettingsModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VisibleParamsSettingsModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new IRFilterModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MeteringLightModule(new Builder().TK(15).TL(15).dXm()));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new TapZoomModule(new dji.sdksharedlib.hardware.module.configs.TapZoomConfig.Builder().TM(1).TN(1).dXs()));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ContinuousZoomModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new HybridZoomModule(new dji.sdksharedlib.hardware.module.configs.OpticalZoomConfig.Builder().wd(true).dXo()));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new FocusModule(new dji.sdksharedlib.hardware.module.configs.FocusConfig.Builder().wc(true).wb(true).wa(true).dXj()));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ZoomFovModule());
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public String dTG() {
        return "Zenmuse H20 Zoom Lens";
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public LensType dTH() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isAFCSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isAdjustableApertureSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isAdjustableFocalPointSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isDigitalZoomSupported() {
        return false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isHybridZoomSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isOpticalZoomSupported() {
        return false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isTapZoomSupported() {
    }
}

