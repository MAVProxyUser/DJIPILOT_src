package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataAppOperation extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class APP_OPERATION_ID extends Enum {
        public static final enum APP_OPERATION_ID OTHER;
        public static final enum APP_OPERATION_ID SET_HOMEPOINT_TYPE_AIRCRAFT;
        public static final enum APP_OPERATION_ID SET_HOMEPOINT_TYPE_MOBILE;
        public static final enum APP_OPERATION_ID SET_HOMEPOINT_TYPE_RC;
        public static final enum APP_OPERATION_ID SET_HOMEPOINT_TYPE_STOPTRACKING;
        public static final enum APP_OPERATION_ID SET_HOMEPOINT_TYPE_TRACKING;
        public static final enum APP_OPERATION_ID SPECIAL_CMD_GOHOME;
        public static final enum APP_OPERATION_ID SPECIAL_CMD_STOPHOME;
        private int data;
        private static final APP_OPERATION_ID[] kih;

        static {
        }

        private APP_OPERATION_ID(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static APP_OPERATION_ID find(int v) {
        }

        public int value() {
        }

        public static APP_OPERATION_ID valueOf(String s) {
        }

        public static APP_OPERATION_ID[] values() {
            return (APP_OPERATION_ID[])APP_OPERATION_ID.kih.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class APP_OPERATION_STATE extends Enum {
        public static final enum APP_OPERATION_STATE ACK_FAILED;
        public static final enum APP_OPERATION_STATE ACK_SUCCESS;
        public static final enum APP_OPERATION_STATE NORMAL;
        public static final enum APP_OPERATION_STATE OTHER;
        public static final enum APP_OPERATION_STATE SEND;
        private int data;
        private static final APP_OPERATION_STATE[] kii;

        static {
        }

        private APP_OPERATION_STATE(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static APP_OPERATION_STATE find(int v) {
            APP_OPERATION_STATE dataAppOperation$APP_OPERATION_STATE0 = APP_OPERATION_STATE.OTHER;
            for(int v1 = 0; v1 < APP_OPERATION_STATE.values().length; ++v1) {
                if(APP_OPERATION_STATE.values()[v1]._equals(v)) {
                    return APP_OPERATION_STATE.values()[v1];
                }
            }
            return dataAppOperation$APP_OPERATION_STATE0;
        }

        public int value() {
        }

        public static APP_OPERATION_STATE valueOf(String s) {
            return (APP_OPERATION_STATE)Enum.valueOf(APP_OPERATION_STATE.class, s);
        }

        public static APP_OPERATION_STATE[] values() {
        }
    }

    public int kif;
    public APP_OPERATION_STATE kig;
    public static final int length;

    public DataAppOperation(boolean z) {
        super(z);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, APP_OPERATION_STATE dataAppOperation$APP_OPERATION_STATE0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, APP_OPERATION_STATE dataAppOperation$APP_OPERATION_STATE0, boolean z) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FLYC_COMMAND dataFlycFunctionControl$FLYC_COMMAND0, APP_OPERATION_STATE dataAppOperation$APP_OPERATION_STATE0) {
        this.kif = dataFlycFunctionControl$FLYC_COMMAND0.value();
        this.kig = dataAppOperation$APP_OPERATION_STATE0;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public byte[] getRecData() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setRecData(byte[] arr_b) {
    }
}

