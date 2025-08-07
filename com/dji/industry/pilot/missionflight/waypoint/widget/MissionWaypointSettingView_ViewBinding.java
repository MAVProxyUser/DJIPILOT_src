package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import butterknife.Unbinder;

public class MissionWaypointSettingView_ViewBinding implements Unbinder {
    private MissionWaypointSettingView fYO;

    public MissionWaypointSettingView_ViewBinding(MissionWaypointSettingView missionWaypointSettingView0) {
    }

    public MissionWaypointSettingView_ViewBinding(MissionWaypointSettingView missionWaypointSettingView0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        MissionWaypointSettingView missionWaypointSettingView0 = this.fYO;
        if(missionWaypointSettingView0 != null) {
            this.fYO = null;
            missionWaypointSettingView0.mUseWaylingHeightView = null;
            missionWaypointSettingView0.mHeightCell = null;
            missionWaypointSettingView0.mUserWaylingSpeedView = null;
            missionWaypointSettingView0.mSpeedCell = null;
            missionWaypointSettingView0.mDroneYawCell = null;
            missionWaypointSettingView0.mGimbalPitchCell = null;
            missionWaypointSettingView0.mTurningRadiusCell = null;
            missionWaypointSettingView0.mAircraftRotateCell = null;
            missionWaypointSettingView0.mCoordinateView = null;
            missionWaypointSettingView0.waypointSwitchView = null;
            missionWaypointSettingView0.waypointScrollView = null;
            missionWaypointSettingView0.mPointTypeCell = null;
            missionWaypointSettingView0.mUseWaylingPointTypeView = null;
            missionWaypointSettingView0.mActionSettingView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

