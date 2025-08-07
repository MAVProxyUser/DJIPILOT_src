package dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk;

import android.util.Base64;
import dji.common.error.DJIError;
import dji.common.error.DJIFlightControllerError;
import dji.common.flightcontroller.rtk.RTKBaseStationInformation;
import dji.common.flightcontroller.rtk.ReferenceStationSource;
import dji.common.util.CallbackUtils;
import dji.internal.rtk.NetworkRTKParam.Builder;
import dji.internal.rtk.NetworkRTKParam;
import dji.internal.rtk.RequestType;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataRTKGetPushBaseStationConnectInfo;
import dji.midware.data.model.P3.DataRTKGetPushBaseStationScanInfo;
import dji.midware.data.model.P3.DataRTKGetReferenceStationSource;
import dji.midware.data.model.P3.DataRTKGetRtkCommonSync;
import dji.midware.data.model.P3.DataRTKGetSecCode;
import dji.midware.data.model.P3.DataRTKSetType;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Setter;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;
import java.util.List;
import java.util.Set;

public class RTKPM430RTKAbstraction extends RTKPM420RTKAbstraction {
    private static final String TAG;
    private static final int lYQ;
    private List lYR;
    private Set lYS;
    private RTKBaseStationInformation[] lYT;
    private boolean lYU;
    private boolean lYV;
    private InnerCallback lYW;

    private int TC(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwww(String s, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static RTKBaseStationInformation[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0) {
        return rTKPM430RTKAbstraction0.lYT;
    }

    static Set Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, String s) {
        return rTKPM430RTKAbstraction0.AY(s);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        rTKPM430RTKAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, boolean z) {
    }

    private DataRTKGetSecCode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestType requestType0) {
    }

    static InnerCallback Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0) {
    }

    static DJISDKCacheKey Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, Object object0, DJISDKCacheKey dJISDKCacheKey0) {
        rTKPM430RTKAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(object0, dJISDKCacheKey0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, boolean z) {
    }

    static RTKBaseStationInformation[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, RTKBaseStationInformation[] arr_rTKBaseStationInformation) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction
    @Setter("RtkReferenceStationSource")
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource referenceStationSource0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        new DataRTKSetType().Pb(referenceStationSource0.value).Wwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType.BLACK_BOX, 6).start(new DJIDataCallBack(dJISDKCacheHWAbstraction$InnerCallback0, referenceStationSource0) {
            final RTKPM430RTKAbstraction lYX;
            final ReferenceStationSource lYY;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, long v) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.7 implements DJIDataCallBack {
            final RTKPM430RTKAbstraction lYX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.7(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, String s1, int v1, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    private void bA(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.4 implements DJIDataCallBack {
            final RTKPM430RTKAbstraction lYX;
            final DataRTKGetRtkCommonSync lYZ;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.4(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, DataRTKGetRtkCommonSync dataRTKGetRtkCommonSync0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction
    public void bB(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction
    public void bC(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction
    public void bD(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    public void bE(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.5 implements DJIDataCallBack {
            final RTKPM430RTKAbstraction lYX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.5(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    public void bF(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.6 implements DJIDataCallBack {
            final RTKPM430RTKAbstraction lYX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.6(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
                RTKPM430RTKAbstraction.this = rTKPM430RTKAbstraction0;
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

    private DJIDataCallBack bG(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.8 implements DJIDataCallBack {
            final RTKPM430RTKAbstraction lYX;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.8(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
                DJIError dJIError0 = DJIFlightControllerError.getDJIError(ccode0);
                CallbackUtils.onFailure(this.val$callback, dJIError0);
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
                if(((DataRTKGetSecCode)object0).isReturnSuccessfully()) {
                    String s = ((DataRTKGetSecCode)object0).getEncSn();
                    int v = ((DataRTKGetSecCode)object0).getEncVersion();
                    String s1 = new String(Base64.encode(((DataRTKGetSecCode)object0).getSecData(), 2)).replaceAll("\r|\n", "");
                    NetworkRTKParam networkRTKParam0 = new Builder().wt(s1).Hx(v).wu(s).dfC();
                    CallbackUtils.onSuccess(this.val$callback, networkRTKParam0);
                    return;
                }
                CallbackUtils.onFailure(this.val$callback, DJIFlightControllerError.COMMON_EXECUTION_FAILED);
            }
        }

    }

    private void dUX() {
        this.lYV = true;
        this.bA(new InnerCallback() {
            final RTKPM430RTKAbstraction lYX;

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onFails(DJIError dJIError0) {
            }

            @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
            public void onSuccess(Object object0) {
                if((object0 instanceof Integer)) {
                    ReferenceStationSource referenceStationSource0 = ReferenceStationSource.find(((Integer)object0).intValue());
                    if(referenceStationSource0 != null && referenceStationSource0 != ReferenceStationSource.UNKNOWN) {
                        this.lYX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(referenceStationSource0, RTKPM430RTKAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lYX));
                        return;
                    }
                    RTKPM430RTKAbstraction.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lYX);
                }
            }
        });
    }

    private void dUY() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM420RTKAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction
    public void destroy() {
    }

    private String dfP() {
    }

    public void onEvent3BackgroundThread(DataRTKGetPushBaseStationConnectInfo dataRTKGetPushBaseStationConnectInfo0) {
    }

    public void onEvent3BackgroundThread(DataRTKGetPushBaseStationScanInfo dataRTKGetPushBaseStationScanInfo0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPhantom4RTKAbstraction
    public void onEvent3BackgroundThread(DataRTKGetReferenceStationSource dataRTKGetReferenceStationSource0) {
        if(dataRTKGetReferenceStationSource0 != null && (dataRTKGetReferenceStationSource0.isGetted())) {
            if(this.lYV) {
                return;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwww(ReferenceStationSource.find(dataRTKGetReferenceStationSource0.getSource()), "RtkReferenceStationSource");
        }
    }

    private String wD(String s) {
    }

    class dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.1 implements InnerCallback {
        final RTKPM430RTKAbstraction lYX;

        dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKPM430RTKAbstraction.1(RTKPM430RTKAbstraction rTKPM430RTKAbstraction0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onFails(DJIError dJIError0) {
        }

        @Override  // dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction$InnerCallback
        public void onSuccess(Object object0) {
        }
    }

}

