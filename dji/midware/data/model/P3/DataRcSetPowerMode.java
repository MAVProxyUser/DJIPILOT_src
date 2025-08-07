package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetPowerMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIRcPowerMode extends Enum {
        public static final enum DJIRcPowerMode CE;
        public static final enum DJIRcPowerMode FCC;
        public static final enum DJIRcPowerMode OTHER;
        private int data;
        private static final DJIRcPowerMode[] kDx;

        static {
            DJIRcPowerMode.CE = new DJIRcPowerMode("CE", 0, 0);
            DJIRcPowerMode.FCC = new DJIRcPowerMode("FCC", 1, 1);
            DJIRcPowerMode.OTHER = new DJIRcPowerMode("OTHER", 2, 100);
            DJIRcPowerMode.kDx = new DJIRcPowerMode[]{DJIRcPowerMode.CE, DJIRcPowerMode.FCC, DJIRcPowerMode.OTHER};
        }

        private DJIRcPowerMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJIRcPowerMode find(int v) {
        }

        public int value() {
        }

        public static DJIRcPowerMode valueOf(String s) {
        }

        public static DJIRcPowerMode[] values() {
        }
    }

    private static DataRcSetPowerMode kDv;
    private DJIRcPowerMode kDw;

    static {
    }

    public DataRcSetPowerMode() {
        this.kDw = null;
    }

    public DataRcSetPowerMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIRcPowerMode dataRcSetPowerMode$DJIRcPowerMode0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcSetPowerMode getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

