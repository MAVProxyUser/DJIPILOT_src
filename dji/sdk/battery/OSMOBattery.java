package dji.sdk.battery;

import dji.common.error.DJIBatteryError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;

public class OSMOBattery extends AircraftBattery {
    @Override  // dji.sdk.battery.AircraftBattery
    protected boolean dMY() {
        return true;
    }

    @Override  // dji.sdk.battery.AircraftBattery
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        if(commonCallbacks$CompletionCallbackWith0 != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIBatteryError.COMMON_UNSUPPORTED);
        }
    }

    @Override  // dji.sdk.battery.AircraftBattery
    public void getLatestWarningRecord(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.AircraftBattery
    public void getSelfDischargeInDays(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.AircraftBattery
    public void getWarningRecords(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.AircraftBattery
    public void setSelfDischargeInDays(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        if(commonCallbacks$CompletionCallback0 != null) {
            CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIBatteryError.COMMON_UNSUPPORTED);
        }
    }
}

