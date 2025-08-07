package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantInspire2Abstraction;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;
import dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager;

public class FlightControllerInspire2Abstraction extends FlightControllerInspire1Abstraction {
    @Setter("QuickSpin")
    public void Kkkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DJISDKCacheProductConfigManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("QuickSpin", Integer.valueOf(((int)z)), new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerInspire2Abstraction lWc;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void N(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void aa(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire2Abstraction.2 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerInspire2Abstraction lWc;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire2Abstraction.2(FlightControllerInspire2Abstraction flightControllerInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected void dUg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire1Abstraction
    protected boolean dec() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected IntelligentFlightAssistantAbstraction ded() {
        return new IntelligentFlightAssistantInspire2Abstraction();
    }
}

