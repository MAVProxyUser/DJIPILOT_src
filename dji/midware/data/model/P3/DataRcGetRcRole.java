package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRcGetRcRole extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RcRole extends Enum {
        private static final RcRole[] $VALUES;
        public static final enum RcRole MAIN_CONTROL;
        public static final enum RcRole MAIN_CONTROL_SUB;
        public static final enum RcRole OTHER;
        public static final enum RcRole SLAVE_CONTROL;
        public static final enum RcRole SLAVE_CONTROL_SUB;
        private int data;

        static {
        }

        private RcRole(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static RcRole find(int v) {
        }

        public int value() {
        }

        public static RcRole valueOf(String s) {
        }

        public static RcRole[] values() {
        }
    }

    private static DataRcGetRcRole instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataRcGetRcRole getInstance() {
    }

    public RcRole getRole() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

