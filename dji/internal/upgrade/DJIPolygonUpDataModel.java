package dji.internal.upgrade;

public class DJIPolygonUpDataModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataUpHttpStatus extends Enum {
        private static final DataUpHttpStatus[] $VALUES;
        public static final enum DataUpHttpStatus OK;
        public static final enum DataUpHttpStatus OTHER;
        int data;
        private static volatile DataUpHttpStatus[] sValues;

        static {
        }

        private DataUpHttpStatus(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
            return this.data == v;
        }

        public static DataUpHttpStatus find(int v) {
        }

        public int value() {
        }

        public static DataUpHttpStatus valueOf(String s) {
        }

        public static DataUpHttpStatus[] values() {
            return (DataUpHttpStatus[])DataUpHttpStatus.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataUpUpdateStatus extends Enum {
        private static final DataUpUpdateStatus[] $VALUES;
        public static final enum DataUpUpdateStatus FORCE_UPDATE;
        public static final enum DataUpUpdateStatus NEED_UPDATE;
        public static final enum DataUpUpdateStatus NO_UPDATE;
        int data;
        private static volatile DataUpUpdateStatus[] sValues;

        static {
        }

        private DataUpUpdateStatus(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static DataUpUpdateStatus find(int v) {
            if(DataUpUpdateStatus.sValues == null) {
                DataUpUpdateStatus.sValues = DataUpUpdateStatus.values();
            }
            DataUpUpdateStatus[] arr_dJIPolygonUpDataModel$DataUpUpdateStatus = DataUpUpdateStatus.sValues;
            for(int v1 = 0; v1 < arr_dJIPolygonUpDataModel$DataUpUpdateStatus.length; ++v1) {
                DataUpUpdateStatus dJIPolygonUpDataModel$DataUpUpdateStatus0 = arr_dJIPolygonUpDataModel$DataUpUpdateStatus[v1];
                if(dJIPolygonUpDataModel$DataUpUpdateStatus0._equals(v)) {
                    return dJIPolygonUpDataModel$DataUpUpdateStatus0;
                }
            }
            return DataUpUpdateStatus.NO_UPDATE;
        }

        public int value() {
        }

        public static DataUpUpdateStatus valueOf(String s) {
            return (DataUpUpdateStatus)Enum.valueOf(DataUpUpdateStatus.class, s);
        }

        public static DataUpUpdateStatus[] values() {
        }
    }

    public String am_data_url;
    public String ecc_data_url;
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

    public static DJIPolygonUpDataModel initByStr(String s, String s1) {
    }

    public boolean isUpdateNeeded() {
    }

    public void reset() {
        this.status = DataUpHttpStatus.OTHER.value();
        this.version = "";
        this.enc_onboard_data_url = "";
        this.eg_data_url = "";
        this.eg_2_data_url = "";
        this.update = false;
        this.file_size = 0L;
        this.isDownloaded = false;
    }
}

