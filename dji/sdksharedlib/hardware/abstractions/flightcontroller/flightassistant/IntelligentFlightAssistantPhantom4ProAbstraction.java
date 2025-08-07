package dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant;

import dji.common.mission.activetrack.ActiveTrackMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class IntelligentFlightAssistantPhantom4ProAbstraction extends IntelligentFlightAssistant1860Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistant1860Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActiveTrackMode activeTrackMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPhantom4ProAbstraction.1 implements DJIDataCallBack {
            final IntelligentFlightAssistantPhantom4ProAbstraction lYg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantPhantom4ProAbstraction.1(IntelligentFlightAssistantPhantom4ProAbstraction intelligentFlightAssistantPhantom4ProAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

