package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSingleStabilizationCtrl extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CtrlState extends Enum {
        public static final enum CtrlState OTHER;
        public static final enum CtrlState START;
        public static final enum CtrlState STOP;
        private int data;
        private static final CtrlState[] kFs;

        static {
            CtrlState.STOP = new CtrlState("STOP", 0, 0);
            CtrlState.START = new CtrlState("START", 1, 1);
            CtrlState.OTHER = new CtrlState("OTHER", 2, 8);
            CtrlState.kFs = new CtrlState[]{CtrlState.STOP, CtrlState.START, CtrlState.OTHER};
        }

        private CtrlState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static CtrlState find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static CtrlState valueOf(String s) {
        }

        public static CtrlState[] values() {
        }
    }

    private CtrlState kFr;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }

    public DataSingleStabilizationCtrl tZ(boolean z) {
    }
}

