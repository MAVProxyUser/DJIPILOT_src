package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;

public class DataCameraGetImageSize extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class RatioType extends Enum {
        private static final RatioType[] $VALUES;
        public static final enum RatioType OTHER;
        public static final enum RatioType R_16_9;
        public static final enum RatioType R_3_2;
        public static final enum RatioType R_4_3;
        private int data;
        private float mRatio;

        static {
            RatioType.R_4_3 = new RatioType("R_4_3", 0, 0, 0.75f);
            RatioType.R_16_9 = new RatioType("R_16_9", 1, 1, 0.5625f);
            RatioType.R_3_2 = new RatioType("R_3_2", 2, 2, 0.666667f);
            RatioType.OTHER = new RatioType("OTHER", 3, 6, 0.5625f);
            RatioType.$VALUES = new RatioType[]{RatioType.R_4_3, RatioType.R_16_9, RatioType.R_3_2, RatioType.OTHER};
        }

        private RatioType(String s, int v, int v1, float f) {
        }

        public boolean _equals(int v) {
        }

        public static RatioType find(int v) {
        }

        public float getRatioNumber() {
        }

        public int value() {
            return this.data;
        }

        public static RatioType valueOf(String s) {
            return (RatioType)Enum.valueOf(RatioType.class, s);
        }

        public static RatioType[] values() {
            return (RatioType[])RatioType.$VALUES.clone();
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class SizeType extends Enum {
        private static final SizeType[] $VALUES;
        public static final enum SizeType DEFAULT;
        public static final enum SizeType LARGE;
        public static final enum SizeType LARGEST;
        public static final enum SizeType MIDDLE;
        public static final enum SizeType OTHER;
        public static final enum SizeType SMALL;
        public static final enum SizeType SMALLEST;
        private int data;

        static {
        }

        private SizeType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static SizeType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static SizeType valueOf(String s) {
        }

        public static SizeType[] values() {
        }
    }

    private static DataCameraGetImageSize instance;

    static {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataCameraGetImageSize getInstance() {
    }

    public RatioType getRatio() {
        return RatioType.find(this._recData[1]);
    }

    public SizeType getSize() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

