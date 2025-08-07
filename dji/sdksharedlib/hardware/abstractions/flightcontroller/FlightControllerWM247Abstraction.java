package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.midware.component.DJIComponentManager.PlatformType;
import dji.midware.component.DJIComponentManager;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKWM247RTKAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class FlightControllerWM247Abstraction extends FlightControllerWM245Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM245Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheStoreLayer0);
        RTKAbstraction rTKAbstraction0 = this.dUi();
        if(rTKAbstraction0 != null) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rTKAbstraction0, "RTK", 0, dJISDKCacheStoreLayer0);
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM245Abstraction
    public void az(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM245Abstraction
    protected boolean dUA() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM240Abstraction
    protected void dUg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected RTKAbstraction dUi() {
        PlatformType dJIComponentManager$PlatformType0 = DJIComponentManager.getInstance().dmC();
        return PlatformType.WM247 == dJIComponentManager$PlatformType0 ? new RTKWM247RTKAbstraction() : null;
    }
}

