package dji.sdksharedlib.hardware.abstractions.battery;

import dji.common.error.DJIBatteryError;
import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataSmartBatteryGetSetSelfDischargeDays;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class BatteryWM245Abstraction extends BatteryWM240Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction
    public void Illlllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryWM245Abstraction.2 implements DJIDataCallBack {
            final DataSmartBatteryGetSetSelfDischargeDays lQL;
            final BatteryWM245Abstraction lQQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryWM245Abstraction.2(BatteryWM245Abstraction batteryWM245Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataSmartBatteryGetSetSelfDischargeDays dataSmartBatteryGetSetSelfDischargeDays0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIBatteryError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatterySmartAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryWM245Abstraction.1 implements DJIDataCallBack {
            final BatteryWM245Abstraction lQQ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryWM245Abstraction.1(BatteryWM245Abstraction batteryWM245Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIBatteryError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

