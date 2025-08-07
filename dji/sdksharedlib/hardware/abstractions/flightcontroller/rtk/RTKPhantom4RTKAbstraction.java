package dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk;

import android.text.TextUtils;
import android.util.Base64;
import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.flightcontroller.PositioningSolution;
import dji.common.flightcontroller.rtk.DataSource;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.common.model.LocationCoordinate2D;
import dji.common.util.CallbackUtils;
import dji.internal.rtk.NetworkRTKParam.Builder;
import dji.internal.rtk.NetworkRTKParam;
import dji.internal.rtk.RequestType;
import dji.internal.version.component.DJIVersionRtkBsComponent;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlycGetParams;
import dji.midware.data.model.P3.DataFlycGetPushRTKLocationData;
import dji.midware.data.model.P3.DataFlycSetParams;
import dji.midware.data.model.P3.DataRTKGetMultiParam.RtkGetParam;
import dji.midware.data.model.P3.DataRTKGetMultiParam;
import dji.midware.data.model.P3.DataRTKGetReferenceStationSource;
import dji.midware.data.model.P3.DataRTKGetSecCode.NetworkRtkCmdType;
import dji.midware.data.model.P3.DataRTKGetSecCode;
import dji.midware.data.model.P3.DataRTKSetMultiParam;
import dji.midware.interfaces.DJIDataCallBack;
import dji.nfz.AccManager;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.Setter;

public class RTKPhantom4RTKAbstraction extends RTKAbstraction {
    private final int lZa;
    private final int lZb;
    private final int lZc;
    private final int lZd;
    private final int lZe;
    private volatile boolean lZf;

