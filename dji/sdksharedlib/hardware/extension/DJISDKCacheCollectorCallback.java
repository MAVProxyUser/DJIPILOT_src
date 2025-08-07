package dji.sdksharedlib.hardware.extension;

import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheKeyCharacteristics;

public class DJISDKCacheCollectorCallback {
    public DJISDKCacheKeyCharacteristics meV;
    public InnerCallback meW;

    public DJISDKCacheCollectorCallback(DJISDKCacheKeyCharacteristics dJISDKCacheKeyCharacteristics0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.meV = dJISDKCacheKeyCharacteristics0;
        this.meW = dJISDKCacheHWAbstraction$InnerCallback0;
    }
}

