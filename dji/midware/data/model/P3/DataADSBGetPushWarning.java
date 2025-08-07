package dji.midware.data.model.P3;

import dji.midware.data.config.P3.ProductType;
import dji.midware.data.manager.P3.DataBase;
import java.util.ArrayList;

public class DataADSBGetPushWarning extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIWarningType extends Enum {
        private static final DJIWarningType[] $VALUES;
        public static final enum DJIWarningType First;
        public static final enum DJIWarningType Four;
        public static final enum DJIWarningType None;
        public static final enum DJIWarningType OTHER;
        public static final enum DJIWarningType Second;
        public static final enum DJIWarningType Three;
        private int data;

        static {
        }

        private DJIWarningType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static DJIWarningType find(int v) {
        }

        public int value() {
        }

        public static DJIWarningType valueOf(String s) {
            return (DJIWarningType)Enum.valueOf(DJIWarningType.class, s);
        }

        public static DJIWarningType[] values() {
        }
    }

    public static class FlightItem {
        public String ICAOAddress;
        public float altitude;
        public int distance;
        public float heading;
        public double latitude;
        public double longitude;
        public int remainTime;
        public float speed;
        public DJIWarningType warningLevel;

        public String getTreatedIcao() {
        }

        @Override
        public String toString() {
        }
    }

    private boolean isConnectAdsb;
    private ArrayList list;
    private static DataADSBGetPushWarning mInstance;
    private DJIWarningType warningType;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataADSBGetPushWarning getInstance() {
        if(DataADSBGetPushWarning.mInstance == null) {
            DataADSBGetPushWarning.mInstance = new DataADSBGetPushWarning();
        }
        return DataADSBGetPushWarning.mInstance;
    }

    public ArrayList getList() {
    }

    public DJIWarningType getWarningType() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isConnectAdsb() {
    }

    private boolean isProductSupportADSBWarning(ProductType productType0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

