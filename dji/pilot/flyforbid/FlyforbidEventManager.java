package dji.pilot.flyforbid;

import android.content.Context;
import android.location.Location;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import com.dji.mapkit.core.models.DJILatLng;
import dji.common.DataUpgradeServerAdapter;
import dji.midware.broadcastReceivers.DJINetWorkReceiver.DJINetWorkStatusEvent;
import dji.midware.data.forbid.DJIFlyForbidController.FlyfrbDatabaseInitEvent;
import dji.midware.data.forbid.DJIFlyForbidController.RefreshFlyfrbDataState;
import dji.midware.data.forbid.DJIFlyForbidController;
import dji.midware.data.manager.P3.DataCameraEvent;
import dji.midware.data.manager.P3.DataEvent;
import dji.midware.data.model.P3.DataADSBGetPushUnlockInfo;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus;
import dji.midware.data.model.P3.DataFlycGetPushNewUnlimitState;
import dji.midware.data.model.P3.DataFlycGetPushRequestLimitUpdate;
import dji.midware.data.model.P3.DataFlycPushForbidDataInfos;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import dji.midware.util.DJIEventBusUtil;
import dji.pilot.flyforbid.location.DJILocationManagerCompat.CustomLocationListener;
import dji.pilot.flyforbid.location.DJILocationManagerCompat;
import dji.publics.DJIObject.DJIPublicObject.FlycSnGetted;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlyforbidEventManager {
    public static final class CheckNearFlyforbidEvent {
        private DJILatLng lvK;

        public CheckNearFlyforbidEvent(double f, double f1) {
            this.lvK = new DJILatLng(f, f1);
        }

        public DJILatLng dKG() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlyForbidUIAction extends Enum {
        public static final enum FlyForbidUIAction CLEAR_MAP_OUTER_MARKER;
        public static final enum FlyForbidUIAction DIMISS_FORBID_DLG;
        public static final enum FlyForbidUIAction REFRESH_MAP_MARKER;
        public static final enum FlyForbidUIAction REFRESH_MAP_OUTER_MARKER;
        public static final enum FlyForbidUIAction SHOW_FORBID_DLG;
        public static final enum FlyForbidUIAction SHOW_SAFE_DLG;
        public static final enum FlyForbidUIAction SHOW_STRONG_WARNING_CHECK_DLG;
        public static final enum FlyForbidUIAction SHOW_TAKEOFF_FORBID_DLG;
        private static final FlyForbidUIAction[] lvL;

        static {
        }

        private FlyForbidUIAction(String s, int v) {
            super(s, v);
        }

        public static FlyForbidUIAction valueOf(String s) {
        }

        public static FlyForbidUIAction[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ResetTfrFetchCondition extends Enum {
        public static final enum ResetTfrFetchCondition CONNECT_STATE;
        public static final enum ResetTfrFetchCondition FLY_STATE;
        public static final enum ResetTfrFetchCondition NETWORK_STATE;
        public static final enum ResetTfrFetchCondition NORMAL;
        private static final ResetTfrFetchCondition[] lvM;

        static {
        }

        private ResetTfrFetchCondition(String s, int v) {
        }

        public static ResetTfrFetchCondition valueOf(String s) {
        }

        public static ResetTfrFetchCondition[] values() {
        }
    }

    private String appVersion;
    private double dHO;
    private String iUB;
    public static final String jNq;
    private static FlyforbidEventManager luT;
    private FlyforbidDataUpdateManager luU;
    private FlyfrbPolygonDataUpdateManager luV;
    private FlyfrbUavInfoManager luW;
    private FlyfrbDataSender luX;
    private FlyfrbTipEventManager luY;
    private static final String luZ;
    private int lvA;
    private int lvB;
    private double lvC;
    private double lvD;
    private double lvE;
    private boolean lvF;
    private int lvG;
    private DJILatLng lvH;
    private static final String lva;
    private static final String lvb;
    private static final String lvc;
    private static final String lvd;
    private static final boolean lve;
    public static final String lvf;
    private static final String lvg;
    public static final String lvh;
    private HandlerThread lvi;
    private Handler lvj;
    private static final int lvk;
    private static final int lvl;
    private static final int lvm;
    private static final int lvn;
    private static final int lvo;
    private static final int lvp;
    private static final int lvq;
    private boolean lvr;
    private AtomicBoolean lvs;
    private boolean lvt;
    private int lvu;
    private int lvv;
    private ArrayList lvw;
    private ArrayList lvx;
    private boolean lvy;
    private int lvz;
    private Context mContext;
    private Location mCurPhoneLoc;
    private String mFlycSn;
    private DJILocationManagerCompat mGoLocationMgr;
    private DataUpgradeServerAdapter upgradeServerAdapter;

    static {
    }

    private FlyforbidEventManager(Context context0) {

        class dji.pilot.flyforbid.FlyforbidEventManager.1 implements Handler.Callback {
            final FlyforbidEventManager lvI;

            dji.pilot.flyforbid.FlyforbidEventManager.1() {
                FlyforbidEventManager.this = flyforbidEventManager0;
                super();
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    public void IIlllll(double f, double f1) {
    }

    private void Wwwwwwwwww(Location location0) {
    }

    public void Wwwwwwwwwww(Location location0) {
    }

    static FlyfrbDataSender Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0) {
    }

    static FlyfrbTipEventManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0) {
    }

    static FlyfrbUavInfoManager Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0) {
        return flyforbidEventManager0.luW;
    }

    static Location Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0) {
    }

    static Location Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0, Location location0) {
    }

    static DJILocationManagerCompat Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FrbDataSentListener flyfrbDataSender$FrbDataSentListener0) {

        class dji.pilot.flyforbid.FlyforbidEventManager.3 implements Runnable {
            final double hnV;
            final double hnW;
            final FlyforbidEventManager lvI;
            final FrbDataSentListener lvJ;

            dji.pilot.flyforbid.FlyforbidEventManager.3(FlyforbidEventManager flyforbidEventManager0, FrbDataSentListener flyfrbDataSender$FrbDataSentListener0, double f, double f1) {
            }

            @Override
            public void run() {
            }
        }

    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ResetTfrFetchCondition flyforbidEventManager$ResetTfrFetchCondition0) {
    }

    private RefreshFlyfrbDataState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CheckNearFlyforbidEvent flyforbidEventManager$CheckNearFlyforbidEvent0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0) {
        flyforbidEventManager0.dKx();
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0, Location location0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0, CheckNearFlyforbidEvent flyforbidEventManager$CheckNearFlyforbidEvent0) {
        flyforbidEventManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(flyforbidEventManager$CheckNearFlyforbidEvent0);
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyforbidEventManager flyforbidEventManager0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RefreshFlyfrbDataState dJIFlyForbidController$RefreshFlyfrbDataState0, FrbDataSentListener flyfrbDataSender$FrbDataSentListener0) {
    }

    public int dKA() {
    }

    private void dKB() {
    }

    private void dKC() {
    }

    public void dKD() {
    }

    public DJILatLng dKE() {
    }

    public int dKF() {
    }

    private void dKw() {

        class dji.pilot.flyforbid.FlyforbidEventManager.2 implements CustomLocationListener {
            final FlyforbidEventManager lvI;

            dji.pilot.flyforbid.FlyforbidEventManager.2(FlyforbidEventManager flyforbidEventManager0) {
            }

            @Override  // dji.pilot.flyforbid.location.DJILocationManagerCompat$CustomLocationListener
            public void onLocationChanged(Location location0) {
            }
        }

    }

    private void dKx() {
    }

    private void dKy() {
    }

    public ArrayList dKz() {
    }

    public void destroy() {
        this.mGoLocationMgr.recordLocation(false);
    }

    public static FlyforbidEventManager getInstance(Context context0) {
    }

    public void onEvent3BackgroundThread(DJINetWorkStatusEvent dJINetWorkReceiver$DJINetWorkStatusEvent0) {
    }

    public void onEvent3BackgroundThread(FlyfrbDatabaseInitEvent dJIFlyForbidController$FlyfrbDatabaseInitEvent0) {
    }

    public void onEvent3BackgroundThread(RefreshFlyfrbDataState dJIFlyForbidController$RefreshFlyfrbDataState0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataCameraEvent dataCameraEvent0) {
        if(dataCameraEvent0.equals(DataCameraEvent.ConnectLose)) {
            DJIEventBusUtil.getDefault().post(FlyForbidUIAction.DIMISS_FORBID_DLG);
            this.lvj.sendEmptyMessageDelayed(3, 3000L);
            return;
        }
        if(dataCameraEvent0.equals(DataCameraEvent.ConnectOK)) {
            this.lvj.removeMessages(3);
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataEvent dataEvent0) {
        if(dataEvent0.equals(DataEvent.ConnectLose)) {
            this.dKD();
            this.mFlycSn = "";
        }
    }

    public void onEvent3BackgroundThread(DataADSBGetPushUnlockInfo dataADSBGetPushUnlockInfo0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushForbidStatus dataFlycGetPushForbidStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataFlycGetPushNewUnlimitState dataFlycGetPushNewUnlimitState0) {
        DJIFlyForbidController dJIFlyForbidController0 = DJIFlyForbidController.getInstance();
        int v = dataFlycGetPushNewUnlimitState0.getUnlockCountryNum();
        if(this.lvG != v && dJIFlyForbidController0 != null) {
            this.lvG = v;
            dJIFlyForbidController0.onUnlockAreaChanged();
            DJIEventBusUtil.getDefault().post(FlyForbidUIAction.REFRESH_MAP_MARKER);
        }
    }

    public void onEvent3BackgroundThread(DataFlycGetPushRequestLimitUpdate dataFlycGetPushRequestLimitUpdate0) {
    }

    public void onEvent3BackgroundThread(DataFlycPushForbidDataInfos dataFlycPushForbidDataInfos0) {
    }

    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
    }

    public void onEvent3BackgroundThread(CheckNearFlyforbidEvent flyforbidEventManager$CheckNearFlyforbidEvent0) {
    }

    public void onEvent3BackgroundThread(FlycSnGetted dJIPublicObject$FlycSnGetted0) {
    }

    private void zN(String s) {
    }

    class dji.pilot.flyforbid.FlyforbidEventManager.4 {
        static final int[] iUI;

        static {
        }
    }

}

