package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraDeletePhoto extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TYPE extends Enum {
        private static final TYPE[] $VALUES;
        public static final enum TYPE GoMultiple;
        public static final enum TYPE MultipleIndex;
        public static final enum TYPE MultipleOk;
        public static final enum TYPE OTHER;
        public static final enum TYPE OutMultiple;
        public static final enum TYPE SingleOk;
        private int data;

        static {
        }

        private TYPE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TYPE find(int v) {
        }

        public int value() {
        }

        public static TYPE valueOf(String s) {
        }

        public static TYPE[] values() {
        }
    }

    private int index;
    private static DataCameraDeletePhoto instance;
    private TYPE type;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraDeletePhoto getInstance() {
    }

    public DataCameraDeletePhoto setIndex(int v) {
    }

    public DataCameraDeletePhoto setType(TYPE dataCameraDeletePhoto$TYPE0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

