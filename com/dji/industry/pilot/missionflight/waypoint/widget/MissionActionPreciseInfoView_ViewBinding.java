package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import butterknife.Unbinder;

public class MissionActionPreciseInfoView_ViewBinding implements Unbinder {
    private MissionActionPreciseInfoView fVZ;

    public MissionActionPreciseInfoView_ViewBinding(MissionActionPreciseInfoView missionActionPreciseInfoView0) {
    }

    public MissionActionPreciseInfoView_ViewBinding(MissionActionPreciseInfoView missionActionPreciseInfoView0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        MissionActionPreciseInfoView missionActionPreciseInfoView0 = this.fVZ;
        if(missionActionPreciseInfoView0 != null) {
            this.fVZ = null;
            missionActionPreciseInfoView0.gimbalPitch = null;
            missionActionPreciseInfoView0.gimbalYaw = null;
            missionActionPreciseInfoView0.droneYaw = null;
            missionActionPreciseInfoView0.cameraZoom = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

