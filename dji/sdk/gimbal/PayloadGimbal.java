package dji.sdk.gimbal;

import dji.common.util.CallbackUtils;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.sdksharedlib.extension.CacheHelper;

public class PayloadGimbal extends Inspire2Gimbal {
    @Override  // dji.sdk.gimbal.AircraftGimbal
    public boolean isConnected() {
    }

    @Override  // dji.sdk.gimbal.AircraftGimbal
    public void startCalibration(CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.index, "StartCalibration", CallbackUtils.getActionCallback(commonCallbacks$CompletionCallback0), new Object[0]);
    }
}

