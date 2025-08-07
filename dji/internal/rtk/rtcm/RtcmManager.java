package dji.internal.rtk.rtcm;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.dji.rtk.lib.RtkLib.OnHandleRtcmDataListener;
import com.dji.rtk.lib.RtkLib;
import dji.common.error.DJIRTKNetworkServiceError;
import dji.common.flightcontroller.LocationCoordinate3D;
import dji.common.flightcontroller.rtk.CoordinateSystem;
import dji.common.flightcontroller.rtk.NetworkServiceState.Callback;
import dji.common.flightcontroller.rtk.NetworkServiceState;
import dji.common.util.CommonCallbacks.CompletionCallback;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import dji.internal.callback.CallbackThreadMgr;
import dji.internal.logics.CommonUtil;
import dji.internal.rtk.rtcm.iRtcm.IRtcmControl.DRtcmListener;
import dji.internal.rtk.rtcm.iRtcm.IRtcmControl;
import dji.internal.rtk.rtcm.iRtcm.IRtcmPack;
import dji.internal.rtk.rtkutil.RunningTimeCounter;
import dji.log.DJILog;
import dji.sdksharedlib.keycatalog.DJISDKCacheKey;
import dji.sdksharedlib.listener.DJIParamAccessListener;
import dji.sdksharedlib.store.DJISDKCacheParamValue;
import java.lang.ref.WeakReference;
import java.util.List;

public class RtcmManager implements OnHandleRtcmDataListener, DRtcmListener, DJIParamAccessListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class GpsFixQuality extends Enum {
        public static final enum GpsFixQuality jLB;
        public static final enum GpsFixQuality jLC;
        public static final enum GpsFixQuality jLD;
        public static final enum GpsFixQuality jLE;
        public static final enum GpsFixQuality jLF;
        public static final enum GpsFixQuality jLG;
        public static final enum GpsFixQuality jLH;
        public static final enum GpsFixQuality jLI;
        public static final enum GpsFixQuality jLJ;
        public static final enum GpsFixQuality jLK;
        private static final GpsFixQuality[] jLL;
        private final int value;

        static {
            GpsFixQuality.jLB = new GpsFixQuality("INVALID", 0, 0);
            GpsFixQuality.jLC = new GpsFixQuality("NORMAL", 1, 1);
            GpsFixQuality.jLD = new GpsFixQuality("DGPS", 2, 2);
            GpsFixQuality.jLE = new GpsFixQuality("PPS", 3, 3);
            GpsFixQuality.jLF = new GpsFixQuality("RTK", 4, 4);
            GpsFixQuality.jLG = new GpsFixQuality("FRTK", 5, 5);
            GpsFixQuality.jLH = new GpsFixQuality("ESTIMATED", 6, 6);
            GpsFixQuality.jLI = new GpsFixQuality("MANUAL", 7, 7);
            GpsFixQuality.jLJ = new GpsFixQuality("SIMULATED", 8, 8);
            GpsFixQuality.jLK = new GpsFixQuality("INERTIAL", 9, 9);
            GpsFixQuality.jLL = new GpsFixQuality[]{GpsFixQuality.jLB, GpsFixQuality.jLC, GpsFixQuality.jLD, GpsFixQuality.jLE, GpsFixQuality.jLF, GpsFixQuality.jLG, GpsFixQuality.jLH, GpsFixQuality.jLI, GpsFixQuality.jLJ, GpsFixQuality.jLK};
        }

        private GpsFixQuality(String s, int v, int v1) {
        }

        public final int toInt() {
            return this.value;
        }

        public static GpsFixQuality valueOf(int v) {
        }

        public static GpsFixQuality valueOf(String s) {
        }

