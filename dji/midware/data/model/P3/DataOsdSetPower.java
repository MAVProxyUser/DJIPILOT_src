package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataOsdSetPower extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class POWER_TYPE extends Enum {
        public static final enum POWER_TYPE AWEAK;
        public static final enum POWER_TYPE NOT_CHANGE;
        public static final enum POWER_TYPE OTHER;
        public static final enum POWER_TYPE POWER_OFF;
        public static final enum POWER_TYPE RESET;
        public static final enum POWER_TYPE SLEEP;
        private int data;
        private static final POWER_TYPE[] kzW;

        static {
        }

        private POWER_TYPE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static POWER_TYPE find(int v) {
        }

        public int value() {
        }

        public static POWER_TYPE valueOf(String s) {
            return (POWER_TYPE)Enum.valueOf(POWER_TYPE.class, s);
        }

        public static POWER_TYPE[] values() {
        }
    }

    private static DataOsdSetPower kzU;
    private POWER_TYPE kzV;

    static {
    }

    public DataOsdSetPower Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(POWER_TYPE dataOsdSetPower$POWER_TYPE0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataOsdSetPower getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

