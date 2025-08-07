package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCommonGetDeviceSerialNumber.SerialNumberType;
import dji.midware.data.model.P3.DataCommonGetDeviceSerialNumber;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction;

public class FlightControllerWM230Abstraction extends FlightControllerFoldingDroneAbstraction {
    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    @Getter("SerialNumber")
    public void Illllllllllllllllllllll(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataCommonGetDeviceSerialNumber dataCommonGetDeviceSerialNumber0 = new DataCommonGetDeviceSerialNumber();
        dataCommonGetDeviceSerialNumber0.setSerialNumberType(SerialNumberType.ProductNum);
        dataCommonGetDeviceSerialNumber0.setReceiverId(3);
        dataCommonGetDeviceSerialNumber0.setDeviceType(DeviceType.DM368);
        dataCommonGetDeviceSerialNumber0.start(new DJIDataCallBack(dataCommonGetDeviceSerialNumber0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataCommonGetDeviceSerialNumber bIT;
            final FlightControllerWM230Abstraction lWL;
            final InnerCallback val$callback;

            {
                FlightControllerWM230Abstraction.this = flightControllerWM230Abstraction0;
                this.bIT = dataCommonGetDeviceSerialNumber0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerFoldingDroneAbstraction
    protected void dUg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerFoldingDroneAbstraction
    protected IntelligentFlightAssistantAbstraction ded() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void onEvent3BackgroundThread(DataOsdGetPushHome dataOsdGetPushHome0) {
    }
}

