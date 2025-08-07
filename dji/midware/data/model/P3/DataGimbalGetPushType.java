package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataGimbalGetPushType extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DJIGimbalType extends Enum {
        private static final DJIGimbalType[] $VALUES;
        public static final enum DJIGimbalType A7;
        public static final enum DJIGimbalType BMPCC;
        public static final enum DJIGimbalType D5;
        public static final enum DJIGimbalType FAULT;
        public static final enum DJIGimbalType FC260;
        public static final enum DJIGimbalType FC300SX;
        public static final enum DJIGimbalType FC350;
        public static final enum DJIGimbalType FC350Z;
        public static final enum DJIGimbalType FC550;
        public static final enum DJIGimbalType GD600;
        public static final enum DJIGimbalType GD610;
        public static final enum DJIGimbalType GD620;
        public static final enum DJIGimbalType GH4;
        public static final enum DJIGimbalType HG300;
        public static final enum DJIGimbalType HG301;
        public static final enum DJIGimbalType OTHER;
        public static final enum DJIGimbalType P4;
        public static final enum DJIGimbalType PALYOAD_GIMBAL;
        public static final enum DJIGimbalType Ronin;
        public static final enum DJIGimbalType Ronin2;
        public static final enum DJIGimbalType TIMEOUT;
        public static final enum DJIGimbalType TP1810;
        public static final enum DJIGimbalType WM220;
        public static final enum DJIGimbalType WM330;
        public static final enum DJIGimbalType WM331;
        public static final enum DJIGimbalType WM620_FullFrame;
        public static final enum DJIGimbalType WM620_OneInch;
        public static final enum DJIGimbalType WM620_X5S;
        public static final enum DJIGimbalType WM620_X7;
        public static final enum DJIGimbalType XT;
        public static final enum DJIGimbalType XT2;
        public static final enum DJIGimbalType Z15;
        private int data;

        static {
        }

        private DJIGimbalType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public boolean _equals(int v) {
        }

        public static DJIGimbalType find(int v) {
        }

        public int value() {
        }

        public static DJIGimbalType valueOf(String s) {
        }

        public static DJIGimbalType[] values() {
            return (DJIGimbalType[])DJIGimbalType.$VALUES.clone();
        }
    }

    private static final String TAG;
    private static DataGimbalGetPushType instance;

    static {
    }

    public DataGimbalGetPushType() {
    }

    public DataGimbalGetPushType(boolean z) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void clear() {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public static DataGimbalGetPushType getInstance() {
    }

    public DJIGimbalType getType() {
        return this.getType(-1);
    }

    public DJIGimbalType getType(int v) {
    }

    public boolean hasGimbalRecData(int v) {
    }
}

