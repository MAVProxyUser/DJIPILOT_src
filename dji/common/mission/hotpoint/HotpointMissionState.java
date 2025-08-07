package dji.common.mission.hotpoint;

import dji.common.mission.MissionState;

public class HotpointMissionState extends MissionState {
    public static final HotpointMissionState DISCONNECTED;
    public static final HotpointMissionState EXECUTING;
    public static final HotpointMissionState EXECUTION_PAUSED;
    public static final HotpointMissionState INITIAL_PHASE;
    public static final HotpointMissionState NOT_SUPPORTED;
    public static final HotpointMissionState READY_TO_EXECUTE;
    public static final HotpointMissionState RECOVERING;
    public static final HotpointMissionState UNKNOWN;

    static {
    }

    private HotpointMissionState(String s) {
    }
}

