package com.dji.industry.pilot.missionflight.waypoint.setting.convertor;

import com.dji.industry.pandora.utils.AndUtil;
import dji.thirdparty.afinal.core.Arrays;
import java.util.List;

public class WaypointTurnModeOption extends BaseOption {
    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.BaseOption
    protected List buP() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.BaseOption
    protected List buQ() {
        return Arrays.asList(AndUtil.ja(0x7F030055));  // array:mission_edit_aircraft_rotate_array
    }
}

