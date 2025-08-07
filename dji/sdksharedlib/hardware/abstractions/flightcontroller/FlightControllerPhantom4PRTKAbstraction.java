package dji.sdksharedlib.hardware.abstractions.flightcontroller;

import android.os.Handler;
import dji.common.flightcontroller.UrgentStopMotorMode;
import dji.midware.data.config.P3.Ccode;
import dji.midware.data.model.P3.DataFlyc2RequestSalesStrategy;
import dji.midware.data.model.P3.DataFlycGetWaypointInterruption;
import dji.midware.interfaces.DJIDataCallBack;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.InnerCallback;
import dji.sdksharedlib.hardware.abstractions.DJISDKCacheHWAbstraction.OnValueChangeListener;
import dji.sdksharedlib.hardware.abstractions.Getter;
import dji.sdksharedlib.hardware.abstractions.flightcontroller.rtk.RTKAbstraction;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.sdksharedlib.store.DJISDKCacheStoreLayer;

public class FlightControllerPhantom4PRTKAbstraction extends FlightControllerPhantom4PAbstraction {
    private static final int RETRY_TIMES;
    private DJIParamAccessListener connectionListener;
    protected Handler handler;
    private int lWA;
    private static final int lWB;
    private static final int lWC;
    private static final String lWD;
    Runnable lWE;
    private DJIParamAccessListener lWF;
    private boolean lWx;
    private int lWy;
    private static final long lWz;

    public FlightControllerPhantom4PRTKAbstraction() {
        this.lWx = false;
        this.lWy = 10;
        this.lWA = 10;
        this.lWE = new Runnable() {
            final FlightControllerPhantom4PRTKAbstraction lWG;

            @Override
            public void run() {

                class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.1.1 implements DJIDataCallBack {
                    final dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.1 lWH;

                    dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.1.1(dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.1 flightControllerPhantom4PRTKAbstraction$10) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onFailure(Ccode ccode0) {
                    }

                    @Override  // dji.midware.interfaces.DJIDataCallBack
                    public void onSuccess(Object object0) {
                    }
                }

            }
        };
        this.connectionListener = new DJIParamAccessListener() {
            final FlightControllerPhantom4PRTKAbstraction lWG;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        };
        this.lWF = new DJIParamAccessListener() {
            final FlightControllerPhantom4PRTKAbstraction lWG;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        };
    }

    public void Kkkkkkkkkkk(boolean z, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0) {
        return flightControllerPhantom4PRTKAbstraction0.lWA;
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, byte[] arr_b) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, byte[] arr_b, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.8 implements DJIDataCallBack {
            final byte[] jKj;
            final FlightControllerPhantom4PRTKAbstraction lWG;
            final int lWK;
            final InnerCallback val$callback;
            final int val$index;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.8(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0, byte[] arr_b, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0, int v, int v1) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0, int v, byte[] arr_b, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        flightControllerPhantom4PRTKAbstraction0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, arr_b, dJISDKCacheHWAbstraction$InnerCallback0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0, boolean z) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UrgentStopMotorMode urgentStopMotorMode0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, DJISDKCacheStoreLayer dJISDKCacheStoreLayer0, OnValueChangeListener dJISDKCacheHWAbstraction$OnValueChangeListener0) {
    }

    public void av(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.4 implements DJIDataCallBack {
            final FlightControllerPhantom4PRTKAbstraction lWG;
            final DataFlyc2RequestSalesStrategy lWI;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.4(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0, DataFlyc2RequestSalesStrategy dataFlyc2RequestSalesStrategy0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    @Getter("WaypointMissionInterruption")
    public void aw(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
        DataFlycGetWaypointInterruption dataFlycGetWaypointInterruption0 = new DataFlycGetWaypointInterruption();
        dataFlycGetWaypointInterruption0.start(new DJIDataCallBack(dataFlycGetWaypointInterruption0, dJISDKCacheHWAbstraction$InnerCallback0) {
            final FlightControllerPhantom4PRTKAbstraction lWG;
            final DataFlycGetWaypointInterruption lWJ;
            final InnerCallback val$callback;

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        });
    }

    public void ax(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.6 implements DJIDataCallBack {
            final FlightControllerPhantom4PRTKAbstraction lWG;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.6(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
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
    protected boolean dUA() {
        return ((String)CacheHelper.AB("FirmwarePackageVersion")).compareTo("02.02.0503") > 0;
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4Abstraction
    protected void dUg() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    protected RTKAbstraction dUi() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void dej() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void destroy() {
    }

    @Override  // dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerAbstraction
    public void k(InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {

        class dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.7 implements DJIDataCallBack {
            final FlightControllerPhantom4PRTKAbstraction lWG;
            final InnerCallback val$callback;

            dji.sdksharedlib.hardware.abstractions.flightcontroller.FlightControllerPhantom4PRTKAbstraction.7(FlightControllerPhantom4PRTKAbstraction flightControllerPhantom4PRTKAbstraction0, InnerCallback dJISDKCacheHWAbstraction$InnerCallback0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onFailure(Ccode ccode0) {
            }

            @Override  // dji.midware.interfaces.DJIDataCallBack
            public void onSuccess(Object object0) {
            }
        }

    }

    private void startListen() {
    }
}

