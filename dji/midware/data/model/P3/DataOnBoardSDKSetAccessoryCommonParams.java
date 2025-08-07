package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public abstract class DataOnBoardSDKSetAccessoryCommonParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class AccessoryType extends Enum {
        public static final enum AccessoryType NAVIGATION_LED;
        public static final enum AccessoryType SEARCHLIGHT_LED;
        public static final enum AccessoryType SPEAKER;
        private static final AccessoryType[] kyO;
        private final int mValue;

        static {
        }

        private AccessoryType(String s, int v, int v1) {
        }

        public int value() {
        }

        public static AccessoryType valueOf(String s) {
        }

        public static AccessoryType[] values() {
        }
    }

    private DeviceType jlp;
    protected AccessoryType kyK;
    protected int kyL;
    private int kyM;
    private byte[] kyN;

    public DataOnBoardSDKSetAccessoryCommonParams(AccessoryType dataOnBoardSDKSetAccessoryCommonParams$AccessoryType0) {
    }

    protected abstract DataOnBoardSDKSetAccessoryCommonParams Od(int arg1);

    public void Wwwwwwwwwwwww(DeviceType deviceType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    protected abstract byte[] dvG();

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

