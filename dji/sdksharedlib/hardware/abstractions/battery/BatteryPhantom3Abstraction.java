package dji.sdksharedlib.hardware.abstractions.battery;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataCenterGetSelfDischarge;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class BatteryPhantom3Abstraction extends BatteryAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void Illlllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryPhantom3Abstraction.2 implements DJIDataCallBack {
            final DataCenterGetSelfDischarge lPX;
            final BatteryPhantom3Abstraction lQC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryPhantom3Abstraction.2(BatteryPhantom3Abstraction batteryPhantom3Abstraction0, DataCenterGetSelfDischarge dataCenterGetSelfDischarge0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryPhantom3Abstraction.1 implements DJIDataCallBack {
            final BatteryPhantom3Abstraction lQC;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryPhantom3Abstraction.1(BatteryPhantom3Abstraction batteryPhantom3Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

