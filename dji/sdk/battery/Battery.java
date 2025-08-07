package dji.sdk.battery;

import dji.common.battery.AggregationState.Callback;
import dji.common.battery.BatteryState.Builder;
import dji.common.battery.LowVoltageBehavior;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.sdk.base.BaseComponent;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public abstract class Battery extends BaseComponent {
    private static final String TAG;
    protected static Callback aggregationStateCallback;
    protected static BatteryAggregation batteryAggregation;
    protected int numberOfCells;
    protected Builder stateBuilder;
    protected dji.common.battery.BatteryState.Callback stateCallback;

    static {
    }

    @Override  // dji.sdk.base.BaseComponent
    public void destroy() {
    }

    public abstract void getCellVoltages(CompletionCallbackWith arg1);

    @Override  // dji.sdk.base.BaseComponent
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public abstract void getLEDsEnabled(CompletionCallbackWith arg1);

    public abstract void getLatestWarningRecord(CompletionCallbackWith arg1);

    public abstract void getLevel1CellVoltageBehavior(CompletionCallbackWith arg1);

    public abstract void getLevel1CellVoltageThreshold(CompletionCallbackWith arg1);

    public abstract void getLevel2CellVoltageBehavior(CompletionCallbackWith arg1);

    public abstract void getLevel2CellVoltageThreshold(CompletionCallbackWith arg1);

    public void getManufactureDate(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.battery.Battery.1 implements DJIGetCallback {
            final Battery lDl;
            final CompletionCallbackWith val$callback;

            dji.sdk.battery.Battery.1(Battery battery0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    public int getNumberOfCells() {
    }

    public abstract void getPairingState(CompletionCallbackWith arg1);

    public abstract void getSelfDischargeInDays(CompletionCallbackWith arg1);

    @Override  // dji.sdk.base.BaseComponent
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    public abstract void getWarningRecords(CompletionCallbackWith arg1);

    @Override  // dji.sdk.base.BaseComponent
    public boolean isConnected() {
    }

    public boolean isSmartBattery() {
    }

    public abstract void pairBatteries(CompletionCallback arg1);

    public static void setAggregationStateCallback(Callback aggregationState$Callback0) {
        Battery.aggregationStateCallback = aggregationState$Callback0;
        BatteryAggregation batteryAggregation0 = Battery.batteryAggregation;
        if(batteryAggregation0 == null) {
            return;
        }
        if(aggregationState$Callback0 != null) {
            batteryAggregation0.registerListener();
            return;
        }
        batteryAggregation0.unregisterListener();
    }

    public abstract void setLEDsEnabled(boolean arg1, CompletionCallback arg2);

    public abstract void setLevel1CellVoltageBehavior(LowVoltageBehavior arg1, CompletionCallback arg2);

    public abstract void setLevel1CellVoltageThreshold(int arg1, CompletionCallback arg2);

    public abstract void setLevel2CellVoltageBehavior(LowVoltageBehavior arg1, CompletionCallback arg2);

    public abstract void setLevel2CellVoltageThreshold(int arg1, CompletionCallback arg2);

    public abstract void setNumberOfCells(int arg1, CompletionCallback arg2);

    public abstract void setSelfDischargeInDays(int arg1, CompletionCallback arg2);

    public void setStateCallback(dji.common.battery.BatteryState.Callback batteryState$Callback0) {
    }
}

