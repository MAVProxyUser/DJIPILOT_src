package dji.midware.data.model.P3;

import dji.midware.data.config.P3.DeviceType;
import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataRTKGetSecCode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class NetworkRtkCmdType extends Enum {
        private static final NetworkRtkCmdType[] $VALUES;
        public static final enum NetworkRtkCmdType ACTIVATE_ACCOUNT;
        public static final enum NetworkRtkCmdType ACTIVATE_PLAN_B;
        public static final enum NetworkRtkCmdType DEVICE_BINDING;
        public static final enum NetworkRtkCmdType RENEWAL_ORDER;
        public static final enum NetworkRtkCmdType REQUEST_TO_USE;
        public static final enum NetworkRtkCmdType RESET_DSS;
        public static final enum NetworkRtkCmdType UNKNOWN;
        private final int value;

        static {
        }

        private NetworkRtkCmdType(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        static int access$000(NetworkRtkCmdType dataRTKGetSecCode$NetworkRtkCmdType0) {
            return dataRTKGetSecCode$NetworkRtkCmdType0.value;
        }

        public static NetworkRtkCmdType find(int v) {
        }

        public int value() {
        }

        public static NetworkRtkCmdType valueOf(String s) {
            return (NetworkRtkCmdType)Enum.valueOf(NetworkRtkCmdType.class, s);
        }

        public static NetworkRtkCmdType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class VerificationType extends Enum {
        private static final VerificationType[] $VALUES;
        public static final enum VerificationType COMMON_SEC;
        public static final enum VerificationType COMMON_SIGNATURE;
        public static final enum VerificationType NETWORK_RTK_SEC;
        public static final enum VerificationType PPK_SEC;
        public static final enum VerificationType UNKNOWN;
        private final int value;

        static {
        }

        private VerificationType(String s, int v, int v1) {
            super(s, v);
            this.value = v1;
        }

        private boolean _equals(int v) {
        }

        static int access$100(VerificationType dataRTKGetSecCode$VerificationType0) {
            return dataRTKGetSecCode$VerificationType0.value;
        }

        public static VerificationType find(int v) {
        }

        public int value() {
        }

        public static VerificationType valueOf(String s) {
        }

        public static VerificationType[] values() {
        }
    }

    private static final int DEFAULT_RAW_DATA_LEN;
    private static final int SN_LEN;
    NetworkRtkCmdType cmdType;
    private DeviceType receiver;
    private int receiverId;
    private String serialNumber;
    String userId;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public String getEncSn() {
    }

    public int getEncVersion() {
    }

    public int getSecCodeLength() {
    }

    public byte[] getSecData() {
    }

    public static long getUTCCurrentTimeInSeconds() {
    }

    public VerificationType getVerificationType() {
    }

    public boolean isReturnSuccessfully() {
    }

    public DataRTKGetSecCode setBindingSN(String s) {
    }

    public DataRTKGetSecCode setReceiver(DeviceType deviceType0, int v) {
    }

    public DataRTKGetSecCode setRequestCmdType(NetworkRtkCmdType dataRTKGetSecCode$NetworkRtkCmdType0) {
    }

    public DataRTKGetSecCode setUserId(String s) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

