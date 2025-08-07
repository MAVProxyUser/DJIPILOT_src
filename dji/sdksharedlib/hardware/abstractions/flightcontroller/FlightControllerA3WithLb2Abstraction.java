package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.common.flightcontroller.ControlMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;

public class FlightControllerA3WithLb2Abstraction extends FlightControllerA3Abstraction {
    private static final String lUA;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlMode controlMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3WithLb2Abstraction.2 implements DJIDataCallBack {
            final FlightControllerA3WithLb2Abstraction lUB;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3WithLb2Abstraction.2(FlightControllerA3WithLb2Abstraction flightControllerA3WithLb2Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("ControlMode")
    public void Zzzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataFlycGetParams().setInfos(new String[]{"g_config.control.control_mode[0]_0"}).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerA3WithLb2Abstraction lUB;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction
    protected boolean dUh() {
    }
}

