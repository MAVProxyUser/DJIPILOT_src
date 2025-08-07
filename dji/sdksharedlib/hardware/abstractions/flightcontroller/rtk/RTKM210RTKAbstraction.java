package dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk;

import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class RTKM210RTKAbstraction extends RTKAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction
    public void Illlllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKM210RTKAbstraction.1 implements DJIDataCallBack {
            final RTKM210RTKAbstraction lYO;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKM210RTKAbstraction.1(RTKM210RTKAbstraction rTKM210RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void by(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKM210RTKAbstraction.2 implements DJIDataCallBack {
            final RTKM210RTKAbstraction lYO;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKM210RTKAbstraction.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                RTKM210RTKAbstraction.this = rTKM210RTKAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

