package dji.sdk.battery;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.sdksharedlib.listener.DJIActionCallback;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class Inspire2Battery extends M600Battery {
    @Override  // dji.sdk.battery.AircraftBattery
    public void getPairingState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.battery.Inspire2Battery.1 implements DJIGetCallback {
            final Inspire2Battery lDD;
            final CompletionCallbackWith val$callback;

            dji.sdk.battery.Inspire2Battery.1(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                Inspire2Battery.this = inspire2Battery0;
                this.val$callback = commonCallbacks$CompletionCallbackWith0;
                super();
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.battery.AircraftBattery
    public void pairBatteries(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.battery.Inspire2Battery.2 implements DJIActionCallback {
            final Inspire2Battery lDD;
            final CompletionCallback val$callback;

            dji.sdk.battery.Inspire2Battery.2(Inspire2Battery inspire2Battery0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIActionCallback
            public void onSuccess(Object object0) {
            }
        }

    }
}

