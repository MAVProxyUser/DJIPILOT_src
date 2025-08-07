package dji.dbox.upgrade.p4.statemachine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import dji.log.DJILog;
import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.model.P3.DataUpgradeSelfRequest.SelfState;
import dji.midware.data.model.P3.DataUpgradeSelfRequest;
import dji.midware.data.model.P3.DataUpgradeSelfResponse.ControlCmd;
import dji.midware.data.model.P3.DataUpgradeSelfResponse;
import dji.midware.data.packages.P3.Pack;
import dji.midware.util.DJIEventBusUtil;
import dji.publics.DJIObject.DJIObject;
import java.util.Map;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

public class DJICompatibilityUpgradeManager extends DJIObject {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CompatibilityState extends Enum {
        public static final enum CompatibilityState CANCEL;
        public static final enum CompatibilityState CHECKING;
        public static final enum CompatibilityState CONFIRM;
        public static final enum CompatibilityState FINISH;
        public static final enum CompatibilityState FORCE;
        public static final enum CompatibilityState IDLE;
        public static final enum CompatibilityState NEED;
        private static final CompatibilityState[] iXL;

        static {
        }

        private CompatibilityState(String s, int v) {
        }

        public static CompatibilityState valueOf(String s) {
        }

        public static CompatibilityState[] values() {
            return (CompatibilityState[])CompatibilityState.iXL.clone();
        }
    }

    public static final class RequestDevice {
        private DeviceType deviceType;
        private boolean dkS;
        private int senderId;

        public RequestDevice(DeviceType deviceType0, int v, boolean z) {
        }

        public boolean anL() {
        }

        public boolean cPG() {
        }

        @Override
        public boolean equals(Object object0) {
        }

        @Override
        public int hashCode() {
        }

        @Override
        public String toString() {
        }
    }

    public interface UpgradeSelfCallback {
        void needUpgradeSelf(CompatibilityState arg1, RequestDevice arg2);
    }

    private static final String TAG;
    private static final int iXC;
    private static final int iXD;
    private UpgradeSelfCallback iXE;
    private Map iXF;
    private CompatibilityState iXG;
    private int iXH;
    private Handler iXI;

    static {
        DJICompatibilityUpgradeManager.TAG = DJICompatibilityUpgradeManager.class.getSimpleName();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
        DJILog.logWriteD(DJICompatibilityUpgradeManager.TAG, "cancelUpgrade" + dJICompatibilityUpgradeManager$RequestDevice0, "FirmwareUpgrade");
        if(this.iXF.get(dJICompatibilityUpgradeManager$RequestDevice0) == null) {
            DJILog.logWriteD(DJICompatibilityUpgradeManager.TAG, "cancelUpgrade pack not found", "FirmwareUpgrade");
        }
        else {
            Pack pack0 = (Pack)this.iXF.get(dJICompatibilityUpgradeManager$RequestDevice0);
            DJILog.logWriteD(DJICompatibilityUpgradeManager.TAG, "last pack=" + pack0.senderType + " id=" + pack0.senderId + " seq=" + pack0.seq, "FirmwareUpgrade");
            new DataUpgradeSelfResponse().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ControlCmd.UNDO).PY(pack0.receiverId).Wwwwwwwwww(DeviceType.find(pack0.senderType)).PW(pack0.senderId).PX(pack0.seq).start();
            if(this.iXG == CompatibilityState.NEED || this.iXG == CompatibilityState.FORCE) {
                this.iXG = CompatibilityState.CANCEL;
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iXG, null);
                return;
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompatibilityState dJICompatibilityUpgradeManager$CompatibilityState0, RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
        UpgradeSelfCallback dJICompatibilityUpgradeManager$UpgradeSelfCallback0 = this.iXE;
        if(dJICompatibilityUpgradeManager$UpgradeSelfCallback0 != null) {
            dJICompatibilityUpgradeManager$UpgradeSelfCallback0.needUpgradeSelf(dJICompatibilityUpgradeManager$CompatibilityState0, dJICompatibilityUpgradeManager$RequestDevice0);
        }
    }

