package com.dji.industry.pilot.missionflight.common;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class MissionWorkMode extends Enum {
    public static final enum MissionWorkMode EDIT;
    public static final enum MissionWorkMode EDIT_GO_AROUND;
    public static final enum MissionWorkMode EDIT_ON_FLY;
    public static final enum MissionWorkMode PAUSED;
    public static final enum MissionWorkMode PREVIEW;
    public static final enum MissionWorkMode RUNNING;
    public static final enum MissionWorkMode RUNNING_MONITOR;
    public static final enum MissionWorkMode SELECT_AREA;
    private static final MissionWorkMode[] fvL;

    static {
    }

    private MissionWorkMode(String s, int v) {
    }

    public static MissionWorkMode valueOf(String s) {
    }

    public static MissionWorkMode[] values() {
    }
}

