package com.dji.industry.pilot.missionflight.library.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;

public class WaypointCreateTypePopup_ViewBinding implements Unbinder {
    private WaypointCreateTypePopup fAh;
    private View fAi;
    private View fAj;
    private View fzJ;

    public WaypointCreateTypePopup_ViewBinding(WaypointCreateTypePopup waypointCreateTypePopup0, View view0) {
        this.fAh = waypointCreateTypePopup0;
        View view1 = Utils.findRequiredView(view0, 0x7F0A10F2, "method \'onMissionTypeClick\'");  // id:waypoint_add_on_map
        this.fAi = view1;
        view1.setOnClickListener(new DebouncingOnClickListener(waypointCreateTypePopup0) {
            final WaypointCreateTypePopup fAk;
            final WaypointCreateTypePopup_ViewBinding fAl;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
        View view2 = Utils.findRequiredView(view0, 0x7F0A10F1, "method \'onMissionTypeClick\'");  // id:waypoint_add_on_fly
        this.fAj = view2;
        view2.setOnClickListener(new DebouncingOnClickListener(waypointCreateTypePopup0) {
            final WaypointCreateTypePopup fAk;
            final WaypointCreateTypePopup_ViewBinding fAl;

            {
                WaypointCreateTypePopup_ViewBinding.this = waypointCreateTypePopup_ViewBinding0;
                this.fAk = waypointCreateTypePopup0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fAk.onMissionTypeClick(view0);
            }
        });
        View view3 = Utils.findRequiredView(view0, 0x7F0A0871, "method \'onBackgroundClick\'");  // id:mission_create_popup_bg
        this.fzJ = view3;
        view3.setOnClickListener(new DebouncingOnClickListener(waypointCreateTypePopup0) {
            final WaypointCreateTypePopup fAk;
            final WaypointCreateTypePopup_ViewBinding fAl;

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        });
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

