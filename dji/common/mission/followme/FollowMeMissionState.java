package dji.common.mission.followme;

import dji.common.mission.MissionState;

public final class FollowMeMissionState extends MissionState {
    public static final FollowMeMissionState DISCONNECTED;
    public static final FollowMeMissionState EXECUTING;
    public static final FollowMeMissionState GOT_STUCK;
    public static final FollowMeMissionState NOT_READY;
    public static final FollowMeMissionState NOT_SUPPORTED;
    public static final FollowMeMissionState READY_TO_EXECUTE;
    public static final FollowMeMissionState RECOVERING;
    public static final FollowMeMissionState UNKNOWN;

    static {
        FollowMeMissionState.UNKNOWN = new FollowMeMissionState("UNKNOWN");
        FollowMeMissionState.DISCONNECTED = new FollowMeMissionState("DISCONNECTED");
        FollowMeMissionState.NOT_SUPPORTED = new FollowMeMissionState("NOT_SUPPORTED");
        FollowMeMissionState.RECOVERING = new FollowMeMissionState("RECOVERING");
        FollowMeMissionState.NOT_READY = new FollowMeMissionState("NOT_READY");
        FollowMeMissionState.READY_TO_EXECUTE = new FollowMeMissionState("READY_TO_EXECUTE");
        FollowMeMissionState.EXECUTING = new FollowMeMissionState("EXECUTING");
        FollowMeMissionState.GOT_STUCK = new FollowMeMissionState("GOT_STUCK");
    }

    private FollowMeMissionState(String s) {
    }
}

