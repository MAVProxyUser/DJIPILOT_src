package com.dji.industry.pilot.domain.model;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class AircraftBindingStatus extends Enum {
    public static final enum AircraftBindingStatus BOUND;
    public static final enum AircraftBindingStatus INITIAL;
    public static final enum AircraftBindingStatus NOT_REQUIRED;
    public static final enum AircraftBindingStatus NOT_SUPPORTED;
    public static final enum AircraftBindingStatus UNBOUND;
    public static final enum AircraftBindingStatus UNBOUND_BUT_CANNOT_SYNC;
    public static final enum AircraftBindingStatus UNKNOWN;
    int data;
    private static final AircraftBindingStatus[] dkP;

    static {
    }

    private AircraftBindingStatus(String s, int v, int v1) {
    }

    public static AircraftBindingStatus find(int v) {
    }

    public boolean isNeedActive() {
        return this == AircraftBindingStatus.UNBOUND || this == AircraftBindingStatus.UNBOUND_BUT_CANNOT_SYNC;
    }

    public int value() {
    }

    public static AircraftBindingStatus valueOf(String s) {
    }

    public static AircraftBindingStatus[] values() {
        return (AircraftBindingStatus[])AircraftBindingStatus.dkP.clone();
    }
}

