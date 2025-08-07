package dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.lens;

import dji.common.camera.SettingsDefinitions.LensType;
import dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction;
import dji.sdksharedlib.hardware.module.camera.MeteringTemperatureModule;
import dji.sdksharedlib.hardware.module.camera.PhotoSettingsModule;
import dji.sdksharedlib.hardware.module.camera.PhotoTimeIntervalModule;
import dji.sdksharedlib.hardware.module.camera.TapZoomModule;
import dji.sdksharedlib.hardware.module.camera.ThermalFFCModule;
import dji.sdksharedlib.hardware.module.camera.ThermalParamsSettingsModule;
import dji.sdksharedlib.hardware.module.camera.VideoSettingsModule;
import dji.sdksharedlib.hardware.module.camera.VisibleParamsSettingsModule;
import dji.sdksharedlib.hardware.module.camera.capability.ApertureRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.ExposureRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.LensParamsRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.PhotoParamsRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.ShutterSpeedRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.ThermalParamsRangeModule;
import dji.sdksharedlib.hardware.module.camera.capability.VideoParamsRangeModule;
import dji.sdksharedlib.hardware.module.camera.push.CommonParamsPushModule;
import dji.sdksharedlib.hardware.module.camera.push.MeteringTemperaturePushModule;
import dji.sdksharedlib.hardware.module.camera.push.ThermalFFCPushModule;
import dji.sdksharedlib.hardware.module.camera.push.ThermalGainModeTemperatureRangeModule;
import dji.sdksharedlib.hardware.module.camera.push.ThermalGlobalTemperaturePushModule;
import dji.sdksharedlib.hardware.module.camera.push.ThermalMeasuringStatusPushModule;
import dji.sdksharedlib.hardware.module.camera.push.ThermalParamsPushModule;
import dji.sdksharedlib.hardware.module.configs.TapZoomConfig.Builder;

public class DJILensWM247ThermalLensAbstraction extends DJILensAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean cXN() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean cXO() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dRY() {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new CommonParamsPushModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalParamsPushModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalFFCPushModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MeteringTemperaturePushModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new LensParamsRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PhotoParamsRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VideoParamsRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ExposureRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ApertureRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ShutterSpeedRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalParamsRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PhotoSettingsModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new PhotoTimeIntervalModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VideoSettingsModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new VisibleParamsSettingsModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalParamsSettingsModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalFFCModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new MeteringTemperatureModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalMeasuringStatusPushModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalGainModeTemperatureRangeModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new ThermalGlobalTemperaturePushModule());
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new TapZoomModule(new Builder().TM(1).TN(1).dXs()));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public void dSh() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public String dTG() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public LensType dTH() {
        return LensType.INFRARED_THERMAL;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isTapZoomSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isThermalLens() {
    }
}

