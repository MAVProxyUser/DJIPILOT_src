package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataFlycGetPushLimitState extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJILimitsAreaStatus extends Enum {
        private static final DJILimitsAreaStatus[] $VALUES;
        public static final enum DJILimitsAreaStatus InnerHeightLimit;
        public static final enum DJILimitsAreaStatus InnerLimit;
        public static final enum DJILimitsAreaStatus NearLimit;
        public static final enum DJILimitsAreaStatus None;
        public static final enum DJILimitsAreaStatus OTHER;
        private int data;

        static {
            DJILimitsAreaStatus.None = new DJILimitsAreaStatus("None", 0, 0);
            DJILimitsAreaStatus.NearLimit = new DJILimitsAreaStatus("NearLimit", 1, 1);
            DJILimitsAreaStatus.InnerHeightLimit = new DJILimitsAreaStatus("InnerHeightLimit", 2, 2);
            DJILimitsAreaStatus.InnerLimit = new DJILimitsAreaStatus("InnerLimit", 3, 3);
            DJILimitsAreaStatus.OTHER = new DJILimitsAreaStatus("OTHER", 4, 100);
            DJILimitsAreaStatus.$VALUES = new DJILimitsAreaStatus[]{DJILimitsAreaStatus.None, DJILimitsAreaStatus.NearLimit, DJILimitsAreaStatus.InnerHeightLimit, DJILimitsAreaStatus.InnerLimit, DJILimitsAreaStatus.OTHER};
        }

        private DJILimitsAreaStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DJILimitsAreaStatus find(int v) {
        }

        public int value() {
        }

        public static DJILimitsAreaStatus valueOf(String s) {
        }

        public static DJILimitsAreaStatus[] values() {
        }
    }

    private static DataFlycGetPushLimitState instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public int getActionState() {
    }

    public int getAreaState() {
    }

    public int getInnerRadius() {
    }

    public static DataFlycGetPushLimitState getInstance() {
        DataFlycGetPushLimitState dataFlycGetPushLimitState0;
        Class class0 = DataFlycGetPushLimitState.class;
        synchronized(class0) {
            if(DataFlycGetPushLimitState.instance == null) {
                DataFlycGetPushLimitState.instance = new DataFlycGetPushLimitState();
            }
            dataFlycGetPushLimitState0 = DataFlycGetPushLimitState.instance;
        }
        return dataFlycGetPushLimitState0;
    }

    public double getLatitude() {
    }

    public double getLongitude() {
        return (double)(((Double)this.get(8, 8, Double.class)));
    }

    public int getOuterRadius() {
    }

    public int getType() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isChanged(byte[] arr_b) {
    }

    public boolean isEnable() {
        return ((int)(((Integer)this.get(23, 1, Integer.class)))) == 1;
    }
}

