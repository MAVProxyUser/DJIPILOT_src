package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycSetAndGetRedundancyIMUIndex extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CMD_ACTION extends Enum {
        private static final CMD_ACTION[] $VALUES;
        public static final enum CMD_ACTION GET;
        public static final enum CMD_ACTION SET;
        private int mValue;

        static {
        }

        private CMD_ACTION(String s, int v, int v1) {
            super(s, v);
            this.mValue = 0;
            this.mValue = v1;
        }

        public boolean belongs(byte b) {
        }

        public static CMD_ACTION ofValue(byte b) {
        }

        public int value() {
            return this.mValue;
        }

        public static CMD_ACTION valueOf(String s) {
            return (CMD_ACTION)Enum.valueOf(CMD_ACTION.class, s);
        }

        public static CMD_ACTION[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DEVICE_TYPE extends Enum {
        private static final DEVICE_TYPE[] $VALUES;
        public static final enum DEVICE_TYPE IMU;
        private int mValue;

        static {
        }

        private DEVICE_TYPE(String s, int v, int v1) {
        }

        public boolean belongs(byte b) {
            return this.mValue == b;
        }

        public static DEVICE_TYPE ofValue(byte b) {
        }

        public int value() {
        }

        public static DEVICE_TYPE valueOf(String s) {
        }

        public static DEVICE_TYPE[] values() {
            return (DEVICE_TYPE[])DEVICE_TYPE.$VALUES.clone();
        }
    }

    private CMD_ACTION cmdAction;
    private int deviceIndex;
    private DEVICE_TYPE deviceType;
    private static DataFlycSetAndGetRedundancyIMUIndex mInstance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getCurIMUIndex() {
    }

    public static DataFlycSetAndGetRedundancyIMUIndex getInstance() {
    }

    public int getResult() {
        return (int)(((Integer)this.get(3, 1, Integer.class)));
    }

    public DataFlycSetAndGetRedundancyIMUIndex setCmdAction(CMD_ACTION dataFlycSetAndGetRedundancyIMUIndex$CMD_ACTION0) {
    }

    public DataFlycSetAndGetRedundancyIMUIndex setDeviceIndex(int v) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

