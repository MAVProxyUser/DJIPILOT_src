package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.common.error.DJIError;
import dji.common.flightcontroller.ControlGimbalBehavior;
import dji.common.flightcontroller.IOMode;
import dji.common.flightcontroller.IOStateOnBoard;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlyc2SetLimitLiftedGoHomeHeight;
import dji.midware.data.model.P3.DataOnBoardSdkGetIOState;
import dji.midware.data.model.P3.DataOnBoardSdkGetPowerState;
import dji.midware.data.model.P3.DataOnBoardSdkSetIOState.CtrlAction;
import dji.midware.data.model.P3.DataOnBoardSdkSetIOState.IOProperty;
import dji.midware.data.model.P3.DataOnBoardSdkSetIOState;
import dji.midware.data.model.P3.DataOnBoardSetMappedGimbal;
import dji.midware.data.model.P3.DataOnboardGetPushMixInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction;

public class FlightControllerM200Abstraction extends FlightControllerInspire2Abstraction {
    private static final int lWd;

    private void Kkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlyc2SetLimitLiftedGoHomeHeight dataFlyc2SetLimitLiftedGoHomeHeight0 = new DataFlyc2SetLimitLiftedGoHomeHeight();
        dataFlyc2SetLimitLiftedGoHomeHeight0.Mp(v);
        dataFlyc2SetLimitLiftedGoHomeHeight0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
    }

    private void Kkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        switch(v) {
            case 0: 
            case 1: {
                DataOnBoardSetMappedGimbal dataOnBoardSetMappedGimbal0 = new DataOnBoardSetMappedGimbal();
                dataOnBoardSetMappedGimbal0.Op(v);
                dataOnBoardSetMappedGimbal0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
                return;
            }
            default: {
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
                return;
            }
        }
    }

    public void Kkkkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Integer integer0, IOStateOnBoard iOStateOnBoard0) {
        DataOnBoardSdkSetIOState dataOnBoardSdkSetIOState0 = new DataOnBoardSdkSetIOState();
        dataOnBoardSdkSetIOState0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CtrlAction.SetParams);
        dataOnBoardSdkSetIOState0.Ol(integer0.intValue());
        if(iOStateOnBoard0.getIoMode() == IOMode.GPIO) {
            dataOnBoardSdkSetIOState0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOProperty.GPIO);
            dataOnBoardSdkSetIOState0.sQ(iOStateOnBoard0.isInHighElectricLevel());
            dataOnBoardSdkSetIOState0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        if(iOStateOnBoard0.getIoMode() == IOMode.PWM) {
            dataOnBoardSdkSetIOState0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOProperty.PWM);
            dataOnBoardSdkSetIOState0.Oo(iOStateOnBoard0.getDutyRatioOfPWM());
            dataOnBoardSdkSetIOState0.start(CallbackUtils.defaultCB(dJISDKCacheHWAbstraction$InnerCallback0));
            return;
        }
        CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataOnBoardSdkGetIOState dataOnBoardSdkGetIOState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerM200Abstraction flightControllerM200Abstraction0, DataOnBoardSdkGetIOState dataOnBoardSdkGetIOState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerM200Abstraction flightControllerM200Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlGimbalBehavior controlGimbalBehavior0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Integer integer0, IOStateOnBoard iOStateOnBoard0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Xx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.7 implements DJIDataCallBack {
            final FlightControllerM200Abstraction lWf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.7(FlightControllerM200Abstraction flightControllerM200Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            public void dUB() {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Zzzzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.6 implements DJIDataCallBack {
            final FlightControllerM200Abstraction lWf;
            final DataOnBoardSdkGetIOState lWg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.6(FlightControllerM200Abstraction flightControllerM200Abstraction0, DataOnBoardSdkGetIOState dataOnBoardSdkGetIOState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                CallbackUtils.onFailure(this.val$callback, ccode0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Zzzzzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.5 implements DJIDataCallBack {
            final FlightControllerM200Abstraction lWf;
            final DataOnBoardSdkGetIOState lWg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.5(FlightControllerM200Abstraction flightControllerM200Abstraction0, DataOnBoardSdkGetIOState dataOnBoardSdkGetIOState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Zzzzzzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.4 implements DJIDataCallBack {
            final FlightControllerM200Abstraction lWf;
            final DataOnBoardSdkGetIOState lWg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.4(DataOnBoardSdkGetIOState dataOnBoardSdkGetIOState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerM200Abstraction.this = flightControllerM200Abstraction0;
                this.lWg = dataOnBoardSdkGetIOState0;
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

    public void Zzzzzzzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.3 implements DJIDataCallBack {
            final FlightControllerM200Abstraction lWf;
            final DataOnBoardSdkGetIOState lWg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.3(DataOnBoardSdkGetIOState dataOnBoardSdkGetIOState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerM200Abstraction.this = flightControllerM200Abstraction0;
                this.lWg = dataOnBoardSdkGetIOState0;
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

    public void Zzzzzzzzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.2 implements DJIDataCallBack {
            final FlightControllerM200Abstraction lWf;
            final DataOnBoardSdkGetIOState lWg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.2(FlightControllerM200Abstraction flightControllerM200Abstraction0, DataOnBoardSdkGetIOState dataOnBoardSdkGetIOState0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void ab(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.1 implements DJIDataCallBack {
            final DataOnBoardSdkGetPowerState lWe;
            final FlightControllerM200Abstraction lWf;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerM200Abstraction.1(FlightControllerM200Abstraction flightControllerM200Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, DataOnBoardSdkGetPowerState dataOnBoardSdkGetPowerState0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire2Abstraction
    protected void dUg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean dUh() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected RTKAbstraction dUi() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerInspire1Abstraction
    protected boolean isLandingGearMovable() {
    }

    public void onEvent3BackgroundThread(DataOnboardGetPushMixInfo dataOnboardGetPushMixInfo0) {
    }
}

