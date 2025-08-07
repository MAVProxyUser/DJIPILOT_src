package dji.sdk.battery;

import dji.common.battery.LowVoltageBehavior;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.util.Util;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.concurrent.CountDownLatch;

public class NonSmartA3Battery extends NonSmartBattery {
    private CountDownLatch kfe;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NonSmartA3Battery nonSmartA3Battery0) {
        nonSmartA3Battery0.dNk();
    }

    private void dNk() {

        class dji.sdk.battery.NonSmartA3Battery.1 implements DJIGetCallback {
            final NonSmartA3Battery lDI;

            dji.sdk.battery.NonSmartA3Battery.1(NonSmartA3Battery nonSmartA3Battery0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void getCellVoltages(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void getLatestWarningRecord(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void getLevel1CellVoltageBehavior(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void getLevel1CellVoltageThreshold(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void getLevel2CellVoltageBehavior(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void getLevel2CellVoltageThreshold(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void getSelfDischargeInDays(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void getWarningRecords(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void setLevel1CellVoltageBehavior(LowVoltageBehavior lowVoltageBehavior0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void setLevel1CellVoltageThreshold(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
        CacheHelper.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Level1CellVoltageThreshold", this.index, Integer.valueOf(v), Util.getDefaultSetCallback(commonCallbacks$CompletionCallback0));
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void setLevel2CellVoltageBehavior(LowVoltageBehavior lowVoltageBehavior0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void setLevel2CellVoltageThreshold(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void setNumberOfCells(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.battery.NonSmartA3Battery.2 implements DJISetCallback {
            final NonSmartA3Battery lDI;
            final CompletionCallback val$callback;

            dji.sdk.battery.NonSmartA3Battery.2(NonSmartA3Battery nonSmartA3Battery0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.battery.NonSmartBattery
    public void setSelfDischargeInDays(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }
}

