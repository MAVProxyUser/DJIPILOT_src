package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.flightcontroller.UrgentStopMotorMode;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction;

public class FlightControllerFoldingDroneAbstraction extends FlightControllerPhantom4Abstraction {
    private static final String TAG;

    public void Kkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerFoldingDroneAbstraction.1 implements DJIDataCallBack {
            final FlightControllerFoldingDroneAbstraction lVZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerFoldingDroneAbstraction.1(FlightControllerFoldingDroneAbstraction flightControllerFoldingDroneAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UrgentStopMotorMode urgentStopMotorMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4Abstraction
    protected void dUg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4Abstraction
    public void deb() {
        super.deb();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4Abstraction
    protected IntelligentFlightAssistantAbstraction ded() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void k(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerFoldingDroneAbstraction.2 implements DJIDataCallBack {
            final int lVM;
            final FlightControllerFoldingDroneAbstraction lVZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerFoldingDroneAbstraction.2(FlightControllerFoldingDroneAbstraction flightControllerFoldingDroneAbstraction0, int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                int v = DJIFlycParamInfoManager.read("RC_STOP_MOTOR_TYPE_0").value.intValue();
                if(this.lVM >= 16 && this.lVM < 21) {
                    if(1 == v) {
                        CallbackUtils.onSuccess(this.val$callback, UrgentStopMotorMode.IN_OUT_ALWAYS);
                        return;
                    }
                    if(2 == v) {
                        CallbackUtils.onSuccess(this.val$callback, UrgentStopMotorMode.IN_OUT_WHEN_BREAKDOWN);
                        return;
                    }
                    CallbackUtils.onFailure(this.val$callback, DJIError.COMMON_UNKNOWN);
                    return;
                }
                if(this.lVM >= 21) {
                    if(6 == v) {
                        CallbackUtils.onSuccess(this.val$callback, UrgentStopMotorMode.IN_OUT_WHEN_BREAKDOWN);
                        return;
                    }
                    if(2 == v) {
                        CallbackUtils.onSuccess(this.val$callback, UrgentStopMotorMode.IN_OUT_ALWAYS);
                        return;
                    }
                    CallbackUtils.onFailure(this.val$callback, DJIError.COMMON_UNKNOWN);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIError.COMMAND_NOT_SUPPORTED_BY_FIRMWARE);
            }
        }

    }
}

