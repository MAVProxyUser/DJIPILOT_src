package dji.common.flightcontroller;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class DJIVisionTrackMode extends Enum {
    private static final DJIVisionTrackMode[] $VALUES;
    public static final enum DJIVisionTrackMode FIXED_ANGLE;
    public static final enum DJIVisionTrackMode HEADLESS_FOLLOW;
    public static final enum DJIVisionTrackMode HEAD_LOCK;
    public static final enum DJIVisionTrackMode OTHER;
    public static final enum DJIVisionTrackMode PARALLEL_FOLLOW;
    public static final enum DJIVisionTrackMode QUICK_MOVIE;
    public static final enum DJIVisionTrackMode SMART_TRACK_CIRCLE;
    public static final enum DJIVisionTrackMode SMART_TRACK_FREE;
    public static final enum DJIVisionTrackMode SMART_TRACK_FREE_LOCK_YAW;
    public static final enum DJIVisionTrackMode SPOTLIGHT;
    public static final enum DJIVisionTrackMode WATCH_TARGET;
    public static final enum DJIVisionTrackMode WAYPOINT;
    private final int data;

    static {
    }

    private DJIVisionTrackMode(String s, int v, int v1) {
    }

    private boolean _equals(int v) {
    }

    public static DJIVisionTrackMode find(int v) {
        DJIVisionTrackMode dJIVisionTrackMode0 = DJIVisionTrackMode.HEADLESS_FOLLOW;
        DJIVisionTrackMode[] arr_dJIVisionTrackMode = DJIVisionTrackMode.values();
        for(int v1 = 0; v1 < arr_dJIVisionTrackMode.length; ++v1) {
            DJIVisionTrackMode dJIVisionTrackMode1 = arr_dJIVisionTrackMode[v1];
            if(dJIVisionTrackMode1._equals(v)) {
                return dJIVisionTrackMode1;
            }
        }
        return dJIVisionTrackMode0;
    }

    public int value() {
    }

    public static DJIVisionTrackMode valueOf(String s) {
        return (DJIVisionTrackMode)Enum.valueOf(DJIVisionTrackMode.class, s);
    }

    public static DJIVisionTrackMode[] values() {
    }
}

