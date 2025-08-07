package dji.midware.data.model.P3;

import dji.midware.data.manager.P3.DataBase;
import dji.midware.interfaces.DJIDataCallBack;
import dji.midware.interfaces.DJIDataSyncListener;
import java.util.concurrent.atomic.AtomicInteger;

public class DataEyeSmartTrackSelectTarget extends DataBase implements DJIDataSyncListener {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class ActionType extends Enum {
        private static final ActionType[] $VALUES;
        public static final enum ActionType CONFIRM_TARGET;
        public static final enum ActionType DRAW_BOX;
        public static final enum ActionType OTHER;
        public static final enum ActionType SELECT_TARGET;
        public static final enum ActionType TRACK_GPS;
        private int data;

        static {
        }

        private ActionType(String s, int v, int v1) {
            super(s, v);
            this.data = v1;
        }

        public static ActionType find(int v) {
        }

        public int value() {
        }

        public static ActionType valueOf(String s) {
            return (ActionType)Enum.valueOf(ActionType.class, s);
        }

        public static ActionType[] values() {
        }
    }

    public static class DrawBoxInfo {
        private static final float BOUND_UNIT;
        private static final int DATA_LENGTH;
        public float centerX;
        public float centerY;
        public float height;
        public float width;

        public byte[] getBytes() {
        }
    }

    public static class SelectTargetInfo {
        private static final int DATA_LENGTH;
        public int targetId;

        public byte[] getBytes() {
        }
    }

    public static class TrackGpsInfo {
        private static final int DATA_LENGTH;
        public float alt;
        public double lat;
        public double lng;

        public byte[] getBytes() {
        }
    }

    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class TrackingMode extends Enum {
        private static final TrackingMode[] $VALUES;
        public static final enum TrackingMode CIRCLE;
        public static final enum TrackingMode FIXED_ANGLE;
        public static final enum TrackingMode HEADLESS_FOLLOW;
        public static final enum TrackingMode HEAD_LOCK;
        public static final enum TrackingMode OTHER;
        public static final enum TrackingMode PARALLEL_FOLLOW;
        public static final enum TrackingMode QUICK_MOVIE;
        public static final enum TrackingMode SMART_TRACK_CIRCLE;
        public static final enum TrackingMode SMART_TRACK_FREE;
        public static final enum TrackingMode SMART_TRACK_FREE_LOCK_YAW;
        public static final enum TrackingMode SMART_TRACK_MODE_LOOK_AT;
        public static final enum TrackingMode SMART_TRACK_MODE_LOOK_AT_LOCK_YAW;
        public static final enum TrackingMode SPOTLIGHT;
        public static final enum TrackingMode WATCH_TARGET;
        public static final enum TrackingMode WAYPOINT;
        private int data;

        static {
        }

        private TrackingMode(String s, int v, int v1) {
        }

        public boolean _equals(int v) {
            return this.data == v;
        }

        public static TrackingMode find(int v) {
        }

        public int value() {
            return this.data;
        }

        public static TrackingMode valueOf(String s) {
        }

        public static TrackingMode[] values() {
        }
    }

    private static AtomicInteger ksq;
    private TrackingMode ksr;
    private ActionType kss;
    private DrawBoxInfo kst;
    private TrackGpsInfo ksu;
    private SelectTargetInfo ksv;
    private long timestamp;

    static {
    }

    public DataEyeSmartTrackSelectTarget S(long v) {
    }

    public DataEyeSmartTrackSelectTarget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackGpsInfo dataEyeSmartTrackSelectTarget$TrackGpsInfo0) {
        this.ksu = dataEyeSmartTrackSelectTarget$TrackGpsInfo0;
        return this;
    }

    public DataEyeSmartTrackSelectTarget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TrackingMode dataEyeSmartTrackSelectTarget$TrackingMode0) {
    }

    public DataEyeSmartTrackSelectTarget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActionType dataEyeSmartTrackSelectTarget$ActionType0) {
    }

    public DataEyeSmartTrackSelectTarget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DrawBoxInfo dataEyeSmartTrackSelectTarget$DrawBoxInfo0) {
    }

    public DataEyeSmartTrackSelectTarget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SelectTargetInfo dataEyeSmartTrackSelectTarget$SelectTargetInfo0) {
    }

    @Override  // dji.midware.data.manager.P3.DataBase
    public void doPack() {
    }

    private int dtC() {
    }

    @Override  // dji.midware.interfaces.DJIDataSyncListener
    public void start(DJIDataCallBack dJIDataCallBack0) {
    }
}

