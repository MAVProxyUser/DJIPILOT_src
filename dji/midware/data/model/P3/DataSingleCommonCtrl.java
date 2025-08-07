package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataSingleCommonCtrl extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CtrlState extends Enum {
        public static final enum CtrlState NORMAL;
        public static final enum CtrlState OTHER;
        public static final enum CtrlState STOP;
        private int data;
        private static final CtrlState[] kET;

        static {
        }

        private CtrlState(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CtrlState find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static CtrlState valueOf(String s) {
            return (CtrlState)Enum.valueOf(CtrlState.class, s);
        }

        public static CtrlState[] values() {
        }
    }

    private CtrlState kES;

    public DataSingleCommonCtrl Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CtrlState dataSingleCommonCtrl$CtrlState0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

