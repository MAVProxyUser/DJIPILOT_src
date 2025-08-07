package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataMultiRcControlAuthorityLock extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RCAuthLockError extends Enum {
        public static final enum RCAuthLockError DEVICE_LOCKED;
        public static final enum RCAuthLockError OTHER;
        public static final enum RCAuthLockError OWNER_OFFLINE;
        public static final enum RCAuthLockError OWNER_OUT_CONTROL;
        public static final enum RCAuthLockError SUCCESS;
        private static final RCAuthLockError[] kxD;
        private int value;

        static {
            RCAuthLockError.SUCCESS = new RCAuthLockError("SUCCESS", 0, 0);
            RCAuthLockError.OWNER_OFFLINE = new RCAuthLockError("OWNER_OFFLINE", 1, 1);
            RCAuthLockError.DEVICE_LOCKED = new RCAuthLockError("DEVICE_LOCKED", 2, 2);
            RCAuthLockError.OWNER_OUT_CONTROL = new RCAuthLockError("OWNER_OUT_CONTROL", 3, 3);
            RCAuthLockError.OTHER = new RCAuthLockError("OTHER", 4, 0xFF);
            RCAuthLockError.kxD = new RCAuthLockError[]{RCAuthLockError.SUCCESS, RCAuthLockError.OWNER_OFFLINE, RCAuthLockError.DEVICE_LOCKED, RCAuthLockError.OWNER_OUT_CONTROL, RCAuthLockError.OTHER};
        }

        private RCAuthLockError(String s, int v, int v1) {
        }

        private boolean equals(int v) {
        }

        public static RCAuthLockError find(int v) {
        }

        public static RCAuthLockError valueOf(String s) {
        }

        public static RCAuthLockError[] values() {
        }
    }

    static class SingletonHolder {
        private static final DataMultiRcControlAuthorityLock kxE;

        static {
        }

        static DataMultiRcControlAuthorityLock duZ() {
        }
    }

    private boolean jjM;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataMultiRcControlAuthorityLock getInstance() {
    }

    public DataMultiRcControlAuthorityLock sF(boolean z) {
        this.jjM = z;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

