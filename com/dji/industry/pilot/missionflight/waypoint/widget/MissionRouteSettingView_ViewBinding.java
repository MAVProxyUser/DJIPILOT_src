package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class MissionRouteSettingView_ViewBinding implements Unbinder {
    private MissionRouteSettingView fXP;
    private View fXQ;

    public MissionRouteSettingView_ViewBinding(MissionRouteSettingView missionRouteSettingView0) {
    }

    public MissionRouteSettingView_ViewBinding(MissionRouteSettingView missionRouteSettingView0, View view0) {

        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionRouteSettingView_ViewBinding.1 extends DebouncingOnClickListener {
            final MissionRouteSettingView fXR;
            final MissionRouteSettingView_ViewBinding fXS;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionRouteSettingView_ViewBinding.1(MissionRouteSettingView_ViewBinding missionRouteSettingView_ViewBinding0, MissionRouteSettingView missionRouteSettingView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        MissionRouteSettingView missionRouteSettingView0 = this.fXP;
        if(missionRouteSettingView0 != null) {
            this.fXP = null;
            missionRouteSettingView0.mSpeedCell = null;
            missionRouteSettingView0.mHeightCell = null;
            missionRouteSettingView0.mDroneYawCell = null;
            missionRouteSettingView0.mGimbalControlCell = null;
            missionRouteSettingView0.mTurningModeCell = null;
            missionRouteSettingView0.mPointTypeCell = null;
            missionRouteSettingView0.mPowerSaveModeCell = null;
            missionRouteSettingView0.mCompletionActionCell = null;
            missionRouteSettingView0.mPointTypeHintBtn = null;
            this.fXQ.setOnClickListener(null);
            this.fXQ = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

