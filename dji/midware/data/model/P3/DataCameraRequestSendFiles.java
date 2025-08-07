package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraRequestSendFiles extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class Error extends Enum {
        private static final Error[] $VALUES;
        public static final enum Error FileNotFound;
        public static final enum Error INVALID_CMD;
        public static final enum Error OTHER;
        private int data;

        static {
            Error.FileNotFound = new Error("FileNotFound", 0, 34);
            Error.INVALID_CMD = new Error("INVALID_CMD", 1, 0xE0);
            Error.OTHER = new Error("OTHER", 2, 100);
            Error.$VALUES = new Error[]{Error.FileNotFound, Error.INVALID_CMD, Error.OTHER};
        }

        private Error(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static Error find(int v) {
            Error dataCameraRequestSendFiles$Error0 = Error.OTHER;
            for(int v1 = 0; v1 < Error.values().length; ++v1) {
                if(Error.values()[v1]._equals(v)) {
                    return Error.values()[v1];
                }
            }
            return dataCameraRequestSendFiles$Error0;
        }

        public int value() {
            return this.data;
        }

        public static Error valueOf(String s) {
        }

        public static Error[] values() {
            return (Error[])Error.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FILE_SELECT_MODE extends Enum {
        private static final FILE_SELECT_MODE[] $VALUES;
        public static final enum FILE_SELECT_MODE CURRENT;
        public static final enum FILE_SELECT_MODE NEXT;
        public static final enum FILE_SELECT_MODE OTHER;
        private int data;

        static {
        }

        private FILE_SELECT_MODE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static FILE_SELECT_MODE find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static FILE_SELECT_MODE valueOf(String s) {
        }

        public static FILE_SELECT_MODE[] values() {
        }
    }

    private static DataCameraRequestSendFiles instance;
    private FILE_SELECT_MODE mode;

    static {
    }

    public DataCameraRequestSendFiles() {
        this.mode = FILE_SELECT_MODE.CURRENT;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraRequestSendFiles getInstance() {
    }

    public DataCameraRequestSendFiles setMode(FILE_SELECT_MODE dataCameraRequestSendFiles$FILE_SELECT_MODE0) {
        this.mode = dataCameraRequestSendFiles$FILE_SELECT_MODE0;
        return this;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

