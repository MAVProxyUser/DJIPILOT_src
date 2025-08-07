package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.data.packages.P3.Pack;

public class DataCenterGetPushBatteryCommon extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ConnStatus extends Enum {
        private static final ConnStatus[] $VALUES;
        public static final enum ConnStatus EXCEPTION;
        public static final enum ConnStatus INVALID;
        public static final enum ConnStatus NORMAL;
        public static final enum ConnStatus OTHER;
        private int mData;

        static {
        }

        private ConnStatus(String s, int v, int v1) {
            super(s, v);
            this.mData = 0;
            this.mData = v1;
        }

        private boolean belongsTo(int v) {
        }

        public static ConnStatus ofData(int v) {
        }

        public int value() {
        }

        public static ConnStatus valueOf(String s) {
        }

        public static ConnStatus[] values() {
        }
    }

    private static final int FLAG_DAY;
    private static final int FLAG_MONTH;
    private static final int FLAG_YEAR;
    private static DataCenterGetPushBatteryCommon instance;
    private final int[] mPartVoltages;
    private final int[] mProductDate;

    static {
    }

    public DataCenterGetPushBatteryCommon() {
    }

    public DataCenterGetPushBatteryCommon(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public ConnStatus getConnStatus() {
    }

    public int getCurrent() {
    }

    public int getCurrentCapacity() {
    }

    public int getCurrentPV() {
    }

    public int getErrorType() {
    }

    public int getFullCapacity() {
    }

    public static DataCenterGetPushBatteryCommon getInstance() {
    }

    public int getLife() {
    }

    public int getLoopNum() {
    }

    public int[] getPartVoltages() {
        int v = 0;
        for(int v1 = 16; v < this.mPartVoltages.length; v1 += 2) {
            this.mPartVoltages[v] = (int)(((Integer)this.get(v1, 2, Integer.class)));
            ++v;
        }
        return this.mPartVoltages;
    }

    public int[] getProductDate() {
    }

    public int getRelativeCapacity() {
    }

    public int getSerialNo() {
    }

    public int getTemperature() {
    }

    public boolean isBatteryOnCharge() {
    }

    public boolean isNeedStudy() {
    }

    public int lastStudyCycle() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecPack(Pack pack0) {
    }

    public int totalStudyCycle() {
    }
}

