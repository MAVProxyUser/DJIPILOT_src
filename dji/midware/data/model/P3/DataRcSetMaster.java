package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetMaster extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MODE extends Enum {
        public static final enum MODE Master;
        public static final enum MODE OTHER;
        public static final enum MODE Slave;
        private int data;
        private static final MODE[] kDo;

        static {
            MODE.Master = new MODE("Master", 0, 0);
            MODE.Slave = new MODE("Slave", 1, 1);
            MODE.OTHER = new MODE("OTHER", 2, 6);
            MODE.kDo = new MODE[]{MODE.Master, MODE.Slave, MODE.OTHER};
        }

        private MODE(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static MODE find(int v) {
        }

        public int value() {
        }

        public static MODE valueOf(String s) {
        }

        public static MODE[] values() {
        }
    }

    private static DataRcSetMaster kDm;
    private MODE kDn;

    static {
    }

    public DataRcSetMaster Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataRcSetMaster$MODE0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIDataCallBack dJIDataCallBack0, int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcSetMaster getInstance() {
        DataRcSetMaster dataRcSetMaster0;
        Class class0 = DataRcSetMaster.class;
        synchronized(class0) {
            if(DataRcSetMaster.kDm == null) {
                DataRcSetMaster.kDm = new DataRcSetMaster();
            }
            dataRcSetMaster0 = DataRcSetMaster.kDm;
        }
        return dataRcSetMaster0;
    }

    public MODE getMode() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

