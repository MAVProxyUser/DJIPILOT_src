package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import butterknife.Unbinder;

public class MissionSettingHomeView_ViewBinding implements Unbinder {
    private MissionSettingHomeView fYk;

    public MissionSettingHomeView_ViewBinding(MissionSettingHomeView missionSettingHomeView0) {
    }

    public MissionSettingHomeView_ViewBinding(MissionSettingHomeView missionSettingHomeView0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        MissionSettingHomeView missionSettingHomeView0 = this.fYk;
        if(missionSettingHomeView0 != null) {
            this.fYk = null;
            missionSettingHomeView0.nameText = null;
            missionSettingHomeView0.chooseDroneSpinner = null;
            missionSettingHomeView0.gimbalSettingView = null;
            missionSettingHomeView0.advanceSettingSwitch = null;
            missionSettingHomeView0.droneHeightModeView = null;
            missionSettingHomeView0.droneHeightTabView = null;
            missionSettingHomeView0.droneHeightModeDesc = null;
            missionSettingHomeView0.missionEditAdvanceSettingView = null;
            missionSettingHomeView0.missionDroneHeightModeView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

