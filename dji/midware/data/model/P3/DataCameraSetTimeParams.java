package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetTimeParams extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TYPE extends Enum {
        public static final enum TYPE Multiple;
        public static final enum TYPE OTHER;
        public static final enum TYPE Single;
        public static final enum TYPE Timelapse;
        private int data;
        private static final TYPE[] kno;

        static {
        }

        private TYPE(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TYPE find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static TYPE valueOf(String s) {
        }

        public static TYPE[] values() {
        }
    }

    private static DataCameraSetTimeParams knm;
    private TYPE knn;
    private int num;
    private int period;

    static {
    }

    public DataCameraSetTimeParams KA(int v) {
    }

    public DataCameraSetTimeParams KB(int v) {
    }

    public DataCameraSetTimeParams Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TYPE dataCameraSetTimeParams$TYPE0) {
        this.knn = dataCameraSetTimeParams$TYPE0;
        return this;
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetTimeParams getInstance() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

