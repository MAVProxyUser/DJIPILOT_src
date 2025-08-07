package com.dji.industry.pilot.missionflight.waypoint.setting.convertor;

import dji.common.mission.waypoint.WaypointMissionFinishedAction;
import dji.thirdparty.afinal.core.Arrays;
import java.util.List;

public class WaypointMissionFinishedActionOption extends BaseOption {
    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.BaseOption
    protected List buP() {
        return Arrays.asList(new WaypointMissionFinishedAction[]{WaypointMissionFinishedAction.NO_ACTION, WaypointMissionFinishedAction.GO_HOME, WaypointMissionFinishedAction.AUTO_LAND, WaypointMissionFinishedAction.GO_FIRST_WAYPOINT});
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.BaseOption
    protected List buQ() {
    }
}

