package dji.sdk.mission.activetrack;

import dji.common.mission.activetrack.ActiveTrackMissionEvent;

public interface ActiveTrackMissionOperatorListener {
    void onUpdate(ActiveTrackMissionEvent arg1);
}

