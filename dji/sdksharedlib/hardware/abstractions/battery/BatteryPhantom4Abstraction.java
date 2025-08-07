package dji.sdksharedlib.hardware.abstractions.battery;

import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class BatteryPhantom4Abstraction extends BatteryAbstraction {
    private static final String TAG;

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    protected boolean Kkkkkkkkkkkkkkkkk(short v) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BatteryPhantom4Abstraction batteryPhantom4Abstraction0, String s, int v) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.battery.BatteryAbstraction
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {

        class dji.sdksharedlib.hardware.abstractions.battery.BatteryPhantom4Abstraction.1 implements DJIDataCallBack {
            final BatteryPhantom4Abstraction lQD;
            final InnerCallback val$callback;
            final int val$state;

            dji.sdksharedlib.hardware.abstractions.battery.BatteryPhantom4Abstraction.1(BatteryPhantom4Abstraction batteryPhantom4Abstraction0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.battery.BatteryPhantom4Abstraction.1.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.battery.BatteryPhantom4Abstraction.1 lQE;

                    dji.sdksharedlib.hardware.abstractions.battery.BatteryPhantom4Abstraction.1.1(dji.sdksharedlib.hardware.abstractions.battery.BatteryPhantom4Abstraction.1 batteryPhantom4Abstraction$10) {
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

    }
}

