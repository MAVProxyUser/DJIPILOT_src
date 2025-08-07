package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.common.error.DJIFlightControllerError;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.flightcontroller.OSDKEnabledState;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycGetPushMassCenterCaliStatus;
import dji.midware.data.model.P3.DataFlycGetPushSensorState;
import dji.midware.data.model.P3.DataFlycSetParams;
import dji.midware.data.model.P3.DataOnBoardSdkGetEnabledState;
import dji.midware.data.model.P3.DataOnBoardSdkGetPPSEnabledState;
import dji.midware.data.model.P3.DataOnBoardSdkGetVisionEnabledState;
import dji.midware.data.model.P3.DataOnBoardSdkSetVisionEnabledState;
import dji.midware.data.model.P3.DataOnboardGetPushDualGimbals;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.Action;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;

public class FlightControllerPM420Abstraction extends FlightControllerM200Abstraction {
    private static final String lWh;

    @Setter("EnableVison")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSDKEnabledState oSDKEnabledState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataOnBoardSdkSetVisionEnabledState dataOnBoardSdkSetVisionEnabledState0 = new DataOnBoardSdkSetVisionEnabledState();
        dataOnBoardSdkSetVisionEnabledState0.sT(oSDKEnabledState0.isPowerOn());
        dataOnBoardSdkSetVisionEnabledState0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPM420Abstraction flightControllerPM420Abstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPM420Abstraction flightControllerPM420Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSDKEnabledState oSDKEnabledState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPM420Abstraction flightControllerPM420Abstraction0, String s) {
        return flightControllerPM420Abstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPM420Abstraction flightControllerPM420Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlGimbalBehavior controlGimbalBehavior0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OSDKEnabledState oSDKEnabledState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void ac(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction.1 implements DJIDataCallBack {
            final FlightControllerPM420Abstraction lWi;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction.1(FlightControllerPM420Abstraction flightControllerPM420Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void ad(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction.2 implements DJIDataCallBack {
            final FlightControllerPM420Abstraction lWi;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction.2(FlightControllerPM420Abstraction flightControllerPM420Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, DJIFlightControllerError.getSetGravityCenterCalibrationErrorCode((ccode0 == null ? 0 : ccode0.relValue())));
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("EnableOsdk")
    public void ae(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataOnBoardSdkGetEnabledState dataOnBoardSdkGetEnabledState0 = DataOnBoardSdkGetEnabledState.getInstance();
        dataOnBoardSdkGetEnabledState0.start(new DJIDataCallBack(dataOnBoardSdkGetEnabledState0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerPM420Abstraction lWi;
            final DataOnBoardSdkGetEnabledState lWj;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void af(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction.4 implements DJIDataCallBack {
            final FlightControllerPM420Abstraction lWi;
            final DataOnBoardSdkGetPPSEnabledState lWk;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction.4(FlightControllerPM420Abstraction flightControllerPM420Abstraction0, DataOnBoardSdkGetPPSEnabledState dataOnBoardSdkGetPPSEnabledState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void ag(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction.5 implements DJIDataCallBack {
            final FlightControllerPM420Abstraction lWi;
            final DataOnBoardSdkGetVisionEnabledState lWl;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPM420Abstraction.5(FlightControllerPM420Abstraction flightControllerPM420Abstraction0, DataOnBoardSdkGetVisionEnabledState dataOnBoardSdkGetVisionEnabledState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Action("reset_gravity_center_calibration")
    public void ah(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataFlycSetParams().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("mass_center_calibrated_0", Integer.valueOf(0)).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerPM420Abstraction lWi;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Action("StartPropellerCalibration")
    public void ai(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        Number[] arr_number = new Number[2];
        Integer integer0 = (int)1;
        arr_number[0] = integer0;
        arr_number[1] = integer0;
        DataFlycSetParams dataFlycSetParams0 = new DataFlycSetParams();
        dataFlycSetParams0.Kkkkkkkkkkkk(new String[]{"imu_propeller_cali_0", "enable_0"});
        dataFlycSetParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_number);
        dataFlycSetParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerPM420Abstraction lWi;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                CallbackUtils.onSuccess(this.val$callback, null);
            }
        });
    }

    @Action("StopPropellerCalibration")
    public void aj(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlycSetParams dataFlycSetParams0 = new DataFlycSetParams();
        dataFlycSetParams0.Kkkkkkkkkkkk(new String[]{"imu_propeller_cali_0", "enable_0"});
        dataFlycSetParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Number[]{((int)2), ((int)0)});
        dataFlycSetParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerPM420Abstraction lWi;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean dUA() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction
    protected void dUg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction
    protected boolean dUh() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction
    protected RTKAbstraction dUi() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire1Abstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void destroy() {
        super.destroy();
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean isPropellerCalibrationSupported() {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushMassCenterCaliStatus dataFlycGetPushMassCenterCaliStatus0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushSensorState dataFlycGetPushSensorState0) {
    }

    public void onEvent3BackgroundThread(DataOnboardGetPushDualGimbals dataOnboardGetPushDualGimbals0) {
    }
}

