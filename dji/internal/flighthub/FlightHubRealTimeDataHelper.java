package dji.internal.flighthub;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import dji.common.error.DJIError;
import dji.common.useraccount.UserAccountState;
import dji.internal.flighthub.cache.model.FlightData;
import dji.internal.useraccount.LoginVerifyController.UserAccountStateUpdatedListener;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.util.DJISafeUtil;
import dji.midware.util.DjiSharedPreferencesManager;
import dji.sdk.flighthub.FlightHubManager.UpdatedUploadStateCallback;
import dji.sdk.flighthub.FlightHubManager;
import dji.sdk.flighthub.UploadState;
import dji.sdk.sdkmanager.DJISDKManager;
import dji.sdksharedlib.DJISDKCache;
import dji.sdksharedlib.extension.CacheHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import dji.thirdparty.io.reactivex.Single;
import dji.thirdparty.io.reactivex.SingleObserver;
import dji.thirdparty.io.reactivex.SingleSource;
import dji.thirdparty.io.reactivex.disposables.Disposable;
import dji.thirdparty.io.reactivex.functions.Consumer;
import java.util.concurrent.CopyOnWriteArrayList;

public class FlightHubRealTimeDataHelper implements UserAccountStateUpdatedListener, DJIParamAccessListener {
    final class FlyMonitorHandler extends Handler {
        final FlightHubRealTimeDataHelper jxh;

        public FlyMonitorHandler(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0, Looper looper0) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {

            class dji.internal.flighthub.FlightHubRealTimeDataHelper.FlyMonitorHandler.1 implements SingleObserver {
                final FlyMonitorHandler jxi;

                dji.internal.flighthub.FlightHubRealTimeDataHelper.FlyMonitorHandler.1() {
                    FlyMonitorHandler.this = flightHubRealTimeDataHelper$FlyMonitorHandler0;
                    super();
                }

                @Override  // dji.thirdparty.io.reactivex.SingleObserver
                public void onError(Throwable throwable0) {
                }

                @Override  // dji.thirdparty.io.reactivex.SingleObserver
                public void onSubscribe(Disposable disposable0) {
                }

                public void onSuccess(Boolean boolean0) {
                }

                @Override  // dji.thirdparty.io.reactivex.SingleObserver
                public void onSuccess(Object object0) {
                }
            }

        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class FlyState extends Enum {
        public static final enum FlyState jxj;
        public static final enum FlyState jxk;
        public static final enum FlyState jxl;
        public static final enum FlyState jxm;
        private static final FlyState[] jxn;

        static {
        }

        private FlyState(String s, int v) {
        }

        public static FlyState valueOf(String s) {
        }

        public static FlyState[] values() {
        }
    }

    static class LazyHolder {
        private static final FlightHubRealTimeDataHelper jxo;

        static {
            LazyHolder.jxo = new FlightHubRealTimeDataHelper(null);
        }

        static FlightHubRealTimeDataHelper cZD() {
        }
    }

    public static final int MSG_ERROR;
    private static final int eHb;
    private String eHl;
    private int eHn;
    private boolean eHp;
    private DJISDKCacheKey jwS;
    private DJISDKCacheKey jwT;
    private DJISDKCacheKey jwU;
    private FlyState jwV;
    private UploadState jwW;
    private DJIError jwX;
    private boolean jwY;
    private CopyOnWriteArrayList jwZ;
    private HandlerThread jxa;
    private FlyMonitorHandler jxb;
    public static final int jxc;
    public static final int jxd;
    public static final int jxe;
    public static final int jxf;
    public static final int jxg;
    private String serialNumber;

    private FlightHubRealTimeDataHelper() {
    }

    FlightHubRealTimeDataHelper(dji.internal.flighthub.FlightHubRealTimeDataHelper.1 flightHubRealTimeDataHelper$10) {
    }

    public void Gu(int v) {
    }

    public void Oy() {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
        flightHubRealTimeDataHelper0.cZv();
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
    }

    static FlightData Wwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
    }

    static FlyMonitorHandler Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
    }

