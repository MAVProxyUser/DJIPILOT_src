package com.dji.industry.pilot.missionflight.common.checklist;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class MissionCheckRouteSpeedCell_ViewBinding implements Unbinder {
    private MissionCheckRouteSpeedCell fvY;
    private View fvZ;
    private View fwa;

    public MissionCheckRouteSpeedCell_ViewBinding(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
    }

    public MissionCheckRouteSpeedCell_ViewBinding(MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0, View view0) {

        class com.dji.industry.pilot.missionflight.common.checklist.MissionCheckRouteSpeedCell_ViewBinding.1 extends DebouncingOnClickListener {
            final MissionCheckRouteSpeedCell fwb;
            final MissionCheckRouteSpeedCell_ViewBinding fwc;

            com.dji.industry.pilot.missionflight.common.checklist.MissionCheckRouteSpeedCell_ViewBinding.1(MissionCheckRouteSpeedCell_ViewBinding missionCheckRouteSpeedCell_ViewBinding0, MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.common.checklist.MissionCheckRouteSpeedCell_ViewBinding.2 extends DebouncingOnClickListener {
            final MissionCheckRouteSpeedCell fwb;
            final MissionCheckRouteSpeedCell_ViewBinding fwc;

            com.dji.industry.pilot.missionflight.common.checklist.MissionCheckRouteSpeedCell_ViewBinding.2(MissionCheckRouteSpeedCell_ViewBinding missionCheckRouteSpeedCell_ViewBinding0, MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        MissionCheckRouteSpeedCell missionCheckRouteSpeedCell0 = this.fvY;
        if(missionCheckRouteSpeedCell0 != null) {
            this.fvY = null;
            missionCheckRouteSpeedCell0.mSpeedValue = null;
            missionCheckRouteSpeedCell0.mIncreaseBtn = null;
            missionCheckRouteSpeedCell0.mDecreaseBtn = null;
            missionCheckRouteSpeedCell0.mSeekBar = null;
            this.fvZ.setOnClickListener(null);
            this.fvZ = null;
            this.fwa.setOnClickListener(null);
            this.fwa = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

