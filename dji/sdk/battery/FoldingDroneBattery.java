package dji.sdk.battery;

import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class FoldingDroneBattery extends M600Battery {
    private static String TAG;

    static {
    }

    public FoldingDroneBattery() {
        this.numberOfCells = 3;
        this.index = 0;
    }

    static String access$000() {
    }

    @Override  // dji.sdk.battery.AircraftBattery
    public void getCellVoltages(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.battery.FoldingDroneBattery.1 implements DJIGetCallback {
            final FoldingDroneBattery lDC;
            final CompletionCallbackWith val$callback;

            dji.sdk.battery.FoldingDroneBattery.1(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
                FoldingDroneBattery.this = foldingDroneBattery0;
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
}