    public RTKPhantom4RTKAbstraction() {
        this.lZa = 0;
        this.lZb = 16;
        this.lZc = 17;
        this.lZd = 49;
        this.lZe = 51;
        this.lZf = false;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction
    public void Illlllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlycSetParams dataFlycSetParams0 = new DataFlycSetParams();
        dataFlycSetParams0.Kkkkkkkkkkkk(new String[]{"g_config.miss_rtk.use_rtk_data_0"});
        dataFlycSetParams0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new Number[]{((int)z)});
        dataFlycSetParams0.start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            {
                RTKPhantom4RTKAbstraction.this = rTKPhantom4RTKAbstraction0;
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

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction
    protected PositioningSolution Tz(int v) {
        if(v >= 0 && v < 16) {
            return PositioningSolution.NONE;
        }
        if(v == 16) {
            return PositioningSolution.SINGLE_POINT;
        }
        if(17 <= v && v < 49) {
            return PositioningSolution.FLOAT;
        }
        return 49 > v || v >= 51 ? PositioningSolution.UNKNOWN : PositioningSolution.FIXED_POINT;
    }

    public void Wwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.17 implements DJIDataCallBack {
            final DataRTKSetMultiParam lPM;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.17(RTKPhantom4RTKAbstraction rTKPhantom4RTKAbstraction0, DataRTKSetMultiParam dataRTKSetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Setter("RtkCorsLoginAccount")
    public void Wwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataRTKSetMultiParam dataRTKSetMultiParam0 = new DataRTKSetMultiParam();
        dataRTKSetMultiParam0.yo(s).start(new DJIDataCallBack(dataRTKSetMultiParam0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataRTKSetMultiParam lPM;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.13 implements DJIDataCallBack {
            final DataRTKSetMultiParam lPM;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.13(RTKPhantom4RTKAbstraction rTKPhantom4RTKAbstraction0, DataRTKSetMultiParam dataRTKSetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.11 implements DJIDataCallBack {
            final DataRTKSetMultiParam lPM;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.11(RTKPhantom4RTKAbstraction rTKPhantom4RTKAbstraction0, DataRTKSetMultiParam dataRTKSetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.9 implements DJIDataCallBack {
            final DataRTKSetMultiParam lPM;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.9(RTKPhantom4RTKAbstraction rTKPhantom4RTKAbstraction0, DataRTKSetMultiParam dataRTKSetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.4 implements DJIDataCallBack {
            final ReferenceStationSource lYY;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.4(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, ReferenceStationSource referenceStationSource0) {
                RTKPhantom4RTKAbstraction.this = rTKPhantom4RTKAbstraction0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                this.lYY = referenceStationSource0;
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

    @Getter("NetworkRtkDeviceBinding")
    public void bB(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        if(TextUtils.isEmpty(AccManager.dKm())) {
            CallbackUtils.onFailure(dJISDKCacheHWAbstraction$InnerCallback0, DJIFlightControllerError.NOT_LOGGED_IN);
            return;
        }
        DataRTKGetSecCode dataRTKGetSecCode0 = new DataRTKGetSecCode();
        dataRTKGetSecCode0.setRequestCmdType(NetworkRtkCmdType.find(RequestType.DEVICE_BINDING.value())).setUserId(AccManager.dKm()).start(new DJIDataCallBack(dataRTKGetSecCode0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final RTKPhantom4RTKAbstraction lZg;
            final DataRTKGetSecCode lZh;
            final InnerCallback val$callback;

            {
                RTKPhantom4RTKAbstraction.this = rTKPhantom4RTKAbstraction0;
                this.lZh = dataRTKGetSecCode0;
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

    public void bC(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.6 implements DJIDataCallBack {
            final RTKPhantom4RTKAbstraction lZg;
            final DataRTKGetSecCode lZh;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.6(RTKPhantom4RTKAbstraction rTKPhantom4RTKAbstraction0, DataRTKGetSecCode dataRTKGetSecCode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lZh.isReturnSuccessfully()) {
                    String s = this.lZh.getEncSn();
                    int v = this.lZh.getEncVersion();
                    String s1 = new String(Base64.encode(this.lZh.getSecData(), 2)).replaceAll("\r|\n", "");
                    NetworkRTKParam networkRTKParam0 = new Builder().wt(s1).Hx(v).wu(s).dfC();
                    CallbackUtils.onSuccess(this.val$callback, networkRTKParam0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIFlightControllerError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    public void bD(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.7 implements DJIDataCallBack {
            final RTKPhantom4RTKAbstraction lZg;
            final DataRTKGetSecCode lZh;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.7(RTKPhantom4RTKAbstraction rTKPhantom4RTKAbstraction0, DataRTKGetSecCode dataRTKGetSecCode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bH(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.8 implements DJIDataCallBack {
            final DataRTKGetMultiParam lPO;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.8(RTKPhantom4RTKAbstraction rTKPhantom4RTKAbstraction0, DataRTKGetMultiParam dataRTKGetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("RtkDeviceName")
    public void bI(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataRTKGetMultiParam dataRTKGetMultiParam0 = new DataRTKGetMultiParam();
        dataRTKGetMultiParam0.setParamId(RtkGetParam.DEVICE_NAME).start(new DJIDataCallBack(dataRTKGetMultiParam0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataRTKGetMultiParam lPO;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void bJ(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.12 implements DJIDataCallBack {
            final DataRTKGetMultiParam lPO;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.12(RTKPhantom4RTKAbstraction rTKPhantom4RTKAbstraction0, DataRTKGetMultiParam dataRTKGetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("RtkWiFiPassword")
    public void bK(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataRTKGetMultiParam dataRTKGetMultiParam0 = new DataRTKGetMultiParam();
        dataRTKGetMultiParam0.setParamId(RtkGetParam.WIFI_PWD).start(new DJIDataCallBack(dataRTKGetMultiParam0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final DataRTKGetMultiParam lPO;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            {
                RTKPhantom4RTKAbstraction.this = rTKPhantom4RTKAbstraction0;
                this.lPO = dataRTKGetMultiParam0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void bL(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.16 implements DJIDataCallBack {
            final DataRTKGetMultiParam lPO;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.16(DataRTKGetMultiParam dataRTKGetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                RTKPhantom4RTKAbstraction.this = rTKPhantom4RTKAbstraction0;
                this.lPO = dataRTKGetMultiParam0;
                this.val$callback = dJISDKCacheHWAbstraction$InnerCallback0;
                super();
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(this.lPO.getResult() == 0) {
                    String s = this.lPO.getCorsLoginAccount();
                    CallbackUtils.onSuccess(this.val$callback, s);
                    return;
                }
                DJIError dJIError0 = DJIFlightControllerError.getSetBaseStationParameterErrorCode(this.lPO.getResult());
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }
        }

    }

    public void bM(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.18 implements DJIDataCallBack {
            final DataRTKGetMultiParam lPO;
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.18(RTKPhantom4RTKAbstraction rTKPhantom4RTKAbstraction0, DataRTKGetMultiParam dataRTKGetMultiParam0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("RTKEnabled")
    public void by(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataFlycGetParams().setInfos(new String[]{"g_config.miss_rtk.use_rtk_data_0"}).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0) {
            final RTKPhantom4RTKAbstraction lZg;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction
    protected dji.common.flightcontroller.RTKState.Builder dUV() {
        dji.common.flightcontroller.RTKState.Builder rTKState$Builder0 = super.dUV();
        DataFlycGetPushRTKLocationData dataFlycGetPushRTKLocationData0 = DataFlycGetPushRTKLocationData.getInstance();
        rTKState$Builder0.msFusionLocation(new LocationCoordinate2D(dataFlycGetPushRTKLocationData0.getLatitude(), dataFlycGetPushRTKLocationData0.getLongitude())).isRTKBeingUsed(DataFlycGetPushRTKLocationData.getInstance().isRTKHealthy()).msFusionAltitude(dataFlycGetPushRTKLocationData0.getHeight()).msFusionHeading(((float)dataFlycGetPushRTKLocationData0.getHeading()) * 0.1f).distanceToHomeDataSource(DataSource.find(dataFlycGetPushRTKLocationData0.getDistanceToHomeDataSource())).hasSetTakeOffAltitude(dataFlycGetPushRTKLocationData0.hasSetRTKTakeOffHeight()).homePointDataSource(DataSource.find(dataFlycGetPushRTKLocationData0.getHomePointDataSource())).homePointLocation(new LocationCoordinate2D(dataFlycGetPushRTKLocationData0.getHomePointLatitude(), dataFlycGetPushRTKLocationData0.getHomePointLongitude())).takeOffAltitude(dataFlycGetPushRTKLocationData0.getTakeOffAltitude()).distanceToHome(dataFlycGetPushRTKLocationData0.getAircraftDistanceToHome()).gpsCount(dataFlycGetPushRTKLocationData0.getGPSCount());
        return rTKState$Builder0;
    }

    private void dUZ() {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.3 implements DJIDataCallBack {
            final RTKPhantom4RTKAbstraction lZg;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction.3(RTKPhantom4RTKAbstraction rTKPhantom4RTKAbstraction0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            private void onFinish() {
                this.lZg.lZf = false;
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction
    public void dej() {
    }

    public void onEvent3BackgroundThread(DJIVersionRtkBsComponent dJIVersionRtkBsComponent0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction
    public void onEvent3BackgroundThread(DataFlycGetPushRTKLocationData dataFlycGetPushRTKLocationData0) {
    }

    public void onEvent3BackgroundThread(DataRTKGetReferenceStationSource dataRTKGetReferenceStationSource0) {
    }
}

