package com.dji.industry.pilot.missionflight.common.operator;

// PARTIAL FAILURE: ENUM SUGARING
// The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
public final class PilotMissionResumeType extends Enum {
    public static final enum PilotMissionResumeType BREAK_POINT;
    public static final enum PilotMissionResumeType DOUBLE_NEXT_POINT;
    public static final enum PilotMissionResumeType NEXT_POINT;
    private static final PilotMissionResumeType[] fwH;

    static {
        PilotMissionResumeType.BREAK_POINT = new PilotMissionResumeType("BREAK_POINT", 0);
        PilotMissionResumeType.NEXT_POINT = new PilotMissionResumeType("NEXT_POINT", 1);
        PilotMissionResumeType.DOUBLE_NEXT_POINT = new PilotMissionResumeType("DOUBLE_NEXT_POINT", 2);
        PilotMissionResumeType.fwH = new PilotMissionResumeType[]{PilotMissionResumeType.BREAK_POINT, PilotMissionResumeType.NEXT_POINT, PilotMissionResumeType.DOUBLE_NEXT_POINT};
    }

    private PilotMissionResumeType(String s, int v) {
        super(s, v);
    }

    public static PilotMissionResumeType valueOf(String s) {
    }

    public static PilotMissionResumeType[] values() {
    }
}

