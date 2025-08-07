package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.common.error.DJIError;
import dji.common.util.CallbackUtils;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.model.P3.DataFlycGetPushRTKLocationData;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.virtualfence.VirtualFenceAbstraction;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import dji.sdksharedlib.util.configuration.DJISDKCacheProductConfigManager;

public class FlightControllerWM245Abstraction extends FlightControllerWM240Abstraction {
    private static final String lWD;
    private static final String lWM;
    private static final String lWN;
    private static final int lWd;

    @Setter("CustomFunctionMode")
    public void Kkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DJISDKCacheProductConfigManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("CustomFunctionMode", Integer.valueOf(v), dJISDKCacheHWAbstraction$InnerCallback0);
    }

    private void Kkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer integer0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM245Abstraction.1 implements DJIDataCallBack {
            final FlightControllerWM245Abstraction lWO;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM245Abstraction.1(FlightControllerWM245Abstraction flightControllerWM245Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerWM245Abstraction flightControllerWM245Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        flightControllerWM245Abstraction0.super.Xx(dJISDKCacheHWAbstraction$InnerCallback0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheStoreLayer dJISDKCacheStoreLayer0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Xx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM245Abstraction.4 implements DJIDataCallBack {
            final FlightControllerWM245Abstraction lWO;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM245Abstraction.4(FlightControllerWM245Abstraction flightControllerWM245Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    @Getter("CustomFunctionMode")
    public void al(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DJISDKCacheProductConfigManager.getInstance().Wwwwwwwwww("CustomFunctionMode", new InnerCallback(dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerWM245Abstraction lWO;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
            }
        });
    }

    public void ay(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM245Abstraction.2 implements DJIDataCallBack {
            final FlightControllerWM245Abstraction lWO;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerWM245Abstraction.2(FlightControllerWM245Abstraction flightControllerWM245Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                Integer integer0 = DJIFlycParamInfoManager.read("limit_height_abs_without_gps_0").value.intValue();
                CallbackUtils.onSuccess(this.val$callback, integer0);
            }
        }

    }

    public void az(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean dUA() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected VirtualFenceAbstraction dUl() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean dUy() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean isVirtualFenceSupported() {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushRTKLocationData dataFlycGetPushRTKLocationData0) {
    }
}

