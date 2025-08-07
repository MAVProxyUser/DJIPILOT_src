package dji.sdk.realname.aircraftbinding;

import com.dji.service.areacode.DJIAreaCodeManger.DJIAreaCodeEvent;
import dji.common.error.DJIError;
import dji.common.realname.AircraftBindingState.AircraftBindingStateListener;
import dji.common.realname.AircraftBindingState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.internal.logics.LDMPlusLogic.LDMPlusListener;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.sdksharedlib.extension.KeyHelper;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class FlycHandler {
    public interface FlycHandlerListener {
        void onUpdate(String arg1);
    }

    static class SingletonHolder {
        private static final FlycHandler lKu;

        static {
        }

        static FlycHandler dQj() {
        }
    }

    private static final String TAG;
    private AircraftBindingState aircraftBindingState;
    private String bHs;
    private String countryCode;
    private FlycHandlerListener lKa;
    private boolean lKb;
    private DJISDKCacheKey lKc;
    private DJISDKCacheKey lKd;
    private DJISDKCacheKey lKe;
    private ServerInteractor lKf;
    private boolean lKg;
    private boolean lKh;
    private boolean lKi;
    private DJIParamAccessListener lKj;
    private DJIParamAccessListener lKk;
    private DJIParamAccessListener lKl;
    private LDMPlusListener lKm;
    private CachedObjectUpdateListener lKn;
    private final List listeners;
    private CacheObjectSyncState syncState;

    private FlycHandler() {
        this.bHs = "";
        this.aircraftBindingState = AircraftBindingState.UNKNOWN;
        this.countryCode = "";
        this.lKc = KeyHelper.getFlightControllerKey("BindingState");
        this.lKd = KeyHelper.getFlightControllerKey("SerialNumber");
        this.lKe = KeyHelper.getFlightControllerKey("RealNameSupported");
        this.syncState = CacheObjectSyncState.UNKNOWN;
        this.listeners = new CopyOnWriteArrayList();
        this.lKj = new DJIParamAccessListener() {
            final FlycHandler lKo;

            @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
            public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
            }
        };
        this.lKk = new -..Lambda.FlycHandler.ddDXr-54odQ5p8K6hMhLjB-mljY(this);
        this.lKl = new -..Lambda.FlycHandler.S43H9XojHxcRuuUDPVVE-vrW4oU(this);
        this.lKm = new -..Lambda.FlycHandler.7bzy4AqoTCaG8Ekw0faL4X7PoZk(this);
        this.lKn = new CachedObjectUpdateListener() {
            final FlycHandler lKo;

            @Override  // dji.sdk.realname.aircraftbinding.ServerHandler$CachedObjectUpdateListener
            public void onUpdate(String s) {
                FlycHandler.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.lKo, s);
            }
        };
    }

    FlycHandler(dji.sdk.realname.aircraftbinding.FlycHandler.1 flycHandler$10) {
    }

    private void Az(String s) {
    }

    private void HB() {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(String s, boolean z) {
    }

    static AircraftBindingState Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandler flycHandler0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandler flycHandler0) {
    }

    static String Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandler flycHandler0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandler flycHandler0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandler flycHandler0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingStateListener aircraftBindingState$AircraftBindingStateListener0) {
    }

    static AircraftBindingState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandler flycHandler0, AircraftBindingState aircraftBindingState0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingState aircraftBindingState0, String s, String s1) {

        class dji.sdk.realname.aircraftbinding.FlycHandler.4 implements CompletionCallback {
            final String bGQ;
            final FlycHandler lKo;
            final AircraftBindingState lKq;

            dji.sdk.realname.aircraftbinding.FlycHandler.4(FlycHandler flycHandler0, String s, AircraftBindingState aircraftBindingState0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandler flycHandler0) {
        flycHandler0.dQb();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandler flycHandler0, String s) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandler flycHandler0, Object[] arr_object, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object[] arr_object, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandler flycHandler0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftBindingStateListener aircraftBindingState$AircraftBindingStateListener0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlycHandlerListener flycHandler$FlycHandlerListener0) {
    }

    private void bZu() {
    }

    public void bindDevice(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    private void dPW() {
    }

    private void dPX() {
    }

    private void dPY() {
    }

    private void dPZ() {
    }

    private void dQa() {
    }

    private void dQb() {
    }

    private void dQc() {
    }

    private boolean dQd() {
    }

    private void dQe() {
        if(!this.lKh) {
            this.dQh();
            return;
        }
        this.lKh = false;
        ServerHandler.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(null);
        this.dQf();
        this.dQh();
    }

    private void dQf() {
    }

    private void dQg() {
    }

    private void dQh() {

        class dji.sdk.realname.aircraftbinding.FlycHandler.5 implements Runnable {
            final FlycHandler lKo;
            final AircraftBindingStateListener lKr;

            dji.sdk.realname.aircraftbinding.FlycHandler.5(FlycHandler flycHandler0, AircraftBindingStateListener aircraftBindingState$AircraftBindingStateListener0) {
            }

            @Override
            public void run() {
            }
        }

    }

    private void dQi() {
    }

    public void destroy() {
    }

    private void dyo() {
    }

    public AircraftBindingState getAircraftBindingState() {
    }

    public static FlycHandler getInstance() {
    }

    public void init() {
    }

    public static void lambda$7bzy4AqoTCaG8Ekw0faL4X7PoZk(FlycHandler flycHandler0, String s, boolean z) {
    }

    public static void lambda$S43H9XojHxcRuuUDPVVE-vrW4oU(FlycHandler flycHandler0, DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public static void lambda$WkJeCYTR3oQnb_pm8m0OC6jDQfI(FlycHandler flycHandler0) {
        flycHandler0.dQi();
    }

    public void lambda$new$0$FlycHandler(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    public void onEvent3BackgroundThread(DJIAreaCodeEvent dJIAreaCodeManger$DJIAreaCodeEvent0) {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    private void removeAllListeners() {
    }

    public void resetBindingState(CompletionCallback commonCallbacks$CompletionCallback0) {

        class dji.sdk.realname.aircraftbinding.FlycHandler.3 implements CompletionCallback {
            final FlycHandler lKo;
            final Object[] lKp;
            final CompletionCallback val$callback;

            dji.sdk.realname.aircraftbinding.FlycHandler.3(FlycHandler flycHandler0, Object[] arr_object, CompletionCallback commonCallbacks$CompletionCallback0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallback
            public void onResult(DJIError dJIError0) {
            }
        }

    }

    class dji.sdk.realname.aircraftbinding.FlycHandler.6 {
        static final int[] lKs;
        static final int[] lKt;

        static {
        }
    }

}

