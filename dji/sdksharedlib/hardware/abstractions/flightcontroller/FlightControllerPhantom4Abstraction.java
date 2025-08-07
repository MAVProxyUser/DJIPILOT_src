package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.data.model.P3.DataFlycGetPushAvoidParam;
import dji.midware.data.model.P3.DataFlycGetPushParamsByHash;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlightControllerPhantom4Abstraction extends FlightControllerAbstraction {
    private final String[] lUw;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4Abstraction flightControllerPhantom4Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4Abstraction flightControllerPhantom4Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        flightControllerPhantom4Abstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4Abstraction flightControllerPhantom4Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4Abstraction flightControllerPhantom4Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4Abstraction flightControllerPhantom4Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        flightControllerPhantom4Abstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4Abstraction flightControllerPhantom4Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4Abstraction flightControllerPhantom4Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4Abstraction flightControllerPhantom4Abstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFlycGetPushParamsByHash dataFlycGetPushParamsByHash0) {
        if(DataOsdGetPushCommon.getInstance().groundOrSky() != 2) {
            new DataFlycGetParams().setInfos(this.lUw).start(new DJIDataCallBack() {
                final FlightControllerPhantom4Abstraction lWw;

                {
                    FlightControllerPhantom4Abstraction.this = flightControllerPhantom4Abstraction0;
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
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected void dUg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void deb() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected boolean dec() {
        return true;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected IntelligentFlightAssistantAbstraction ded() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushAvoidParam dataFlycGetPushAvoidParam0) {
        super.onEvent3BackgroundThread(dataFlycGetPushAvoidParam0);
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(dataFlycGetPushAvoidParam0.isAvoidOvershotAct()), this.AY("IsAvoidingActiveObstacleCollision"));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void sometimesNaive(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4Abstraction.1 implements DJIDataCallBack {
            final FlightControllerPhantom4Abstraction lWw;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4Abstraction.1(FlightControllerPhantom4Abstraction flightControllerPhantom4Abstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }
}

