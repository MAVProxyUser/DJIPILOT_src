package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataFlycFormatDataRecorder extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FORMAT_ACTION extends Enum {
        private static final FORMAT_ACTION[] $VALUES;
        public static final enum FORMAT_ACTION DELOLDFILES;
        public static final enum FORMAT_ACTION FORMAT;
        public static final enum FORMAT_ACTION OTHER;
        public static final enum FORMAT_ACTION TEST;
        public static final enum FORMAT_ACTION UNDEFINE;
        private int data;

        static {
        }

        private FORMAT_ACTION(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static FORMAT_ACTION find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static FORMAT_ACTION valueOf(String s) {
        }

        public static FORMAT_ACTION[] values() {
        }
    }

    private static DataFlycFormatDataRecorder instance;
    private FORMAT_ACTION mFormatAction;

    static {
    }

    public DataFlycFormatDataRecorder() {
        this.mFormatAction = FORMAT_ACTION.FORMAT;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataFlycFormatDataRecorder getInstance() {
    }

    public DataFlycFormatDataRecorder setAction(FORMAT_ACTION dataFlycFormatDataRecorder$FORMAT_ACTION0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

