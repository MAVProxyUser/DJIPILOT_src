package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction;

public class FlightControllerWM240Abstraction extends FlightControllerWM230Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM230Abstraction
    protected void dUg() {
        super.dUg();
        this.lUV = 1;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.lUV), this.AY("CompassCount"));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM230Abstraction
    protected IntelligentFlightAssistantAbstraction ded() {
    }
}

