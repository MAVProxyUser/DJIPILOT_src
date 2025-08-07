package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.thirdparty.afinal.core.Arrays;

public class DataEyeGetPushFrontAvoidance extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SensorType extends Enum {
        private static final SensorType[] $VALUES;
        public static final enum SensorType Back;
        public static final enum SensorType Bottom;
        public static final enum SensorType Front;
        public static final enum SensorType Left;
        public static final enum SensorType OTHER;
        public static final enum SensorType Right;
        public static final enum SensorType Top;
        private final int data;

        static {
        }

        private SensorType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static SensorType find(int v) {
            SensorType dataEyeGetPushFrontAvoidance$SensorType0 = SensorType.Front;
            SensorType[] arr_dataEyeGetPushFrontAvoidance$SensorType = SensorType.values();
            for(int v1 = 0; v1 < arr_dataEyeGetPushFrontAvoidance$SensorType.length; ++v1) {
                SensorType dataEyeGetPushFrontAvoidance$SensorType1 = arr_dataEyeGetPushFrontAvoidance$SensorType[v1];
                if(dataEyeGetPushFrontAvoidance$SensorType1._equals(v)) {
                    return dataEyeGetPushFrontAvoidance$SensorType1;
                }
            }
            return dataEyeGetPushFrontAvoidance$SensorType0;
        }

        public int value() {
        }

        public static SensorType valueOf(String s) {
            return (SensorType)Enum.valueOf(SensorType.class, s);
        }

        public static SensorType[] values() {
            return (SensorType[])SensorType.$VALUES.clone();
        }
    }

    private static DataEyeGetPushFrontAvoidance instance;
    private int[] mCacheData;
    private int[] mCacheLevels;

    static {
    }

    public DataEyeGetPushFrontAvoidance(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataEyeGetPushFrontAvoidance getInstance() {
    }

    public int getObserveCount() {
    }

    public int[] getObserveLevels() {
        int v = this.getObserveCount();
        if(v != 0) {
            if(this.mCacheLevels == null || v != this.mCacheLevels.length) {
                this.mCacheLevels = new int[v];
            }
            Arrays.fill(this.mCacheLevels, 0x7FFFFFFF);
            for(int v1 = 0; v1 < v && v1 * 3 + 4 <= this._recData.length; ++v1) {
                int[] arr_v = this.mCacheLevels;
                arr_v[v1] = (int)(((Integer)this.get(v1 * 3 + 3, 1, Integer.class)));
            }
            return this.mCacheLevels;
        }
        return null;
    }

    public int[] getObserveValues() {
    }

    public SensorType getSensorType() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public boolean isWantPush() {
        return super.isWantPush();
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void setPushRecData(byte[] arr_b) {
    }
}

