package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public abstract class DataCommonDataLocker extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataLockerCmdType extends Enum {
        public static final enum DataLockerCmdType CHANGE_SECURITY_CODE;
        public static final enum DataLockerCmdType CLEAR_SECURITY_CODE;
        public static final enum DataLockerCmdType ENABLE_DATA_LOCKER;
        public static final enum DataLockerCmdType FORMATING;
        public static final enum DataLockerCmdType REQUEST_FORMAT_STATE;
        public static final enum DataLockerCmdType REQUEST_STATUS;
        public static final enum DataLockerCmdType REQUEST_VERSION;
        public static final enum DataLockerCmdType RESETTING;
        public static final enum DataLockerCmdType UNKNOWN;
        public static final enum DataLockerCmdType VERIFYING;
        public static final enum DataLockerCmdType VERIFY_SECURITY_CODE;
        private static final DataLockerCmdType[] koP;
        private final int mValue;

        static {
        }

        private DataLockerCmdType(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static DataLockerCmdType find(int v) {
        }

        public int value() {
        }

        public static DataLockerCmdType valueOf(String s) {
            return (DataLockerCmdType)Enum.valueOf(DataLockerCmdType.class, s);
        }

        public static DataLockerCmdType[] values() {
        }
    }

    protected final String TAG;
    protected final DataLockerCmdType koO;
    protected int mReceiveId;
    protected DeviceType mReceiveType;

    protected DataCommonDataLocker(DataLockerCmdType dataCommonDataLocker$DataLockerCmdType0) {
    }

    public DataCommonDataLocker Lr(int v) {
    }

    public DataCommonDataLocker Wwwwwwwwwwwwwwwwwwwwwwww(DeviceType deviceType0) {
        this.mReceiveType = deviceType0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

