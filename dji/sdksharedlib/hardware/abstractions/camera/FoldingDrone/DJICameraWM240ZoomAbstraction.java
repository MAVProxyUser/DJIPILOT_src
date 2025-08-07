package dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone;

public class DJICameraWM240ZoomAbstraction extends DJICameraWM240HasselbladAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM240HasselbladAbstraction
    public boolean dTb() {
        return false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.FoldingDrone.DJICameraWM240HasselbladAbstraction
    public String getDisplayName() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isHybridZoomSupported() {
    }
}

