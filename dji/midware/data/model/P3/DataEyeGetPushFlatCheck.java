package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyeGetPushFlatCheck extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class FlatStatus extends Enum {
        private static final FlatStatus[] $VALUES;
        public static final enum FlatStatus BadResult;
        public static final enum FlatStatus Calculating;
        public static final enum FlatStatus DriftMuchWhenLanding;
        public static final enum FlatStatus EnterCheckArea;
        public static final enum FlatStatus MoveStickWhenCalculating;
        public static final enum FlatStatus None;
        public static final enum FlatStatus OTHER;
        public static final enum FlatStatus SafeForLanding;
        public static final enum FlatStatus TooHigh;
        public static final enum FlatStatus TooLow;
        public static final enum FlatStatus UnderExposure;
        public static final enum FlatStatus UnsafeToHover;
        public static final enum FlatStatus WaterSurfaceToHover;
        private final int data;
        private static FlatStatus[] sValues;

        static {
        }

        private FlatStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static FlatStatus find(int v) {
        }

        public int value() {
        }

        public static FlatStatus valueOf(String s) {
        }

        public static FlatStatus[] values() {
        }
    }

    private static final String TAG;
    private static DataEyeGetPushFlatCheck instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public FlatStatus getFlatStatus() {
    }

    public static DataEyeGetPushFlatCheck getInstance() {
    }

    public int getTinkCount() {
    }
}

