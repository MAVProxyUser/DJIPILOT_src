package dji.data.upgrade.models;

public class DJIUpDataModel {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DataUpHttpStatus extends Enum {
        public static final enum DataUpHttpStatus NEED_UPDATE;
        public static final enum DataUpHttpStatus NOTE_NEED_UPDATE;
        public static final enum DataUpHttpStatus OTHER;
        public static final enum DataUpHttpStatus PARAM_WRONG;
        public static final enum DataUpHttpStatus SIGN_WRONG;
        int data;
        private static volatile DataUpHttpStatus[] iVc;
        private static final DataUpHttpStatus[] iVd;

        static {
            DataUpHttpStatus.NEED_UPDATE = new DataUpHttpStatus("NEED_UPDATE", 0, 0);
            DataUpHttpStatus.NOTE_NEED_UPDATE = new DataUpHttpStatus("NOTE_NEED_UPDATE", 1, 1);
            DataUpHttpStatus.SIGN_WRONG = new DataUpHttpStatus("SIGN_WRONG", 2, 400);
            DataUpHttpStatus.PARAM_WRONG = new DataUpHttpStatus("PARAM_WRONG", 3, 101);
            DataUpHttpStatus.OTHER = new DataUpHttpStatus("OTHER", 4, 0xFF);
            DataUpHttpStatus.iVd = new DataUpHttpStatus[]{DataUpHttpStatus.NEED_UPDATE, DataUpHttpStatus.NOTE_NEED_UPDATE, DataUpHttpStatus.SIGN_WRONG, DataUpHttpStatus.PARAM_WRONG, DataUpHttpStatus.OTHER};
            DataUpHttpStatus.iVc = null;
        }

        private DataUpHttpStatus(String s, int v, int v1) {
        }

        private boolean _equals(int v) {
        }

        public static DataUpHttpStatus find(int v) {
        }

        public int value() {
        }

        public static DataUpHttpStatus valueOf(String s) {
        }

        public static DataUpHttpStatus[] values() {
        }
    }

    public String eg_2_url;
    public String eg_url;
    public long file_size;
    public boolean isDownloaded;
    public String onboard_url;
    public String savePath;
    public String sign;
    public int status;
    public boolean update;
    public String url;
    public String version;

    public void fitPolygonUpDataModel(DJIPolygonUpDataModel dJIPolygonUpDataModel0) {
    }

    private int fitStatus(DJIPolygonUpDataModel dJIPolygonUpDataModel0) {
    }

    public boolean isStatusValid() {
    }

    public static boolean needForceUpdate(DJIUpDataModel dJIUpDataModel0) {
    }

    public static boolean needUp(DJIUpDataModel dJIUpDataModel0) {
    }

    public boolean needUp() {
        return (this.status == 0 || (this.update)) && this.url != null;
    }

    public void reset() {
    }
}

