package dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.flightcontroller.HeadingSolution;
import dji.common.flightcontroller.PositioningSolution;
import dji.common.flightcontroller.RTKState.Builder;
import dji.common.flightcontroller.RTKState;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataCenterRTKPushBaseStationStatus;
import dji.midware.data.model.P3.DataCenterRTKPushStatus;
import dji.midware.data.model.P3.DataCommonGetVersion;
import dji.midware.data.model.P3.DataFlycGetPushRTKLocationData;
import dji.midware.data.model.P3.DataGpsActiveStatus;
import dji.midware.data.model.common.DataCommonActiveGetVer;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.keycatalog.RTKKeys;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.Locale;

public class RTKAbstraction extends DJISubComponentHWAbstraction {
    private static final String TAG;
    private Handler.Callback callback;
    private Handler handler;
    private static final int lYA;
    private final int lYB;
    private final int lYC;
    private final int lYD;
    private final int lYE;
    private final int lYF;
    private volatile int lYG;
    private boolean lYH;
    private long lYI;
    private static final int lYJ;
    private static final int lYy;
    private static final int lYz;

    static {
    }

    public void Illlllllllllll(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction.2 implements DJIDataCallBack {
            final RTKAbstraction lYK;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction.2(RTKAbstraction rTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    protected HeadingSolution TA(int v) {
    }

    protected DJIError TB(int v) {
    }

    protected PositioningSolution Tz(int v) {
        if(v >= 0 && v <= 15) {
            return PositioningSolution.NONE;
        }
        if(v == 16) {
            return PositioningSolution.SINGLE_POINT;
        }
        if(17 <= v && v <= 49) {
            return PositioningSolution.FLOAT;
        }
        return v == 50 ? PositioningSolution.FIXED_POINT : PositioningSolution.UNKNOWN;
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKAbstraction rTKAbstraction0) {
        return rTKAbstraction0.handler;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKAbstraction rTKAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKAbstraction rTKAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKAbstraction rTKAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        rTKAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKAbstraction rTKAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKAbstraction rTKAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKAbstraction rTKAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKAbstraction rTKAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKAbstraction rTKAbstraction0, boolean z) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCenterRTKPushBaseStationStatus dataCenterRTKPushBaseStationStatus0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataCenterRTKPushStatus dataCenterRTKPushStatus0) {
        if(!this.lYH) {
            this.lYH = true;
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(this.lYH), this.AY("IsRTKConnected"));
            if(this.handler.hasMessages(1)) {
                this.handler.removeMessages(1);
            }
            this.handler.sendEmptyMessageDelayed(1, 1000L);
            this.cQH();
        }
        this.lYG = 3;
        if(this.callback != null) {
            boolean z = Math.abs(this.lYI - System.currentTimeMillis()) >= 2000L ? false : DataFlycGetPushRTKLocationData.getInstance().isRTKHealthy();
            RTKState rTKState0 = this.dUV().isRTKBeingUsed(z).build();
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rTKState0, this.AY("RTKState"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean.valueOf(z), this.AY("IsRTKFusionDataUsable"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rTKState0.getPositioningSolution(), this.AY("RTKStatus"));
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rTKState0.getHeadingSolution(), this.AY("RTKDirectEnabled"));
        }
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISubComponentHWAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private void cQH() {
        DataCommonGetVersion dataCommonGetVersion0 = new DataCommonGetVersion();
        dataCommonGetVersion0.setDeviceType(DeviceType.GPS);
        dataCommonGetVersion0.setDeviceModel(1);
        dataCommonGetVersion0.start(new DJIDataCallBack(dataCommonGetVersion0) {
            final RTKAbstraction lYK;
            final DataCommonGetVersion lYN;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                this.lYK.log("tryGetRtkBsInfo failed: " + DJIError.getDJIError(ccode0));
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                String s = this.lYN.getHardwareVer().toLowerCase(Locale.ENGLISH);
                this.lYK.log("tryGetRtkBsInfo bs info " + s);
                if(!TextUtils.isEmpty(s)) {
                    this.lYK.dUW();
                }
            }
        }, 2000, 2);
    }

    protected Builder dUV() {
    }

    private void dUW() {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction.3 implements DJIDataCallBack {
            final DataCommonActiveGetVer bGV;
            final RTKAbstraction lYK;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction.3(RTKAbstraction rTKAbstraction0, DataCommonActiveGetVer dataCommonActiveGetVer0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction.3.1 implements DJIDataCallBack {
                    final DataGpsActiveStatus lYL;
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction.3 lYM;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction.3.1(dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction.3 rTKAbstraction$30, DataGpsActiveStatus dataGpsActiveStatus0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                        this.lYM.lYK.log("getRtkActivateStatus failed: " + DJIError.getDJIError(ccode0));
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void deb() {
        Class class0 = this.getClass();
        this.Wwwwwwwwwwwwwwwwwwwwww(RTKKeys.class, class0);
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction
    public void destroy() {
    }

    protected void log(String s) {
    }

    public void onEvent3BackgroundThread(DataCenterRTKPushBaseStationStatus dataCenterRTKPushBaseStationStatus0) {
    }

    public void onEvent3BackgroundThread(DataCenterRTKPushStatus dataCenterRTKPushStatus0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushRTKLocationData dataFlycGetPushRTKLocationData0) {
    }

    class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction.1 implements Handler.Callback {
        final RTKAbstraction lYK;

        dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction.1(RTKAbstraction rTKAbstraction0) {
        }

        @Override  // android.os.Handler$Callback
        public boolean handleMessage(Message message0) {
            if(message0.what == 1) {
                if(RTKAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lYK) < 0) {
                    RTKAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lYK, false);
                    DJISDKCacheKey dJISDKCacheKey0 = RTKAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lYK, "IsRTKConnected");
                    RTKAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lYK, Boolean.valueOf(RTKAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lYK)), dJISDKCacheKey0);
                    return false;
                }
                RTKAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lYK);
                RTKAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lYK).sendEmptyMessageDelayed(1, 1000L);
            }
            return false;
        }
    }

}

