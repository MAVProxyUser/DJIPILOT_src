package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public final class -..Lambda.FlightControllerPM430Abstraction.F5k50uK4DtN5pIBJsaVUngE2K8A implements DJIParamAccessListener {
    private final FlightControllerPM430Abstraction f$0;

    public -..Lambda.FlightControllerPM430Abstraction.F5k50uK4DtN5pIBJsaVUngE2K8A(FlightControllerPM430Abstraction flightControllerPM430Abstraction0) {
        this.f$0 = flightControllerPM430Abstraction0;
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public final void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
        FlightControllerPM430Abstraction.lambda$F5k50uK4DtN5pIBJsaVUngE2K8A(this.f$0, dJISDKCacheKey0, dJISDKCacheParamValue0, dJISDKCacheParamValue1);
    }
}

