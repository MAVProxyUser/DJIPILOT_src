package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import dji.midware.liveview.DataStreamSource;

public class DataDm368OnDemandIStatus extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class CmdType extends Enum {
        public static final enum CmdType kpY;
        public static final enum CmdType kpZ;
        private static final CmdType[] kqa;
        private int type;

        static {
        }

        private CmdType(String s, int v, int v1) {
        }

        public int value() {
            return this.type;
        }

        public static CmdType valueOf(String s) {
        }

        public static CmdType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    static final class OnDemandIStatus extends Enum {
        public static final enum OnDemandIStatus kqb;
        public static final enum OnDemandIStatus kqc;
        public static final enum OnDemandIStatus kqd;
        private static final OnDemandIStatus[] kqe;
        private int value;

        static {
        }

        private OnDemandIStatus(String s, int v, int v1) {
        }

        public int value() {
        }

        public static OnDemandIStatus valueOf(String s) {
        }

        public static OnDemandIStatus[] values() {
        }
    }

    private boolean jJt;
    private DeviceType jlp;
    private DataStreamSource kpV;
    private int kpW;
    private boolean kpX;

    public DataDm368OnDemandIStatus LN(int v) {
    }

    public DataDm368OnDemandIStatus Wwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
    }

    public DataDm368OnDemandIStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataStreamSource dataStreamSource0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public DataDm368OnDemandIStatus rZ(boolean z) {
        this.jJt = z;
        return this;
    }

    public DataDm368OnDemandIStatus sa(boolean z) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

