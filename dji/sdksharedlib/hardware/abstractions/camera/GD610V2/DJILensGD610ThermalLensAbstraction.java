package dji.sdksharedlib.hardware.abstractions.camera.GD610V2;

import dji.common.camera.SettingsDefinitions.LensType;
import dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction;

public class DJILensGD610ThermalLensAbstraction extends DJILensAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean cXN() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean cXO() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dRY() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public String dTG() {
        return "Zenmuse H20T Infrared Thermal Lens";
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public LensType dTH() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isTapZoomSupported() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJILensAbstraction
    public boolean isThermalLens() {
    }
}

