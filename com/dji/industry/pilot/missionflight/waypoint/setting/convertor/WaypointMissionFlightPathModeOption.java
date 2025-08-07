package com.dji.industry.pilot.missionflight.waypoint.setting.convertor;

import com.dji.industry.pandora.utils.AndUtil;
import dji.common.mission.waypoint.WaypointMissionFlightPathMode;
import dji.thirdparty.afinal.core.Arrays;
import java.util.List;

public class WaypointMissionFlightPathModeOption extends BaseOption {
    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.BaseOption
    protected List buP() {
        return Arrays.asList(new WaypointMissionFlightPathMode[]{WaypointMissionFlightPathMode.NORMAL, WaypointMissionFlightPathMode.CURVED});
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.BaseOption
    protected List buQ() {
        return Arrays.asList(AndUtil.ja(0x7F03005D));  // array:mission_edit_turning_mode_array
    }
}

