package dji.common.mission.activetrack;

import dji.common.mission.MissionState;

public class ActiveTrackState extends MissionState {
    public static final ActiveTrackState AIRCRAFT_FOLLOWING;
    public static final ActiveTrackState AUTO_SENSING;
    public static final ActiveTrackState AUTO_SENSING_FOR_QUICK_SHOT;
    public static final ActiveTrackState CANNOT_CONFIRM;
    public static final ActiveTrackState CANNOT_START;
    public static final ActiveTrackState DETECTING_HUMAN;
    public static final ActiveTrackState DISCONNECTED;
    public static final ActiveTrackState FINDING_TRACKED_TARGET;
    public static final ActiveTrackState IDLE;
    public static final ActiveTrackState NOT_SUPPORT;
    public static final ActiveTrackState ONLY_CAMERA_FOLLOWING;
    public static final ActiveTrackState PERFORMING_QUICK_SHOT;
    public static final ActiveTrackState RECOVERING;
    public static final ActiveTrackState UNKNOWN;
    public static final ActiveTrackState WAITING_FOR_CONFIRMATION;
    public static final ActiveTrackState WAITING_FOR_SELECT;

    static {
    }

    private ActiveTrackState(String s) {
    }
}

