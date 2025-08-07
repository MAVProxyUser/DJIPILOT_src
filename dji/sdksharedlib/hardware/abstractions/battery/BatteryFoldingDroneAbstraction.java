package dji.sdksharedlib.hardware.abstractions.battery;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSmartBatteryGetPushCellVoltage;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class BatteryFoldingDroneAbstraction extends BatterySmartAbstraction {
    private static String TAG;

    static {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction
    public void Illllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryFoldingDroneAbstraction.1 implements DJIDataCallBack {
            final DataSmartBatteryGetPushCellVoltage lQp;
            final BatteryFoldingDroneAbstraction lQs;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryFoldingDroneAbstraction.1(DataSmartBatteryGetPushCellVoltage dataSmartBatteryGetPushCellVoltage0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                BatteryFoldingDroneAbstraction.this = batteryFoldingDroneAbstraction0;
                this.lQp = dataSmartBatteryGetPushCellVoltage0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }
}

