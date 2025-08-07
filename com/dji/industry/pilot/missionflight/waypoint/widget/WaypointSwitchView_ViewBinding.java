package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class WaypointSwitchView_ViewBinding implements Unbinder {
    private View fZA;
    private WaypointSwitchView fZy;
    private View fZz;

    public WaypointSwitchView_ViewBinding(WaypointSwitchView waypointSwitchView0) {
        this(waypointSwitchView0, waypointSwitchView0);
    }

    public WaypointSwitchView_ViewBinding(WaypointSwitchView waypointSwitchView0, View view0) {

        class com.dji.industry.pilot.missionflight.waypoint.widget.WaypointSwitchView_ViewBinding.1 extends DebouncingOnClickListener {
            final WaypointSwitchView fZB;
            final WaypointSwitchView_ViewBinding fZC;

            com.dji.industry.pilot.missionflight.waypoint.widget.WaypointSwitchView_ViewBinding.1(WaypointSwitchView_ViewBinding waypointSwitchView_ViewBinding0, WaypointSwitchView waypointSwitchView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.widget.WaypointSwitchView_ViewBinding.2 extends DebouncingOnClickListener {
            final WaypointSwitchView fZB;
            final WaypointSwitchView_ViewBinding fZC;

            com.dji.industry.pilot.missionflight.waypoint.widget.WaypointSwitchView_ViewBinding.2(WaypointSwitchView_ViewBinding waypointSwitchView_ViewBinding0, WaypointSwitchView waypointSwitchView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fZB.onNextImgClicked();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

