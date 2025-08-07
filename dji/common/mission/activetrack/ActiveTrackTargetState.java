package dji.common.mission.activetrack;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActiveTrackTargetState extends Enum {
    private static final ActiveTrackTargetState[] $VALUES;
    public static final enum ActiveTrackTargetState CANNOT_CONFIRM;
    public static final enum ActiveTrackTargetState TRACKING_WITH_HIGH_CONFIDENCE;
    public static final enum ActiveTrackTargetState TRACKING_WITH_LOW_CONFIDENCE;
    public static final enum ActiveTrackTargetState UNKNOWN;
    public static final enum ActiveTrackTargetState WAITING_FOR_CONFIRMATION;

    static {
    }

    private ActiveTrackTargetState(String s, int v) {
    }

    public static ActiveTrackTargetState valueOf(String s) {
    }

    public static ActiveTrackTargetState[] values() {
    }
}

