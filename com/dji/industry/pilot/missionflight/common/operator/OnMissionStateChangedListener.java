package com.dji.industry.pilot.missionflight.common.operator;

import dji.common.mission.waypoint.WaypointMissionState;

public interface OnMissionStateChangedListener {
    void onMissionStateChanged(WaypointMissionState arg1);
}

