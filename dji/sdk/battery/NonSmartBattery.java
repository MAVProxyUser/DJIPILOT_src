package dji.sdk.battery;

import dji.common.battery.LowVoltageBehavior;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.midware.data.model.P3.DataFlycGetPushSmartBattery;

public class NonSmartBattery extends Battery {
    @Override  // dji.sdk.battery.Battery
    public void destroy() {
    }

    @Override  // dji.sdk.battery.Battery
    public void getCellVoltages(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void getLEDsEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void getLatestWarningRecord(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void getLevel1CellVoltageBehavior(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.Battery
    public void getLevel1CellVoltageThreshold(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void getLevel2CellVoltageBehavior(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.Battery
    public void getLevel2CellVoltageThreshold(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.Battery
    public void getPairingState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.Battery
    public void getSelfDischargeInDays(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.Battery
    public void getWarningRecords(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {

        class dji.sdk.battery.NonSmartBattery.1 implements Runnable {
            final DataFlycGetPushSmartBattery lDJ;
            final NonSmartBattery lDK;

            dji.sdk.battery.NonSmartBattery.1(NonSmartBattery nonSmartBattery0, DataFlycGetPushSmartBattery dataFlycGetPushSmartBattery0) {
            }

            @Override
            public void run() {
            }
        }

    }

    @Override  // dji.sdk.battery.Battery
    public void pairBatteries(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void setLEDsEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void setLevel1CellVoltageBehavior(LowVoltageBehavior lowVoltageBehavior0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void setLevel1CellVoltageThreshold(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.Battery
    public void setLevel2CellVoltageBehavior(LowVoltageBehavior lowVoltageBehavior0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.Battery
    public void setLevel2CellVoltageThreshold(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void setNumberOfCells(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.Battery
    public void setSelfDischargeInDays(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

