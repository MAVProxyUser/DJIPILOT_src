package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraSetExposureMode extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ExposureMode extends Enum {
        public static final enum ExposureMode A;
        public static final enum ExposureMode AUTO;
        public static final enum ExposureMode B;
        public static final enum ExposureMode C;
        public static final enum ExposureMode M;
        public static final enum ExposureMode OTHER;
        public static final enum ExposureMode P;
        public static final enum ExposureMode S;
        public static final enum ExposureMode SCN;
        private int data;
        private static final ExposureMode[] kkE;

        static {
        }

        private ExposureMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static ExposureMode find(int v) {
            ExposureMode dataCameraSetExposureMode$ExposureMode0 = ExposureMode.OTHER;
            for(int v1 = 0; v1 < ExposureMode.values().length; ++v1) {
                if(ExposureMode.values()[v1]._equals(v)) {
                    return ExposureMode.values()[v1];
                }
            }
            return dataCameraSetExposureMode$ExposureMode0;
        }

        public int value() {
        }

        public static ExposureMode valueOf(String s) {
        }

        public static ExposureMode[] values() {
        }
    }

    private static DataCameraSetExposureMode kkB;
    private int kkC;
    private int kkD;

    static {
    }

    public DataCameraSetExposureMode JN(int v) {
        this.kkC = v;
        return this;
    }

    public DataCameraSetExposureMode JO(int v) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraSetExposureMode getInstance() {
        DataCameraSetExposureMode dataCameraSetExposureMode0;
        Class class0 = DataCameraSetExposureMode.class;
        synchronized(class0) {
            if(DataCameraSetExposureMode.kkB == null) {
                DataCameraSetExposureMode.kkB = new DataCameraSetExposureMode();
            }
            dataCameraSetExposureMode0 = DataCameraSetExposureMode.kkB;
        }
        return dataCameraSetExposureMode0;
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

