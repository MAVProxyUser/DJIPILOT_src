package dji.common.mission;

import dji.common.mission.activetrack.ActiveTrackState;
import dji.common.mission.followme.FollowMeMissionState;
import dji.common.mission.hotpoint.HotpointMissionState;
import dji.common.mission.intelligenthotpoint.IntelligentHotpointMissionState;
import dji.common.mission.panorama.PanoramaMissionState;
import dji.common.mission.tapfly.TapFlyMissionState;
import dji.common.mission.waypoint.WaypointMissionState;

public class StateHelper {
    private static final ActiveTrackState[] PUBLIC_ACTIVE_TRACK_STATE;
    private static final FollowMeMissionState[] PUBLIC_FOLLOW_ME_STATE;
    private static final HotpointMissionState[] PUBLIC_HOTPOINT_STATE;
    private static final IntelligentHotpointMissionState[] PUBLIC_INTELLIGENT_HOTPOINT_STATE;
    private static final PanoramaMissionState[] PUBLIC_PANORAMA_STATE;
    private static final TapFlyMissionState[] PUBLIC_TAP_FLY_STATE;
    private static final WaypointMissionState[] PUBLIC_WAYPOINT_STATE;
    private static final String TAG;

    static {
    }

    public static ActiveTrackState convertToActiveTrackPublicState(MissionState missionState0) {
    }

    public static FollowMeMissionState convertToFollowMePublicState(MissionState missionState0) {
        if(missionState0 == null) {
            return FollowMeMissionState.UNKNOWN;
        }
        FollowMeMissionState[] arr_followMeMissionState = StateHelper.PUBLIC_FOLLOW_ME_STATE;
        for(int v = 0; v < arr_followMeMissionState.length; ++v) {
            FollowMeMissionState followMeMissionState0 = arr_followMeMissionState[v];
            if(followMeMissionState0.equals(missionState0)) {
                return followMeMissionState0;
            }
        }
        if(missionState0 != MissionState.NOT_READY && missionState0 != MissionState.EXECUTION_STARTING) {
            return missionState0 == MissionState.EXECUTION_PAUSED || missionState0 == MissionState.EXECUTION_PAUSING || missionState0 == MissionState.EXECUTION_STOPPING || missionState0 == MissionState.GOT_STUCK || missionState0 == MissionState.EXECUTION_RESUMING ? FollowMeMissionState.EXECUTING : FollowMeMissionState.UNKNOWN;
        }
        return FollowMeMissionState.READY_TO_EXECUTE;
    }

    public static HotpointMissionState convertToHotpointPublicState(MissionState missionState0) {
    }

    public static IntelligentHotpointMissionState convertToIntelligentHotpointPublicState(MissionState missionState0) {
    }

    public static PanoramaMissionState convertToPanoramaPublicState(MissionState missionState0) {
    }

    public static TapFlyMissionState convertToTapFlyMissionPublicState(MissionState missionState0) {
        if(missionState0 == null) {
            return TapFlyMissionState.UNKNOWN;
        }
        TapFlyMissionState[] arr_tapFlyMissionState = StateHelper.PUBLIC_TAP_FLY_STATE;
        for(int v = 0; v < arr_tapFlyMissionState.length; ++v) {
            TapFlyMissionState tapFlyMissionState0 = arr_tapFlyMissionState[v];
            if(tapFlyMissionState0.equals(missionState0)) {
                return tapFlyMissionState0;
            }
        }
        return missionState0 == TapFlyMissionState.EXECUTION_STARTING ? TapFlyMissionState.EXECUTING : TapFlyMissionState.UNKNOWN;
    }

    public static WaypointMissionState convertToWaypointPublicState(MissionState missionState0) {
    }
}

