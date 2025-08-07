package dji.sdksharedlib.hardware.abstractions.camera.zenmuse;

import dji.sdksharedlib.hardware.abstractions.camera.DJICameraBaseAbstraction;

public class DJICameraX3Abstraction extends DJICameraBaseAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public String getDisplayName() {
        return "Zenmuse X3";
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isMediaDownloadModeSupported() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.camera.DJICameraAbstraction
    public boolean isPlaybackSupported() {
    }
}

