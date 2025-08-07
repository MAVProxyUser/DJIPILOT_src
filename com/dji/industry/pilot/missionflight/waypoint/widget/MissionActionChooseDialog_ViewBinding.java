package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import butterknife.Unbinder;

public class MissionActionChooseDialog_ViewBinding implements Unbinder {
    private MissionActionChooseDialog fVY;

    public MissionActionChooseDialog_ViewBinding(MissionActionChooseDialog missionActionChooseDialog0) {
    }

    public MissionActionChooseDialog_ViewBinding(MissionActionChooseDialog missionActionChooseDialog0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        MissionActionChooseDialog missionActionChooseDialog0 = this.fVY;
        if(missionActionChooseDialog0 != null) {
            this.fVY = null;
            missionActionChooseDialog0.closeBtn = null;
            missionActionChooseDialog0.cameraList = null;
            missionActionChooseDialog0.cameraActionList = null;
            missionActionChooseDialog0.droneActionList = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

