package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataDm385SetParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DM385CmdId extends Enum {
        public static final enum DM385CmdId OTHER;
        public static final enum DM385CmdId SetTransmissionMode;
        private int data;
        private static final DM385CmdId[] kqG;

        static {
        }

        private DM385CmdId(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static DM385CmdId find(int v) {
        }

        public int value() {
        }

        public static DM385CmdId valueOf(String s) {
        }

        public static DM385CmdId[] values() {
        }
    }

    private DM385CmdId kqF;
    private int value;

    public DataDm385SetParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DM385CmdId dataDm385SetParams$DM385CmdId0, int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

