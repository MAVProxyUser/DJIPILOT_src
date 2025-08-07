package dji.sdksharedlib.hardware.abstractions.battery;

import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSmartBatteryCollectParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class BatteryPM430Abstraction extends BatteryInspire2Abstraction {
    public void IIlll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryPM430Abstraction.2 implements DJIDataCallBack {
            final BatteryPM430Abstraction lQA;
            final DataSmartBatteryCollectParams lQB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryPM430Abstraction.2(BatteryPM430Abstraction batteryPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSmartBatteryCollectParams dataSmartBatteryCollectParams0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                byte[] arr_b = this.lQB.getRecData();
                CallbackUtils.onSuccess(this.val$callback, arr_b);
            }
        }

    }

    public void IIllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryPM430Abstraction.1 implements DJIDataCallBack {
            final BatteryPM430Abstraction lQA;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryPM430Abstraction.1(BatteryPM430Abstraction batteryPM430Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }
}

