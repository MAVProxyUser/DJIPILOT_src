package dji.common.mission.intelligenthotpoint;

import dji.common.mission.MissionState;

public class IntelligentHotpointMissionState extends MissionState {
    public static final IntelligentHotpointMissionState DISCONNECTED;
    public static final IntelligentHotpointMissionState EXECUTING;
    public static final IntelligentHotpointMissionState EXECUTION_PAUSED;
    public static final IntelligentHotpointMissionState MEASURING_TARGET;
    public static final IntelligentHotpointMissionState NOT_READY;
    public static final IntelligentHotpointMissionState NOT_SUPPORTED;
    public static final IntelligentHotpointMissionState READY_TO_START;
    public static final IntelligentHotpointMissionState RECOGNIZING_TARGET;
    public static final IntelligentHotpointMissionState RECOVERING;
    public static final IntelligentHotpointMissionState UNKNOWN;
    public static final IntelligentHotpointMissionState WAITING_FOR_CONFIRMATION;

    static {
    }

    private IntelligentHotpointMissionState(String s) {
    }
}

