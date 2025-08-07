package com.dji.industry.pilot.missionflight.waypoint.setting.convertor;

import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.thirdparty.afinal.core.Arrays;
import java.util.List;

public class WaypointHeadingModeOptionWithoutPoi extends WaypointHeadingModeOption {
    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointHeadingModeOption
    protected List buP() {
        return Arrays.asList(new WaypointMissionHeadingMode[]{WaypointMissionHeadingMode.AUTO, WaypointMissionHeadingMode.CONTROL_BY_REMOTE_CONTROLLER, WaypointMissionHeadingMode.USING_INITIAL_DIRECTION, WaypointMissionHeadingMode.USING_WAYPOINT_HEADING});
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointHeadingModeOption
    protected List buQ() {
    }
}