    static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
    }

    static UploadState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
        return flightHubRealTimeDataHelper0.jwW;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
        return flightHubRealTimeDataHelper0.serialNumber;
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdatedUploadStateCallback flightHubManager$UpdatedUploadStateCallback0) {
        this.jwZ.remove(flightHubManager$UpdatedUploadStateCallback0);
    }

    static DJIError Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0, DJIError dJIError0) {
    }

    static UploadState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0, UploadState uploadState0) {
    }

    private SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, double f1, double f2, String s, String s1, FlightHubService flightHubService0) throws Exception {
    }

    private static SingleSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightData flightData0, String s, String s1, FlightHubService flightHubService0) throws Exception {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
    }

    public Single Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightData flightData0) throws Exception {
        String s = Long.toString(System.currentTimeMillis());
        return FlightHubManager.getInstance().dNN().flatMap(new -..Lambda.FlightHubRealTimeDataHelper.oT02Y6k2I5lX2oiWVbSiwCSzyHs(flightData0, s, DJISafeUtil.L((flightData0.getDate() + flightData0.getModel().getDisplayName() + flightData0.getAltitude() + flightData0.getLatitude() + flightData0.getLongitude() + flightData0.getOrderId() + flightData0.getSn() + flightData0.apK() + s + flightData0.getYaw()), DjiSharedPreferencesManager.Wwwwwww(DJISDKManager.getInstance().getContext(), "fhkey", "default_value"))));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpdatedUploadStateCallback flightHubManager$UpdatedUploadStateCallback0) {
    }

    private void aSV() {
    }

    public void bDa() {
    }

    public boolean cZA() {
    }

    public UploadState cZB() {
    }

    private boolean cZC() {
        DJISDKCacheParamValue dJISDKCacheParamValue0 = DJISDKCache.getInstance().getAvailableValue(this.jwS);
        if(dJISDKCacheParamValue0 != null && !((Boolean)dJISDKCacheParamValue0.getData()).booleanValue() || dJISDKCacheParamValue0 == null) {
            return false;
        }
        this.serialNumber = (String)CacheHelper.AG("SerialNumber");
        return TextUtils.isEmpty(this.serialNumber) ^ 1;
    }

    private void cZv() {

        class dji.internal.flighthub.FlightHubRealTimeDataHelper.1 implements Consumer {
            final FlightHubRealTimeDataHelper jxh;

            dji.internal.flighthub.FlightHubRealTimeDataHelper.1(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0) throws Exception {
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }
        }


        class dji.internal.flighthub.FlightHubRealTimeDataHelper.2 implements Consumer {
            final FlightHubRealTimeDataHelper jxh;

            dji.internal.flighthub.FlightHubRealTimeDataHelper.2() {
                FlightHubRealTimeDataHelper.this = flightHubRealTimeDataHelper0;
                super();
            }

            @Override  // dji.thirdparty.io.reactivex.functions.Consumer
            public void accept(Object object0) throws Exception {
            }

            public void accept(Throwable throwable0) throws Exception {
            }
        }

    }

    public int cZw() {
    }

    private FlightData cZx() {
    }

    private void cZy() {
        if(this.jwZ != null && this.jwZ.size() > 0) {
            for(Object object0: this.jwZ) {
                ((UpdatedUploadStateCallback)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jwW, this.jwX);
            }
        }
    }

    public void cZz() {
    }

    public void destroy() {
    }

    public static FlightHubRealTimeDataHelper getInstance() {
    }

    private void init() {
    }

    private void initCacheKeys() {
    }

    public static SingleSource lambda$n5Uc-XFm1ETAxGMgTZ_XSUgx470(FlightHubRealTimeDataHelper flightHubRealTimeDataHelper0, float f, double f1, double f2, String s, String s1, FlightHubService flightHubService0) {
    }

    public static SingleSource lambda$oT02Y6k2I5lX2oiWVbSiwCSzyHs(FlightData flightData0, String s, String s1, FlightHubService flightHubService0) {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    @Override  // dji.internal.useraccount.LoginVerifyController$UserAccountStateUpdatedListener
    public void onUpdate(UserAccountState userAccountState0) {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void reset() {
        this.eHl = null;
    }
}

