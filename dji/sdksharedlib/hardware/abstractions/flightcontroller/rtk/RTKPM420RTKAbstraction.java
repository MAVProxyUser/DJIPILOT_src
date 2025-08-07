package dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataOsdGetPushSdrLteStatus;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class RTKPM420RTKAbstraction extends RTKPhantom4RTKAbstraction {
    public void bz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM420RTKAbstraction.1 implements DJIDataCallBack {
            final RTKPM420RTKAbstraction lYP;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM420RTKAbstraction.1(RTKPM420RTKAbstraction rTKPM420RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction
    public void dej() {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushSdrLteStatus dataOsdGetPushSdrLteStatus0) {
    }
}

