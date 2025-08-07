package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class MissionMapToolbar_ViewBinding implements Unbinder {
    private View dHc;
    private View dHd;
    private View dHe;
    private MissionMapToolbar fXD;
    private View fXE;

    public MissionMapToolbar_ViewBinding(MissionMapToolbar missionMapToolbar0) {
    }

    public MissionMapToolbar_ViewBinding(MissionMapToolbar missionMapToolbar0, View view0) {

        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionMapToolbar_ViewBinding.1 extends DebouncingOnClickListener {
            final MissionMapToolbar fXF;
            final MissionMapToolbar_ViewBinding fXG;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionMapToolbar_ViewBinding.1(MissionMapToolbar_ViewBinding missionMapToolbar_ViewBinding0, MissionMapToolbar missionMapToolbar0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fXF.onToolbarButtonClick(view0);
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionMapToolbar_ViewBinding.2 extends DebouncingOnClickListener {
            final MissionMapToolbar fXF;
            final MissionMapToolbar_ViewBinding fXG;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionMapToolbar_ViewBinding.2(MissionMapToolbar_ViewBinding missionMapToolbar_ViewBinding0, MissionMapToolbar missionMapToolbar0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionMapToolbar_ViewBinding.3 extends DebouncingOnClickListener {
            final MissionMapToolbar fXF;
            final MissionMapToolbar_ViewBinding fXG;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionMapToolbar_ViewBinding.3(MissionMapToolbar_ViewBinding missionMapToolbar_ViewBinding0, MissionMapToolbar missionMapToolbar0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionMapToolbar_ViewBinding.4 extends DebouncingOnClickListener {
            final MissionMapToolbar fXF;
            final MissionMapToolbar_ViewBinding fXG;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionMapToolbar_ViewBinding.4(MissionMapToolbar missionMapToolbar0) {
                MissionMapToolbar_ViewBinding.this = missionMapToolbar_ViewBinding0;
                this.fXF = missionMapToolbar0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

