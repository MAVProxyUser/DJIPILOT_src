package dji.sdksharedlib.hardware.abstractions.gimbal;

import dji.common.gimbal.CapabilityKey;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class DJIGimbalPhantom4Abstraction extends DJIGimbalPhantom3Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalPhantom3Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalPhantom3Abstraction
    public void dVa() {
        super.dVa();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.ADJUST_YAW, Integer.valueOf(-15), Integer.valueOf(15));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CapabilityKey.PITCH_RANGE_EXTENSION, true);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalPhantom3Abstraction
    public void deb() {
    }
}

