package dji.common.mission.tapfly;

import dji.common.mission.MissionState;

public final class TapFlyMissionState extends MissionState {
    public static final TapFlyMissionState CAN_NOT_START;
    public static final TapFlyMissionState DISCONNECTED;
    public static final TapFlyMissionState EXECUTING;
    public static final TapFlyMissionState EXECUTION_PAUSED;
    public static final TapFlyMissionState EXECUTION_RESETTING;
    public static final TapFlyMissionState EXECUTION_STARTING;
    public static final TapFlyMissionState IDLE;
    public static final TapFlyMissionState NOT_SUPPORT;
    public static final TapFlyMissionState RECOVERING;
    public static final TapFlyMissionState UNKNOWN;

    static {
    }

    private TapFlyMissionState(String s) {
    }
}

