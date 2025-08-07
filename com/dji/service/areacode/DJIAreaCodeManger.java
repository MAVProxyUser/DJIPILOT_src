package com.dji.service.areacode;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.amap.api.location.AMapLocationClientOption;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.lbs.DJILocationManager;
import com.dji.mapkit.lbs.configuration.LocationConfiguration;
import com.dji.mapkit.lbs.listener.DJILocationListener;
import com.dji.service.areacode.utils.DJIACUtil;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.data.model.P3.DataOsdGetPushHome;
import dji.midware.util.DjiSharedPreferencesManager;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIAreaCodeManger extends Enum implements DJILocationListener {
    class AreaCodeGetterData {
        final DJIAreaCodeManger hnU;
        DJIAreaCodeCallback hnZ;
        AreaCodeStrategy hoa;
        double lat;
        double lng;

        AreaCodeGetterData(DJIAreaCodeManger dJIAreaCodeManger0, double f, double f1, DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0, AreaCodeStrategy areaCodeStrategy0) {
        }
    }

    public interface DJIAreaCodeCallback {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, AreaCodeStrategy arg2);

        void onFailure(int arg1);
    }

    public class DJIAreaCodeEvent {
        public String areaCode;
        final DJIAreaCodeManger hnU;
        public AreaCodeStrategy hoa;

        DJIAreaCodeEvent(DJIAreaCodeManger dJIAreaCodeManger0, String s, AreaCodeStrategy areaCodeStrategy0) {
        }
    }

    public class DJIAreaCodeStrategyEvent {
        public String ac;
        final DJIAreaCodeManger hnU;
        public AreaCodeStrategy hoa;

        DJIAreaCodeStrategyEvent(String s, AreaCodeStrategy areaCodeStrategy0) {
            this.ac = s;
            this.hoa = areaCodeStrategy0;
        }
    }

    class MyHandlerThread extends HandlerThread {
        final DJIAreaCodeManger hnU;

        MyHandlerThread(DJIAreaCodeManger dJIAreaCodeManger0, String s) {
        }

        @Override  // android.os.HandlerThread
        protected void onLooperPrepared() {

            class com.dji.service.areacode.DJIAreaCodeManger.MyHandlerThread.1 extends Handler {
                final MyHandlerThread hob;

                com.dji.service.areacode.DJIAreaCodeManger.MyHandlerThread.1(MyHandlerThread dJIAreaCodeManger$MyHandlerThread0, Looper looper0) {
                }

                @Override  // android.os.Handler
                public void handleMessage(Message message0) {
                    super.handleMessage(message0);
                    int v = message0.what;
                    if(v == 0) {
                        DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hob.hnU, ((AreaCodeGetterData)message0.obj));
                        return;
                    }
                    if(v == 1 && !DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hob.hnU)) {
                        AreaCodeGetterData dJIAreaCodeManger$AreaCodeGetterData0 = (AreaCodeGetterData)message0.obj;
                        DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hob.hnU, dJIAreaCodeManger$AreaCodeGetterData0.lat);
                        DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hob.hnU, dJIAreaCodeManger$AreaCodeGetterData0.lng);
                        DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hob.hnU, true);
                        DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hob.hnU, DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hob.hnU), DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hob.hnU));
                        this.hob.hnU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hob.hnU), DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hob.hnU), null);
                    }
                }
            }

        }
    }

    public static final enum DJIAreaCodeManger INSTANCE;
    public static final String STR_AREA_CODE_CHINA;
    public static final String STR_AREA_CODE_HONGKONG;
    public static final String STR_AREA_CODE_JAPAN;
    public static final String STR_AREA_CODE_KOREA;
    public static final String STR_AREA_CODE_MACAU;
    public static final String STR_AREA_CODE_NORTH_KOREA;
    public static final String STR_AREA_CODE_TAIWAN;
    public static final String STR_AREA_CODE_USA;
    private static final String TAG;
    private boolean hasGetValidDroneGPS;
    private boolean hasGetValidGPS;
    private static final int hnK;
    private static final int hnL;
    private static final int hnM;
    private static final String hnN;
    private static final String hnO;
    private static final String hnP;
    private static final String hnQ;
    private static final String hnR;
    private static final String hnS;
    private static final DJIAreaCodeManger[] hnT;
    private boolean isFirstStart;
    private boolean isListeningPhoneGps;
    private boolean isRootUser;
    private DJIAreaCodeGetter mAreaCodeGetter;
    private DJIACConfig mConfig;
    private Context mContext;
    private boolean mIsNeedInitGpsModule;
    private double mLastLat;
    private double mLastLng;
    private DJILocationManager mPhoneLocationManager;
    private Handler mThreadHandler;
    private HandlerThread mWorkThread;
    private final Object mWorkThreadCreateLock;

    static {
    }

    private DJIAreaCodeManger(String s, int v) {
    }

    private void Kkkkkkkkkkkkkk(double f, double f1) {

        class com.dji.service.areacode.DJIAreaCodeManger.5 implements Runnable {
            final DJIAreaCodeManger hnU;
            final double hnV;
            final double hnW;

            com.dji.service.areacode.DJIAreaCodeManger.5(DJIAreaCodeManger dJIAreaCodeManger0, double f, double f1) {
            }

            @Override
            public void run() {
            }
        }

    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, int v) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0) {
    }

    static Object Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0, double f) {
    }

    static Context Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0) {
        return dJIAreaCodeManger0.mContext;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0) {

        class com.dji.service.areacode.DJIAreaCodeManger.3 implements DJIAreaCodeCallback {
            final DJIAreaCodeCallback hnH;
            final DJIAreaCodeManger hnU;

            com.dji.service.areacode.DJIAreaCodeManger.3(DJIAreaCodeManger dJIAreaCodeManger0, DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0) {
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AreaCodeStrategy areaCodeStrategy0) {
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void onFailure(int v) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AreaCodeStrategy areaCodeStrategy0, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0, AreaCodeStrategy areaCodeStrategy0, String s) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0, double f) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0, Handler handler0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0) {
        this.suspendListeningPhoneGps();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, new DJIAreaCodeCallback(dJIAreaCodeManger$DJIAreaCodeCallback0) {
            final DJIAreaCodeCallback hnH;
            final DJIAreaCodeManger hnU;

            {
                DJIAreaCodeManger.this = dJIAreaCodeManger0;
                this.hnH = dJIAreaCodeManger$DJIAreaCodeCallback0;
                super();
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AreaCodeStrategy areaCodeStrategy0) {
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void onFailure(int v) {
                if(this.hnH != null) {
                    DJILatLng dJILatLng0 = DJIAreaCodeManger.this.getPhoneLocation();
                    if(dJILatLng0 != null) {
                        DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger.this, dJILatLng0.getLatitude(), dJILatLng0.getLongitude(), this.hnH);
                        return;
                    }
                    DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger.this, this.hnH);
                }
            }
        }, AreaCodeStrategy.DRONE_GPS);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0, AreaCodeStrategy areaCodeStrategy0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AreaCodeStrategy areaCodeStrategy0, String s) {

        class com.dji.service.areacode.DJIAreaCodeManger.6 implements Runnable {
            final DJIAreaCodeManger hnU;
            final AreaCodeStrategy hnX;
            final String hnY;

            com.dji.service.areacode.DJIAreaCodeManger.6(AreaCodeStrategy areaCodeStrategy0, String s) {
                DJIAreaCodeManger.this = dJIAreaCodeManger0;
                this.hnX = areaCodeStrategy0;
                this.hnY = s;
                super();
            }

            @Override
            public void run() {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AreaCodeGetterData dJIAreaCodeManger$AreaCodeGetterData0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0) {
        dJIAreaCodeManger0.cbV();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0, double f, double f1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0, double f, double f1, DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0, AreaCodeStrategy areaCodeStrategy0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0, AreaCodeGetterData dJIAreaCodeManger$AreaCodeGetterData0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0, DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeManger dJIAreaCodeManger0, boolean z) {
    }

    private void cbU() {
    }

    private void cbV() {

        class com.dji.service.areacode.DJIAreaCodeManger.4 implements DJIAreaCodeCallback {
            final DJIAreaCodeManger hnU;

            com.dji.service.areacode.DJIAreaCodeManger.4(DJIAreaCodeManger dJIAreaCodeManger0) {
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, AreaCodeStrategy areaCodeStrategy0) {
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeManger$DJIAreaCodeCallback
            public void onFailure(int v) {
            }
        }

    }

    private void cbW() {
        DJIAreaCodeGetter dJIAreaCodeGetter0 = this.mAreaCodeGetter;
        if(dJIAreaCodeGetter0 == null) {
            return;
        }
        dJIAreaCodeGetter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.mLastLat, this.mLastLng, new GetCityCallback() {
            final DJIAreaCodeManger hnU;

            @Override  // com.dji.service.areacode.DJIAreaCodeGetter$GetCityCallback
            public void Xxx(String s, String s1) {
                DjiSharedPreferencesManager.Wwwwwwww(DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hnU), "KEY_CC_LAST_PROVINCE", s);
                DjiSharedPreferencesManager.Wwwwwwww(DJIAreaCodeManger.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hnU), "KEY_CC_LAST_CITY", s1);
            }

            @Override  // com.dji.service.areacode.DJIAreaCodeGetter$GetCityCallback
            public void onFailure(int v) {
            }
        });
    }

    private boolean cbX() {
        return DataOsdGetPushHome.getInstance().isFlycInSimulationMode();
    }

    private void cbY() {

        class com.dji.service.areacode.DJIAreaCodeManger.8 implements Runnable {
            final DJIAreaCodeManger hnU;

            com.dji.service.areacode.DJIAreaCodeManger.8(DJIAreaCodeManger dJIAreaCodeManger0) {
            }

            @Override
            public void run() {
                this.hnU.initGpsModule();
            }
        }

    }

    private void cbZ() {
    }

    public void destroy() {
    }

    public void getAreaCodeAsync(DJIAreaCodeCallback dJIAreaCodeManger$DJIAreaCodeCallback0) {
    }

    public DJIAreaCodeEvent getAreaCodeEvent() {
    }

    public String getAreaCodeFromCache() {
    }

    public String getLastCity() {
    }

    public String getLastProvince() {
    }

    public DJILatLng getPhoneLocation() {
    }

    public void init(Context context0, DJIACConfig dJIACConfig0) {
    }

    public void initGpsModule() {
    }

    private void initPhoneLocationManager() {
    }

    public boolean isChina() {
    }

    public boolean isHongKong() {
    }

    public boolean isJanpan() {
        return "JP".equals(this.getAreaCodeFromCache());
    }

    public boolean isMacau() {
    }

    public boolean isUSA() {
    }

    private LocationConfiguration mX(boolean z) {
    }

    private AMapLocationClientOption mY(boolean z) {
    }

    public void onDroneGPSChanged(double f, double f1) {
        if(this.hasGetValidGPS) {
            float f2 = DJIACUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, this.mLastLat, this.mLastLng);
            if((DJIACUtil.Kkkkkkkkkkkkk(f, f1)) && ((f2 >= 2000.0f))) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, ((int)f2));
                return;
            }
        }
        else if(DJIACUtil.Kkkkkkkkkkkkk(f, f1)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, 0);
        }
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {

        class com.dji.service.areacode.DJIAreaCodeManger.1 implements Runnable {
            final DJIAreaCodeManger hnU;

            com.dji.service.areacode.DJIAreaCodeManger.1(DJIAreaCodeManger dJIAreaCodeManger0) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onLocationChanged(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onLocationFailed(int v) {
    }

    public void onPhoneGPSChanged(double f, double f1) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onProcessTypeChanged(int v) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onProviderDisabled(String s) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onProviderEnabled(String s) {
    }

    @Override  // com.dji.mapkit.lbs.listener.DJILocationListener
    public void onStatusChanged(String s, int v, Bundle bundle0) {
    }

    private void resumeListeningPhoneGps() {
    }

    private void suspendListeningPhoneGps() {
        DJILocationManager dJILocationManager0 = this.mPhoneLocationManager;
        if(dJILocationManager0 != null && (this.isListeningPhoneGps)) {
            dJILocationManager0.onPause();
            this.isListeningPhoneGps = false;
        }
    }

    public static DJIAreaCodeManger valueOf(String s) {
    }

    public static DJIAreaCodeManger[] values() {
    }
}

