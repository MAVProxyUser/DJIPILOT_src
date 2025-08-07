package dji.sdk.battery;

import dji.common.battery.BatteryState;
import dji.common.battery.LowVoltageBehavior;
import dji.common.battery.WarningRecord;
import dji.common.error.DJIError;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.listener.DJIGetCallback;
import dji.sdksharedlib.listener.DJISetCallback;
import dji.sdksharedlib.store.DJISDKCacheParamValue;

public class AircraftBattery extends Battery {
    private static final String TAG;

    private String Kkkkkkkkkk(int[] arr_v) {
    }

    protected boolean dMY() {
        return false;
    }

    @Override  // dji.sdk.battery.Battery
    public void destroy() {
    }

    @Override  // dji.sdk.battery.Battery
    public void getCellVoltages(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.battery.AircraftBattery.3 implements DJIGetCallback {
            final AircraftBattery lDk;
            final CompletionCallbackWith val$callback;

            dji.sdk.battery.AircraftBattery.3(AircraftBattery aircraftBattery0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.battery.Battery
    public void getFirmwareVersion(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getBatteryKey(this.index, "FirmwareVersion"), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final AircraftBattery lDk;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.battery.Battery
    public void getLEDsEnabled(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.battery.AircraftBattery.6 implements DJIGetCallback {
            final AircraftBattery lDk;
            final CompletionCallbackWith val$callback;

            dji.sdk.battery.AircraftBattery.6(AircraftBattery aircraftBattery0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.battery.Battery
    public void getLatestWarningRecord(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.battery.AircraftBattery.2 implements DJIGetCallback {
            final AircraftBattery lDk;
            final CompletionCallbackWith val$callback;

            dji.sdk.battery.AircraftBattery.2(AircraftBattery aircraftBattery0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
                CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.val$callback, ((WarningRecord)dJISDKCacheParamValue0.getData()));
            }
        }

    }

    @Override  // dji.sdk.battery.Battery
    public void getLevel1CellVoltageBehavior(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void getLevel1CellVoltageThreshold(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void getLevel2CellVoltageBehavior(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void getLevel2CellVoltageThreshold(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void getPairingState(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallbackWith0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.Battery
    public void getSelfDischargeInDays(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {

        class dji.sdk.battery.AircraftBattery.5 implements DJIGetCallback {
            final AircraftBattery lDk;
            final CompletionCallbackWith val$callback;

            dji.sdk.battery.AircraftBattery.5(AircraftBattery aircraftBattery0, CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        }

    }

    @Override  // dji.sdk.battery.Battery
    public void getSerialNumber(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getBatteryKey(this.index, "SerialNumber"), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final AircraftBattery lDk;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    @Override  // dji.sdk.battery.Battery
    public void getWarningRecords(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
        DJISDKCache.getInstance().getValue(KeyHelper.getBatteryKey(this.index, "HistoricalWarningRecords"), new DJIGetCallback(commonCallbacks$CompletionCallbackWith0) {
            final AircraftBattery lDk;
            final CompletionCallbackWith val$callback;

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJIGetCallback
            public void onSuccess(DJISDKCacheParamValue dJISDKCacheParamValue0) {
            }
        });
    }

    public void onEvent3BackgroundThread(BatteryState batteryState0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void pairBatteries(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void setLEDsEnabled(boolean z, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.battery.AircraftBattery.7 implements DJISetCallback {
            final AircraftBattery lDk;
            final CompletionCallback val$callback;

            dji.sdk.battery.AircraftBattery.7(AircraftBattery aircraftBattery0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }

    @Override  // dji.sdk.battery.Battery
    public void setLevel1CellVoltageBehavior(LowVoltageBehavior lowVoltageBehavior0, CompletionCallback commonCallbacks$CompletionCallback0) {
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, DJIError.COMMON_UNSUPPORTED);
    }

    @Override  // dji.sdk.battery.Battery
    public void setLevel1CellVoltageThreshold(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void setLevel2CellVoltageBehavior(LowVoltageBehavior lowVoltageBehavior0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void setLevel2CellVoltageThreshold(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void setNumberOfCells(int v, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    @Override  // dji.sdk.battery.Battery
    public void setSelfDischargeInDays(int v, CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.battery.AircraftBattery.4 implements DJISetCallback {
            final AircraftBattery lDk;
            final CompletionCallback val$callback;

            dji.sdk.battery.AircraftBattery.4(AircraftBattery aircraftBattery0, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.listener.DJISetCallback
            public void onSuccess() {
            }
        }

    }
}

