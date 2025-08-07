package dji.pilot.flyforbid;

import android.content.Context;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.midware.data.forbid.FlyForbidProtocol.DJIWarningAreaState;
import dji.midware.data.forbid.NewNfzDesc;
import dji.midware.data.model.P3.DataFlycGetPushForbidStatus;
import dji.midware.data.model.P3.DataOsdGetPushCommon.MotorStartFailedCause;
import dji.midware.data.model.P3.DataOsdGetPushCommon;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class FlyfrbTipEventManager {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NearByAreaState extends Enum {
        public static final enum NearByAreaState MULTI_TYPE;
        public static final enum NearByAreaState ONLY_AUTH_ALL_HAVE_LICENSE;
        public static final enum NearByAreaState ONLY_AUTH_NOT_ALL_HAVE_LICENSE;
        public static final enum NearByAreaState ONLY_LIMIT;
        public static final enum NearByAreaState ONLY_LIMIT_HEIGHT;
        public static final enum NearByAreaState OTHER;
        private static final NearByAreaState[] lwD;

        static {
        }

        private NearByAreaState(String s, int v) {
        }

        public static NearByAreaState valueOf(String s) {
            return (NearByAreaState)Enum.valueOf(NearByAreaState.class, s);
        }

        public static NearByAreaState[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NewFlyFrbUIAction extends Enum {
        public static final enum NewFlyFrbUIAction ACTION_UNKNOWN;
        public static final enum NewFlyFrbUIAction FLY_TOUCH_AUTHORIZE_HAS_LICENSE;
        public static final enum NewFlyFrbUIAction IN_AUTHORIZE_HAS_LICENSE;
        public static final enum NewFlyFrbUIAction IN_AUTHORIZE_HAS_NO_LICENSE;
        public static final enum NewFlyFrbUIAction NEAR_AUTHORIZE_HAS_LICENSE;
        public static final enum NewFlyFrbUIAction NEAR_AUTHORIZE_HAS_NO_LICENSE;
        public static final enum NewFlyFrbUIAction NEAR_LIMIT;
        public static final enum NewFlyFrbUIAction NEAR_LIMIT_HEIGHT;
        public static final enum NewFlyFrbUIAction NEAR_MULTI_LIMIT_TYPE;
        public static final enum NewFlyFrbUIAction NEAR_SPECIAL_WARNING;
        public static final enum NewFlyFrbUIAction OUTSIDE_WHITE_LIST_AREA;
        public static final enum NewFlyFrbUIAction SEEM_IN_AUTHORIZE_HAS_NO_LICENSE;
        public static final enum NewFlyFrbUIAction WARN_IN_LIMIT;
        public static final enum NewFlyFrbUIAction WARN_SEEM_IN_LIMIT;
        public static final enum NewFlyFrbUIAction WARN_UAV_SEEM_IN_LIMIT;
        private static volatile NewFlyFrbUIAction[] lwE;
        private static final NewFlyFrbUIAction[] lwF;
        private int mValue;

        static {
        }

        private NewFlyFrbUIAction(String s, int v, int v1) {
        }

        public int getValue() {
            return this.mValue;
        }

        public static NewFlyFrbUIAction ofValue(int v) {
        }

        public static NewFlyFrbUIAction valueOf(String s) {
        }

        public static NewFlyFrbUIAction[] values() {
            return (NewFlyFrbUIAction[])NewFlyFrbUIAction.lwF.clone();
        }
    }

    private MotorStartFailedCause curMotorStartFailedCause;
    private double dHO;
    private double lvE;
    private static final int lvn;
    private static final int lvq;
    private AtomicBoolean lvs;
    private boolean lvt;
    private double lwA;
    private double lwB;
    private int lwv;
    private DJIWarningAreaState lww;
    private String lwx;
    private int lwy;
    private int lwz;
    private Context mContext;
    private DJIWarningAreaState mCurWarningState;
    private Handler mHandler;

    public FlyfrbTipEventManager(Context context0, Looper looper0) {

        class dji.pilot.flyforbid.FlyfrbTipEventManager.1 implements Handler.Callback {
            final FlyfrbTipEventManager lwC;

            dji.pilot.flyforbid.FlyfrbTipEventManager.1() {
                FlyfrbTipEventManager.this = flyfrbTipEventManager0;
                super();
            }

            @Override  // android.os.Handler$Callback
            public boolean handleMessage(Message message0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotorStartFailedCause dataOsdGetPushCommon$MotorStartFailedCause0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MotorStartFailedCause dataOsdGetPushCommon$MotorStartFailedCause0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyfrbTipEventManager flyfrbTipEventManager0) {
    }

    public int dKF() {
    }

    public void dKN() {
    }

    public void dKO() {
    }

    public static boolean dKP() {
        return DataFlycGetPushForbidStatus.getInstance().getVersion() > 0;
    }

    public static NewNfzDesc dKQ() {
    }

    private void dKR() {
    }

    private NearByAreaState ge(List list0) {
    }

    public void onEvent3BackgroundThread(DataFlycGetPushForbidStatus dataFlycGetPushForbidStatus0) {
    }

    @Subscribe(threadMode = ThreadMode.ASYNC)
    public void onEvent3BackgroundThread(DataOsdGetPushCommon dataOsdGetPushCommon0) {
        if(this.lvs.compareAndSet(false, true)) {
            this.dHO = dataOsdGetPushCommon0.getLatitude();
            this.lvE = dataOsdGetPushCommon0.getLongitude();
            if(FlyfrbTipEventManager.dKP()) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdGetPushCommon0.getMotorFailedCause(), dataOsdGetPushCommon0.isMotorUp());
            }
            else {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataOsdGetPushCommon0.getMotorFailedCause(), dataOsdGetPushCommon0.isMotorUp());
            }
            this.lvs.set(false);
        }
    }

    private void zN(String s) {
    }
}

