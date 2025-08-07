package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSaveParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class USER extends Enum {
        private static final USER[] $VALUES;
        public static final enum USER DEFAULT;
        public static final enum USER OTHER;
        public static final enum USER USER1;
        public static final enum USER USER2;
        public static final enum USER USER3;
        public static final enum USER USER4;
        private int data;

        static {
        }

        private USER(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static USER find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static USER valueOf(String s) {
        }

        public static USER[] values() {
        }
    }

    private static DataCameraSaveParams instance;
    private USER user;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSaveParams getInstance() {
    }

    public DataCameraSaveParams setMode(USER dataCameraSaveParams$USER0) {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

