package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataAppSetDebugLog extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Action extends Enum {
        public static final enum Action RESET;
        public static final enum Action SET;
        public static final enum Action START;
        public static final enum Action STOP;
        private static final Action[] kiw;
        public int value;

        static {
        }

        private Action(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        public int value() {
        }

        public static Action valueOf(String s) {
        }

        public static Action[] values() {
        }
    }

    private int cgy;
    private Action kiu;
    private LogItemDesc kiv;
    private int mIndex;
    private int mReceiverId;
    private DeviceType mReceiverType;

    public DataAppSetDebugLog IX(int v) {
    }

    public DataAppSetDebugLog IY(int v) {
        this.cgy = v;
        return this;
    }

    public DataAppSetDebugLog IZ(int v) {
    }

    public DataAppSetDebugLog Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    public DataAppSetDebugLog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogItemDesc dataAppPushLogItems$LogItemDesc0) {
        this.kiv = dataAppPushLogItems$LogItemDesc0;
        return this;
    }

    public DataAppSetDebugLog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Action dataAppSetDebugLog$Action0) {
        this.kiu = dataAppSetDebugLog$Action0;
        return this;
    }

    public DeviceType dhr() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int dqy() {
    }

    public int getReceiverId() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public DataBase setReceiverId(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