        public static GpsFixQuality[] values() {
        }
    }

    class SendHandler extends Handler {
        public final Object jLM;
        final RtcmManager jLz;
        private WeakReference mOutCls;

        private SendHandler(RtcmManager rtcmManager0, Looper looper0, RtcmManager rtcmManager1) {
        }

        SendHandler(RtcmManager rtcmManager0, Looper looper0, RtcmManager rtcmManager1, dji.internal.rtk.rtcm.RtcmManager.1 rtcmManager$10) {
        }

        @Override  // android.os.Handler
        public void handleMessage(Message message0) {
        }
    }

    private static final String TAG;
    private byte[] buffer;
    private Context context;
    private int count;
    private boolean eMq;
    private Handler gLq;
    private static final String jKY;
    public static RtcmManager jKZ;
    private static final int jLa;
    private static final int jLb;
    private static final int jLc;
    private static final int jLd;
    private static final int jLe;
    private static final int jLf;
    private static final int jLg;
    private IRtcmControl jLh;
    private RtcmTransfer jLi;
    private volatile int jLj;
    private Handler jLk;
    private long jLl;
    private int jLm;
    private RemoteServiceState jLn;
    private boolean jLo;
    private long jLp;
    private NetworkServiceState jLq;
    private Runnable jLr;
    private List jLs;
    private Runnable jLt;
    private RunningTimeCounter jLu;
    private static final int jLv;
    private static final int jLw;
    private static final int jLx;
    private static final int jLy;
    private long lastTime;

    static {
    }

    public RtcmManager(Context context0) {

        class dji.internal.rtk.rtcm.RtcmManager.2 extends Handler {
            final RtcmManager jLz;

            dji.internal.rtk.rtcm.RtcmManager.2(RtcmManager rtcmManager0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
            }
        }

    }

    private int Hz(int v) {
    }

    private void Wwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    static RemoteServiceState Wwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    @Override  // com.dji.rtk.lib.RtkLib$OnHandleRtcmDataListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(byte[] arr_b, int v) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
        rtcmManager0.dfU();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallbackWith commonCallbacks$CompletionCallbackWith0) {
    }

    static Handler Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    static Runnable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback networkServiceState$Callback0) {
    }

    static NetworkServiceState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteServiceState remoteServiceState0, DJIRTKNetworkServiceError dJIRTKNetworkServiceError0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSystem coordinateSystem0, CompletionCallback commonCallbacks$CompletionCallback0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Callback networkServiceState$Callback0) {
    }

    static long Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0, long v) {
    }

    static RemoteServiceState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0, RemoteServiceState remoteServiceState0) {
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteServiceState remoteServiceState0, RemoteServiceState remoteServiceState1) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0, CompletionCallback commonCallbacks$CompletionCallback0) {
        rtcmManager0.Wwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtcmManager rtcmManager0, RemoteServiceState remoteServiceState0, RemoteServiceState remoteServiceState1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompletionCallback commonCallbacks$CompletionCallback0, DJIRTKNetworkServiceError dJIRTKNetworkServiceError0) {
        DJILog.logWriteD("RtcmManager", "stop []", "RtcmManager");
        DJILog.logSaveStack("RtcmManager", Thread.currentThread(), "RtcmManager");
        this.jLk.removeMessages(1);
        this.jLl = System.currentTimeMillis();
        this.gLq.removeMessages(3);
        this.gLq.removeMessages(4);
        IRtcmControl iRtcmControl0 = this.jLh;
        if(iRtcmControl0 != null) {
            try {
                iRtcmControl0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
                this.jLh.close(this.jLo);
                this.jLh = null;
            }
            catch(Exception exception0) {
                exception0.printStackTrace();
                DJILog.logWriteE("RtcmManager", "close Exception: " + exception0.getMessage(), "RtcmManager");
            }
        }
        if(CommonUtil.isWM247Platform()) {
            RtkLib.getInstance().setOnHandleRtcmDataListener(null);
        }
        this.eMq = false;
        this.jLo = false;
        this.jLp = 0L;
        this.jLn = RemoteServiceState.BROKEN;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.jLn, dJIRTKNetworkServiceError0);
        CallbackThreadMgr.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(commonCallbacks$CompletionCallback0, null);
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl$DRtcmListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteServiceState remoteServiceState0, DJIRTKNetworkServiceError dJIRTKNetworkServiceError0) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl$DRtcmListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteServiceState remoteServiceState0, String s) {
    }

    @Override  // dji.internal.rtk.rtcm.iRtcm.IRtcmControl$DRtcmListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IRtcmPack iRtcmPack0) {
    }

    private void addData(byte[] arr_b, int v, int v1) {
        synchronized(this) {
            this.printRate(v1);
            if(this.jLj + v1 > 0x5000) {
                DJILog.d("RtcmManager", "addData: length > MAX_BUFF_SIZE", new Object[0]);
                return;
            }
            goto label_6;
        }
        return;
        try {
        label_6:
            System.arraycopy(arr_b, v, this.buffer, this.jLj, v1);
            this.jLj += v1;
        }
        catch(Throwable throwable0) {
            throw throwable0;
        }
    }

    private boolean dfR() {
    }

    private void dfS() {
    }

    private boolean dfT() {
    }

    private void dfU() {
    }

    private void dfV() {
    }

    private void dfW() {
    }

    public void dfX() {
    }

    private void dfY() {
    }

    private void dfZ() {
    }

    private void dga() {
    }

    public LocationCoordinate3D dgb() {
    }

    private boolean dgc() {
    }

    private GGALocation dgd() {
    }

    public NetworkServiceState dge() {
    }

    private byte[] getData() {
    }

    public static RtcmManager getInstance() {
    }

    public boolean isRunning() {
    }

    @Override  // dji.sdksharedlib.listener.DJIParamAccessListener
    public void onValueChange(DJISDKCacheKey dJISDKCacheKey0, DJISDKCacheParamValue dJISDKCacheParamValue0, DJISDKCacheParamValue dJISDKCacheParamValue1) {
    }

    private void printRate(int v) {
    }

    class dji.internal.rtk.rtcm.RtcmManager.1 implements Runnable {
        final RtcmManager jLz;

        dji.internal.rtk.rtcm.RtcmManager.1(RtcmManager rtcmManager0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.internal.rtk.rtcm.RtcmManager.3 implements Runnable {
        final RtcmManager jLz;
        int retryTime;

        dji.internal.rtk.rtcm.RtcmManager.3(RtcmManager rtcmManager0) {
        }

        @Override
        public void run() {
        }
    }


    class dji.internal.rtk.rtcm.RtcmManager.4 {
        static final int[] jLA;

        static {
        }
    }

}

