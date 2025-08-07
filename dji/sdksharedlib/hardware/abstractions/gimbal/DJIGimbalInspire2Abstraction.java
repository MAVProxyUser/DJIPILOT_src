package dji.sdksharedlib.hardware.abstractions.gimbal;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOnboardGetPushMixInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class DJIGimbalInspire2Abstraction extends DJIGimbalX3Abstraction {
    private static final String TAG;

    public void Illl(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalInspire2Abstraction.1 implements DJIDataCallBack {
            final DJIGimbalInspire2Abstraction lZY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalInspire2Abstraction.1(DJIGimbalInspire2Abstraction dJIGimbalInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAbstraction
    public void bQ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalInspire2Abstraction.2 implements DJIDataCallBack {
            final DJIGimbalInspire2Abstraction lZY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalInspire2Abstraction.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                DJIGimbalInspire2Abstraction.this = dJIGimbalInspire2Abstraction0;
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

    public void cw(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalInspire2Abstraction.3 implements DJIDataCallBack {
            final DJIGimbalInspire2Abstraction lZY;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalInspire2Abstraction.3(DJIGimbalInspire2Abstraction dJIGimbalInspire2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalX3Abstraction
    public void dVa() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalX3Abstraction
    public void deb() {
        super.deb();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.gimbal.DJIGimbalAircraftAbstraction
    public void dej() {
        super.dej();
        if(DataOnboardGetPushMixInfo.getInstance().isGetted()) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(DataOnboardGetPushMixInfo.getInstance().isSimultaneousControlGimbal()), "AttitudeSynchronizationEnabled");
        }
        else {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(false), "AttitudeSynchronizationEnabled");
        }
        DataOnboardGetPushMixInfo.getInstance().swapValidData(this.dTr());
        this.onEvent3BackgroundThread(DataOnboardGetPushMixInfo.getInstance());
    }

    public void onEvent3BackgroundThread(DataOnboardGetPushMixInfo dataOnboardGetPushMixInfo0) {
    }
}