    static CompatibilityState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICompatibilityUpgradeManager dJICompatibilityUpgradeManager0) {
    }

    static CompatibilityState Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICompatibilityUpgradeManager dJICompatibilityUpgradeManager0, CompatibilityState dJICompatibilityUpgradeManager$CompatibilityState0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICompatibilityUpgradeManager dJICompatibilityUpgradeManager0, CompatibilityState dJICompatibilityUpgradeManager$CompatibilityState0, RequestDevice dJICompatibilityUpgradeManager$RequestDevice0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelfState dataUpgradeSelfRequest$SelfState0, DataUpgradeSelfRequest dataUpgradeSelfRequest0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Pack pack0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeSelfCallback dJICompatibilityUpgradeManager$UpgradeSelfCallback0) {
    }

    public CompatibilityState cPC() {
    }

    public void cPD() {
    }

    private void cPE() {
        this.iXI.removeMessages(1);
        this.iXI.sendEmptyMessageDelayed(1, 6L);
    }

    public boolean cPF() {
        return this.iXG == CompatibilityState.FINISH || this.iXG == CompatibilityState.CHECKING;
    }

    @Override  // dji.publics.DJIObject.DJIObject
    public void onCreate() {

        class dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.1 extends Handler {
            final DJICompatibilityUpgradeManager iXJ;

            dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.1(DJICompatibilityUpgradeManager dJICompatibilityUpgradeManager0, Looper looper0) {
            }

            @Override  // android.os.Handler
            public void handleMessage(Message message0) {
                super.handleMessage(message0);
                if(message0.what == 1) {
                    DJICompatibilityUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iXJ, CompatibilityState.IDLE);
                    CompatibilityState dJICompatibilityUpgradeManager$CompatibilityState0 = DJICompatibilityUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iXJ);
                    DJICompatibilityUpgradeManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iXJ, dJICompatibilityUpgradeManager$CompatibilityState0, null);
                }
            }
        }

    }

    @Override  // dji.publics.DJIObject.DJIObject
    public void onDestroy() {
        DJIEventBusUtil.fj(this);
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public void onEvent3BackgroundThread(DataUpgradeSelfRequest dataUpgradeSelfRequest0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataUpgradeSelfRequest0.dxt(), dataUpgradeSelfRequest0);
        if(this.iXG != CompatibilityState.FINISH && this.iXG != CompatibilityState.CHECKING) {
            DJILog.logWriteD(DJICompatibilityUpgradeManager.TAG, "收到一致性升级推送 senderId=" + dataUpgradeSelfRequest0.getSenderDeviceId() + " " + dataUpgradeSelfRequest0.getSenderDeviceType() + " force=" + dataUpgradeSelfRequest0.anL() + " seq=" + dataUpgradeSelfRequest0.getSeq() + " receiveId=" + dataUpgradeSelfRequest0.getPack().senderId, "FirmwareUpgrade");
            RequestDevice dJICompatibilityUpgradeManager$RequestDevice0 = new RequestDevice(dataUpgradeSelfRequest0.getSenderDeviceType(), dataUpgradeSelfRequest0.getSenderDeviceId(), dataUpgradeSelfRequest0.anL());
            this.iXF.put(dJICompatibilityUpgradeManager$RequestDevice0, dataUpgradeSelfRequest0.getPack());
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iXG, dJICompatibilityUpgradeManager$RequestDevice0);
            return;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iXG, null);
    }

    class dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.2 {
        static final int[] iXK;

        static {
            dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.2.iXK = new int[SelfState.values().length];
            try {
                dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.2.iXK[SelfState.NEED.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.2.iXK[SelfState.FORCE.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.2.iXK[SelfState.H22_FORCE.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.2.iXK[SelfState.CHECKING.ordinal()] = 4;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.2.iXK[SelfState.FINISH_CHECKING.ordinal()] = 5;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

