package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.common.error.DJIError;
import dji.common.flightcontroller.IOMode;
import dji.common.flightcontroller.IOStateOnBoard;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycGetFChannelOutputValue;
import dji.midware.data.model.P3.DataFlycGetPushParamsByHash;
import dji.midware.data.model.P3.DataFlycSetFChannelInitialization;
import dji.midware.data.model.P3.DataFlycSetFChannelOutputValue;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction;
import dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback;

public class FlightControllerA3Abstraction extends FlightControllerAbstraction {
    private final String[] lUw;

    public FlightControllerA3Abstraction() {
        this.lUw = new String[]{"g_status.acc_gyro[0].state_0", "g_status.acc_gyro[1].state_0", "g_status.acc_gyro[2].state_0", "g_status.acc_gyro[0].cali_cnt_0", "g_status.acc_gyro[1].cali_cnt_0", "g_status.acc_gyro[2].cali_cnt_0", "g_status.acc_gyro[0].temp_ready_0", "g_status.acc_gyro[1].temp_ready_0", "g_status.acc_gyro[2].temp_ready_0"};
    }

    public void Wwwwwww(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.2 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerA3Abstraction lUx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.2(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerA3Abstraction.this = flightControllerA3Abstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Integer integer0, IOStateOnBoard iOStateOnBoard0) {
        DataFlycSetFChannelOutputValue dataFlycSetFChannelOutputValue0 = new DataFlycSetFChannelOutputValue();
        dataFlycSetFChannelOutputValue0.MG(integer0.intValue());
        if(iOStateOnBoard0.getIoMode() == IOMode.PWM) {
            dataFlycSetFChannelOutputValue0.MH(iOStateOnBoard0.getDutyRatioOfPWM());
        }
        else {
            dataFlycSetFChannelOutputValue0.MH(((int)iOStateOnBoard0.isInHighElectricLevel()));
        }
        dataFlycSetFChannelOutputValue0.start(CallbackUtils.getFChannelCallback(new -..Lambda.FlightControllerA3Abstraction.3jhR-dPxDn6v2qR6OWvtmOzaUXM(dataFlycSetFChannelOutputValue0), dJISDKCacheHWAbstraction$InnerCallback0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.1 implements DJIDataCallBack {
            final FlightControllerA3Abstraction lUx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.1(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                FlightControllerA3Abstraction.this = flightControllerA3Abstraction0;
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

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycSetFChannelInitialization dataFlycSetFChannelInitialization0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycSetFChannelOutputValue dataFlycSetFChannelOutputValue0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetFChannelOutputValue dataFlycGetFChannelOutputValue0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerA3Abstraction flightControllerA3Abstraction0, DataFlycGetFChannelOutputValue dataFlycGetFChannelOutputValue0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerA3Abstraction flightControllerA3Abstraction0, DataFlycGetPushParamsByHash dataFlycGetPushParamsByHash0) {
        flightControllerA3Abstraction0.super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataFlycGetPushParamsByHash0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStateOnBoard iOStateOnBoard0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushParamsByHash dataFlycGetPushParamsByHash0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.4 implements DJIDataCallBack {
            final FlightControllerA3Abstraction lUx;
            final DataFlycGetPushParamsByHash lUy;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.4(FlightControllerA3Abstraction flightControllerA3Abstraction0, DataFlycGetPushParamsByHash dataFlycGetPushParamsByHash0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, Integer integer0, IOStateOnBoard iOStateOnBoard0) {
    }

    public void Zzzzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.9 implements DJIDataCallBack {
            final FlightControllerA3Abstraction lUx;
            final DataFlycGetFChannelOutputValue lUz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.9(FlightControllerA3Abstraction flightControllerA3Abstraction0, DataFlycGetFChannelOutputValue dataFlycGetFChannelOutputValue0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Zzzzzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.8 implements DJIDataCallBack {
            final FlightControllerA3Abstraction lUx;
            final DataFlycGetFChannelOutputValue lUz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.8(FlightControllerA3Abstraction flightControllerA3Abstraction0, DataFlycGetFChannelOutputValue dataFlycGetFChannelOutputValue0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.7 implements DJIDataCallBack {
            final FlightControllerA3Abstraction lUx;
            final DataFlycGetFChannelOutputValue lUz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.7(FlightControllerA3Abstraction flightControllerA3Abstraction0, DataFlycGetFChannelOutputValue dataFlycGetFChannelOutputValue0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.6 implements DJIDataCallBack {
            final FlightControllerA3Abstraction lUx;
            final DataFlycGetFChannelOutputValue lUz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.6(FlightControllerA3Abstraction flightControllerA3Abstraction0, DataFlycGetFChannelOutputValue dataFlycGetFChannelOutputValue0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.5 implements DJIDataCallBack {
            final FlightControllerA3Abstraction lUx;
            final DataFlycGetFChannelOutputValue lUz;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.5(FlightControllerA3Abstraction flightControllerA3Abstraction0, DataFlycGetFChannelOutputValue dataFlycGetFChannelOutputValue0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Zzzzzzzzzzz(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.3 implements DJISDKCacheCommonMergeCallback {
            final FlightControllerA3Abstraction lUx;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerA3Abstraction.3(FlightControllerA3Abstraction flightControllerA3Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onFailure(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.extension.DJISDKCacheCommonMergeCallback
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected void dUg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean dUh() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected RTKAbstraction dUi() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean dec() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean isLandingGearMovable() {
    }

    public static int lambda$3jhR-dPxDn6v2qR6OWvtmOzaUXM(DataFlycSetFChannelOutputValue dataFlycSetFChannelOutputValue0) {
    }

    public static int lambda$eJSNqzhX-08HcYdzrlymPK8DN2I(DataFlycSetFChannelInitialization dataFlycSetFChannelInitialization0) {
    }
}

