package dji.sdksharedlib.hardware.abstractions.gimbal;

import dji.common.gimbal.Axis;
import dji.common.gimbal.ResetDirection;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJIGimbalWM247Abstraction extends DJIGimbalWM230Abstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Axis axis0, ResetDirection resetDirection0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalWM247Abstraction.1 implements DJIDataCallBack {
            final DJIGimbalWM247Abstraction mag;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalWM247Abstraction.1(DJIGimbalWM247Abstraction dJIGimbalWM247Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalWM230Abstraction
    public void dVa() {
    }
}

