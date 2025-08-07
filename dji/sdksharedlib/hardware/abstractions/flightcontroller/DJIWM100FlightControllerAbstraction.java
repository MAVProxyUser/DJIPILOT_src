package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.util.CallbackUtils;
import dji.log.DJILog;
import dji.logic.manager.DJIUSBWifiSwitchManager;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.manager.P3.DJIFlycParamInfoManager;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.data.model.P3.DataFlycSetParams;
import dji.midware.data.params.P3.ParamInfo;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.flightassistant.IntelligentFlightAssistantAbstraction;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack;

public class DJIWM100FlightControllerAbstraction extends FlightControllerFoldingDroneAbstraction {
    private static final int AIRPORT_WARNING_MAX_HEIGHT;
    private static final int lUm;
    private static final int lUn;
    private static final int lUo;
    private static final int lUp;
    private static final int lUq;

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    @Setter("GoHomeAltitude")
    public void Kkkkkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        boolean z = ((Boolean)CacheHelper.AG("NeedLimitFlightHeight")).booleanValue();
        DJILog.d("HeightLimit", "isNeedMaxFlightHeight" + z, new Object[0]);
        if(v > 120 && (z)) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIError.COMMON_PARAM_ILLEGAL);
            return;
        }
        if(v < 20) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.GO_HOME_ALTITUDE_TOO_LOW);
            return;
        }
        if(DJIUSBWifiSwitchManager.getInstance().Kkkkkkkkkkkkkkk(null)) {
            if(v > 500) {
                CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.GO_HOME_ALTITUDE_TOO_HIGH);
                return;
            }
        }
        else if(v > 50) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.GO_HOME_ALTITUDE_TOO_HIGH);
            return;
        }
        ParamInfo paramInfo0 = DJIFlycParamInfoManager.read("g_config.go_home.fixed_go_home_altitude_0");
        this.Xxxx(new InnerCallback(v, dJISDKCacheHWAbstraction$InnerCallback0, new String[]{"g_config.go_home.fixed_go_home_altitude_0"}, paramInfo0) {
            final DJIWM100FlightControllerAbstraction lUr;
            final int lUs;
            final String[] lUt;
            final ParamInfo lUu;
            final InnerCallback val$callback;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.DJIWM100FlightControllerAbstraction.3.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.DJIWM100FlightControllerAbstraction.3 lUv;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.DJIWM100FlightControllerAbstraction.3.1(dji.sdksharedlib.hardware.abstractions.flightcontroller.DJIWM100FlightControllerAbstraction.3 dJIWM100FlightControllerAbstraction$30) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                        if(this.lUv.lUu.isCorrect(Integer.valueOf(this.lUv.lUs))) {
                            new DataFlycSetParams().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lUv.lUu.name, Integer.valueOf(this.lUv.lUs)).start(CallbackUtils.defaultCB(this.lUv.val$callback, DJIFlightControllerError.class));
                            return;
                        }
                        CallbackUtils.onFailure(this.lUv.val$callback, DJIFlightControllerError.INVALID_PARAMETER);
                    }
                }

            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(int v, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Xx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.DJIWM100FlightControllerAbstraction.4 implements ParamInfoCallBack {
            final DJIWM100FlightControllerAbstraction lUr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.DJIWM100FlightControllerAbstraction.4(DJIWM100FlightControllerAbstraction dJIWM100FlightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ParamInfo paramInfo0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.merge.ParamInfoCallBack
            public void onFailure(Ccode ccode0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Xxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.DJIWM100FlightControllerAbstraction.2 implements DJIDataCallBack {
            final DJIWM100FlightControllerAbstraction lUr;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.DJIWM100FlightControllerAbstraction.2(DJIWM100FlightControllerAbstraction dJIWM100FlightControllerAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
    @Getter("MaxFlightHeight")
    public void Xxxx(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataFlycGetParams().setInfos(new String[]{"g_config.flying_limit.max_height_0"}).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final DJIWM100FlightControllerAbstraction lUr;
            final InnerCallback val$callback;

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
        super.dUg();
        this.lUU = 1;
        this.lUV = 1;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.lUU), this.AY("ImuCount"));
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf(this.lUV), this.AY("CompassCount"));
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerFoldingDroneAbstraction
    protected IntelligentFlightAssistantAbstraction ded() {
    }
}

