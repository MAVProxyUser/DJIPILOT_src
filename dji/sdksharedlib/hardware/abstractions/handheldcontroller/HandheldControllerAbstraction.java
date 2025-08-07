package dji.sdksharedlib.hardware.abstractions.handheldcontroller;

import dji.common.error.DJIError;
import dji.common.handheld.PowerMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;

public class HandheldControllerAbstraction extends HandheldControllerBaseAbstraction {
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Getter("FullSerialNumberHash")
    public void Mmmmmmmmmm(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJISDKCacheHWAbstraction$InnerCallback0, 2);
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HandheldControllerAbstraction handheldControllerAbstraction0, String s, int v) {
        return handheldControllerAbstraction0.getHashSerialNum(s, v);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PowerMode powerMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.handheldcontroller.HandheldControllerAbstraction.1 implements DJIDataCallBack {
            final PowerMode maK;
            final HandheldControllerAbstraction maL;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.handheldcontroller.HandheldControllerAbstraction.1(HandheldControllerAbstraction handheldControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, PowerMode powerMode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {

        class dji.sdksharedlib.hardware.abstractions.handheldcontroller.HandheldControllerAbstraction.2 implements DJIDataCallBack {
            final HandheldControllerAbstraction maL;
            final InnerCallback val$callback;
            final int val$state;

            dji.sdksharedlib.hardware.abstractions.handheldcontroller.HandheldControllerAbstraction.2(HandheldControllerAbstraction handheldControllerAbstraction0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                InnerCallback dJISDKCacheHWAbstraction$InnerCallback0 = this.val$callback;
                if(dJISDKCacheHWAbstraction$InnerCallback0 != null) {
                    dJISDKCacheHWAbstraction$InnerCallback0.onFails(DJIError.getDJIError(ccode0));
                }
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

