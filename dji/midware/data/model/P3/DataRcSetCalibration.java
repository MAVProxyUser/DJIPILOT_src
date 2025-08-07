package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcSetCalibration extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class MODE extends Enum {
        public static final enum MODE Disconnect;
        public static final enum MODE Limits;
        public static final enum MODE Middle;
        public static final enum MODE Normal;
        public static final enum MODE OTHER;
        public static final enum MODE Quit;
        public static final enum MODE TimeOut;
        private int data;
        private static final MODE[] kCG;

        static {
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

    private static DataRcSetCalibration kCE;
    private MODE kCF;

    static {
    }

    public DataRcSetCalibration Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MODE dataRcSetCalibration$MODE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public MODE dwK() {
    }

    public static DataRcSetCalibration getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

