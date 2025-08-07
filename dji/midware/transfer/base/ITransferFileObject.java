package dji.midware.transfer.base;

public interface ITransferFileObject {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CommonTransferFileType extends Enum {
        public static final enum CommonTransferFileType AUDIO;
        public static final enum CommonTransferFileType FIRMWARE;
        public static final enum CommonTransferFileType OTHER;
        public static final enum CommonTransferFileType PANORAMA;
        public static final enum CommonTransferFileType QUICK_SHOT;
        private static final CommonTransferFileType[] llG;
        private final int mValue;

        static {
            CommonTransferFileType.FIRMWARE = new CommonTransferFileType("FIRMWARE", 0, 1);
            CommonTransferFileType.PANORAMA = new CommonTransferFileType("PANORAMA", 1, 2);
            CommonTransferFileType.QUICK_SHOT = new CommonTransferFileType("QUICK_SHOT", 2, 3);
            CommonTransferFileType.AUDIO = new CommonTransferFileType("AUDIO", 3, 4);
            CommonTransferFileType.OTHER = new CommonTransferFileType("OTHER", 4, 0xFF);
            CommonTransferFileType.llG = new CommonTransferFileType[]{CommonTransferFileType.FIRMWARE, CommonTransferFileType.PANORAMA, CommonTransferFileType.QUICK_SHOT, CommonTransferFileType.AUDIO, CommonTransferFileType.OTHER};
        }

        private CommonTransferFileType(String s, int v, int v1) {
        }

        public int value() {
            return this.mValue;
        }

        public static CommonTransferFileType valueOf(String s) {
        }

        public static CommonTransferFileType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CommonTransferProtocolType extends Enum {
        public static final enum CommonTransferProtocolType OTHER;
        public static final enum CommonTransferProtocolType PROTOCOL_1;
        public static final enum CommonTransferProtocolType PROTOCOL_2;
        private static final CommonTransferProtocolType[] llH;
        private final int mValue;

        static {
        }

        private CommonTransferProtocolType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.mValue == v;
        }

        public static CommonTransferProtocolType find(int v) {
        }

        public int value() {
        }

        public static CommonTransferProtocolType valueOf(String s) {
        }

        public static CommonTransferProtocolType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class CommonTransferVerifyType extends Enum {
        public static final enum CommonTransferVerifyType CRC16;
        public static final enum CommonTransferVerifyType CRC32;
        public static final enum CommonTransferVerifyType MD5;
        public static final enum CommonTransferVerifyType OTHER;
        private static final CommonTransferVerifyType[] llI;
        private final int mValue;

        static {
            CommonTransferVerifyType.MD5 = new CommonTransferVerifyType("MD5", 0, 1);
            CommonTransferVerifyType.CRC16 = new CommonTransferVerifyType("CRC16", 1, 2);
            CommonTransferVerifyType.CRC32 = new CommonTransferVerifyType("CRC32", 2, 3);
            CommonTransferVerifyType.OTHER = new CommonTransferVerifyType("OTHER", 3, 0xFF);
            CommonTransferVerifyType.llI = new CommonTransferVerifyType[]{CommonTransferVerifyType.MD5, CommonTransferVerifyType.CRC16, CommonTransferVerifyType.CRC32, CommonTransferVerifyType.OTHER};
        }

        private CommonTransferVerifyType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static CommonTransferVerifyType find(int v) {
            CommonTransferVerifyType iTransferFileObject$CommonTransferVerifyType0 = CommonTransferVerifyType.OTHER;
            for(int v1 = 0; v1 < CommonTransferVerifyType.values().length; ++v1) {
                if(CommonTransferVerifyType.values()[v1]._equals(v)) {
                    return CommonTransferVerifyType.values()[v1];
                }
            }
            return iTransferFileObject$CommonTransferVerifyType0;
        }

        public int value() {
        }

        public static CommonTransferVerifyType valueOf(String s) {
        }

        public static CommonTransferVerifyType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TransferCmdType extends Enum {
        public static final enum TransferCmdType DATA;
        public static final enum TransferCmdType DATA_EXTENDED;
        public static final enum TransferCmdType REAL_TIME_DATA;
        public static final enum TransferCmdType REQUEST;
        public static final enum TransferCmdType VERIFY;
        private static final TransferCmdType[] llJ;
        private final int mValue;

        static {
        }

        private TransferCmdType(String s, int v, int v1) {
            super(s, v);
            this.mValue = v1;
        }

        public int value() {
        }

        public static TransferCmdType valueOf(String s) {
        }

        public static TransferCmdType[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TransferErrorCode extends Enum {
        public static final enum TransferErrorCode FILE_VERIFY_ERROR;
        public static final enum TransferErrorCode FILE_WRITE_ERROR;
        public static final enum TransferErrorCode OTHER;
        public static final enum TransferErrorCode SDCARD_NON;
        public static final enum TransferErrorCode SDCARD_NOT_ENOUGH;
        public static final enum TransferErrorCode SUCCESS;
        private static final TransferErrorCode[] llK;
        private final int mValue;

        static {
        }

        private TransferErrorCode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TransferErrorCode find(int v) {
        }

        public int value() {
        }

        public static TransferErrorCode valueOf(String s) {
        }

        public static TransferErrorCode[] values() {
            return (TransferErrorCode[])TransferErrorCode.llK.clone();
        }
    }

}

