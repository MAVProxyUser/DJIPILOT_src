package dji.data.upgrade.interfaces;

import java.util.List;

public interface DJIDataUpgradeListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataFailReason extends Enum {
        public static final enum DataFailReason ALL_FLOW_TIMEOUT;
        public static final enum DataFailReason DownloadErr;
        public static final enum DataFailReason LowPower;
        public static final enum DataFailReason NetWorkErr;
        public static final enum DataFailReason NotConnectUav;
        public static final enum DataFailReason NotSupport;
        public static final enum DataFailReason PathNotAvailable;
        public static final enum DataFailReason SignErr;
        public static final enum DataFailReason Upload;
        public static final enum DataFailReason UploadOverErr;
        private static final DataFailReason[] iTX;

        static {
        }

        private DataFailReason(String s, int v) {
        }

        public static DataFailReason valueOf(String s) {
        }

        public static DataFailReason[] values() {
            return (DataFailReason[])DataFailReason.iTX.clone();
        }
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, List arg2, int arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataFailReason arg1);

    void aSv();

    void aSw();

    void aSx();

    void gS(boolean arg1);

    void onStart();

    void onSuccess();

    void qd(int arg1);

    void qe(int arg1);
}

