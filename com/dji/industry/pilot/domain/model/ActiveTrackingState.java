package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class ActiveTrackingState extends Enum {
    public static final enum ActiveTrackingState CANNOT_CONFIRM;
    public static final enum ActiveTrackingState TRACKING_WITH_HIGH_CONFIDENCE;
    public static final enum ActiveTrackingState TRACKING_WITH_LOW_CONFIDENCE;
    public static final enum ActiveTrackingState UNKNOWN;
    public static final enum ActiveTrackingState WAITING_FOR_CONFIRMATION;
    private static final ActiveTrackingState[] dkO;

    static {
    }

    private ActiveTrackingState(String s, int v) {
        super(s, v);
    }

    public static ActiveTrackingState valueOf(String s) {
    }

    public static ActiveTrackingState[] values() {
    }
}

