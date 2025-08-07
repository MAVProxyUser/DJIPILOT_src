package dji.data.upgrade.models;

public class DJIPolygonUpDataModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataUpHttpStatus extends Enum {
        public static final enum DataUpHttpStatus OK;
        public static final enum DataUpHttpStatus OTHER;
        int data;
        private static volatile DataUpHttpStatus[] iUY;
        private static final DataUpHttpStatus[] iUZ;

        static {
        }

        private DataUpHttpStatus(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        private boolean _equals(int v) {
        }

        public static DataUpHttpStatus find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static DataUpHttpStatus valueOf(String s) {
        }

        public static DataUpHttpStatus[] values() {
            return (DataUpHttpStatus[])DataUpHttpStatus.iUZ.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataUpUpdateStatus extends Enum {
        public static final enum DataUpUpdateStatus FORCE_UPDATE;
        public static final enum DataUpUpdateStatus NEED_UPDATE;
        public static final enum DataUpUpdateStatus NO_UPDATE;
        int data;
        private static volatile DataUpUpdateStatus[] iVa;
        private static final DataUpUpdateStatus[] iVb;

        static {
        }

        private DataUpUpdateStatus(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static DataUpUpdateStatus find(int v) {
        }

        public int value() {
        }

        public static DataUpUpdateStatus valueOf(String s) {
        }

        public static DataUpUpdateStatus[] values() {
        }
    }

    public String eg_2_data_url;
    public String eg_data_url;
    public String enc_app_data_url;
    public String enc_onboard_data_url;
    public long file_size;
    public boolean isDownloaded;
    public boolean needUpdate;
    public String savePath;
    public int status;
    public boolean update;
    public String version;

    public void calculateNeedUpdate(String s, String s1) {
    }

    public void reset() {
    }
}

