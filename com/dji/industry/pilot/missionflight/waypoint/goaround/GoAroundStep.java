package com.dji.industry.pilot.missionflight.waypoint.goaround;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class GoAroundStep extends Enum {
    public static final enum GoAroundStep END_POINT_SELECT;
    public static final enum GoAroundStep PREPARE;
    public static final enum GoAroundStep START_POINT_SELECT;
    public static final enum GoAroundStep WAIT_SELECT_END_POINT;
    public static final enum GoAroundStep WAIT_SELECT_START_POINT;
    public static final enum GoAroundStep WORKING;
    private static final GoAroundStep[] fRz;

    static {
    }

    private GoAroundStep(String s, int v) {
    }

    public static GoAroundStep valueOf(String s) {
    }

    public static GoAroundStep[] values() {
    }
}

