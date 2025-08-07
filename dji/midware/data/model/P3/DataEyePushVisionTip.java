package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;

public class DataEyePushVisionTip extends DataBase {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class DynamicHomeGpsStatus extends Enum {
        public static final enum DynamicHomeGpsStatus DEVICE_GPS_EXCEPTION;
        public static final enum DynamicHomeGpsStatus MC_GPS_EXCEPTION;
        public static final enum DynamicHomeGpsStatus NORMAL;
        public static final enum DynamicHomeGpsStatus OTHER;
        private final int data;
        private static DynamicHomeGpsStatus[] kqY;
        private static final DynamicHomeGpsStatus[] kqZ;

        static {
        }

        private DynamicHomeGpsStatus(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static DynamicHomeGpsStatus find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static DynamicHomeGpsStatus valueOf(String s) {
        }

        public static DynamicHomeGpsStatus[] values() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TrackingTipType extends Enum {
        public static final enum TrackingTipType AutoCircle;
        public static final enum TrackingTipType ConfirmGesture;
        public static final enum TrackingTipType MaxDistance;
        public static final enum TrackingTipType MinDistance;
        public static final enum TrackingTipType None;
        public static final enum TrackingTipType OTHER;
        public static final enum TrackingTipType QuickMovieApproachingDistanceLimitation;
        public static final enum TrackingTipType QuickMovieEndInNormalState;
        public static final enum TrackingTipType RockerCircle;
        public static final enum TrackingTipType TakePhotoGesture;
        private final int data;
        private static final TrackingTipType[] kra;

        static {
        }

        private TrackingTipType(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
        }

        public static TrackingTipType find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static TrackingTipType valueOf(String s) {
        }

        public static TrackingTipType[] values() {
        }
    }

    private static DataEyePushVisionTip kqX;

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    public boolean dto() {
    }

    public boolean dtp() {
        return (((int)(((Integer)this.get(1, 1, Integer.class)))) & 0x20) == 0x20;
    }

    public boolean dtq() {
    }

    public boolean dtr() {
    }

    public TrackingTipType dts() {
    }

    public boolean dtt() {
    }

    public boolean dtu() {
    }

    public int dtv() {
    }

    public int dtw() {
    }

    public DynamicHomeGpsStatus dtx() {
    }

    public int dty() {
    }

    public static DataEyePushVisionTip getInstance() {
    }

    public int getType() {
    }
}

