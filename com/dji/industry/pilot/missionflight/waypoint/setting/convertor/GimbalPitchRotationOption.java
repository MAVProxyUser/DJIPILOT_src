package com.dji.industry.pilot.missionflight.waypoint.setting.convertor;

import com.dji.industry.pandora.utils.AndUtil;
import dji.thirdparty.afinal.core.Arrays;
import java.util.List;

public class GimbalPitchRotationOption extends BaseOption {
    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.BaseOption
    protected List buP() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.convertor.BaseOption
    protected List buQ() {
        return Arrays.asList(AndUtil.ja(0x7F030057));  // array:mission_edit_gimbal_control_array
    }
}

