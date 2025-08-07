package com.dji.industry.pilot.missionflight.common;

public class MissionInternalException extends RuntimeException {
    public static final MissionInternalException MAPPING_MISSION_FINISHED;
    public static final MissionInternalException NOT_FOUND_EXECUTION_RECORD;
    public static final MissionInternalException USER_CANCEL;

    static {
    }

    private MissionInternalException(String s) {
    }
}

