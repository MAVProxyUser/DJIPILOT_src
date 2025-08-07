package com.dji.industry.pilot.missionflight.waypoint.setting;

import com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundStep;

public interface WaypointSettingCallback {
    void btm();

    void setGoAroundStep(GoAroundStep arg1);

    void tB(int arg1);

    void tC(int arg1);

    void tF(int arg1);
}

