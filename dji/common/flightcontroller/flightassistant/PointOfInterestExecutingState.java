package dji.common.flightcontroller.flightassistant;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PointOfInterestExecutingState extends Enum {
    private static final PointOfInterestExecutingState[] $VALUES;
    public static final enum PointOfInterestExecutingState ESTIMATING;
    public static final enum PointOfInterestExecutingState EXECUTING;
    public static final enum PointOfInterestExecutingState IDLE;
    public static final enum PointOfInterestExecutingState NONE;
    public static final enum PointOfInterestExecutingState PAUSED;
    public static final enum PointOfInterestExecutingState READY_TO_ESTIMATE;
    public static final enum PointOfInterestExecutingState UNKNOWN;
    public static final enum PointOfInterestExecutingState WATCHING;
    int data;

    static {
    }

    private PointOfInterestExecutingState(String s, int v, int v1) {
    }

    public boolean _equals(int v) {
    }

    public static PointOfInterestExecutingState find(int v) {
    }

    public int value() {
    }

    public static PointOfInterestExecutingState valueOf(String s) {
    }

    public static PointOfInterestExecutingState[] values() {
        return (PointOfInterestExecutingState[])PointOfInterestExecutingState.$VALUES.clone();
    }
}

