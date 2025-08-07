package dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk;

import dji.common.flightcontroller.PositioningSolution;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.internal.rtk.RequestType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataRTKGetSecCode;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;

public class RTKWM247RTKAbstraction extends RTKPhantom4RTKAbstraction {
    private DeviceType jlp;
    private int receiverId;

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction
    protected PositioningSolution Tz(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private DataRTKGetSecCode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestType requestType0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKWM247RTKAbstraction.1 implements DJIDataCallBack {
            final ReferenceStationSource lYY;
            final RTKWM247RTKAbstraction lZi;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKWM247RTKAbstraction.1(RTKWM247RTKAbstraction rTKWM247RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ReferenceStationSource referenceStationSource0) {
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
    public void bB(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction
    public void bC(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction
    public void bD(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private DJIDataCallBack bG(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKWM247RTKAbstraction.2 implements DJIDataCallBack {
            final RTKWM247RTKAbstraction lZi;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKWM247RTKAbstraction.2(RTKWM247RTKAbstraction rTKWM247RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private String dfP() {
    }

    private String wD(String s) {
    }
}

