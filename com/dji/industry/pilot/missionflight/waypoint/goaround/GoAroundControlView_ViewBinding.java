package com.dji.industry.pilot.missionflight.waypoint.goaround;

import android.view.View;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.CompoundButton;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class GoAroundControlView_ViewBinding implements Unbinder {
    private GoAroundControlView fRk;
    private View fRl;
    private View fRm;
    private View fRn;
    private View fRo;
    private View fRp;

    public GoAroundControlView_ViewBinding(GoAroundControlView goAroundControlView0) {
    }

    public GoAroundControlView_ViewBinding(GoAroundControlView goAroundControlView0, View view0) {

        class com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView_ViewBinding.1 implements CompoundButton.OnCheckedChangeListener {
            final GoAroundControlView fRq;
            final GoAroundControlView_ViewBinding fRr;

            com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView_ViewBinding.1(GoAroundControlView_ViewBinding goAroundControlView_ViewBinding0, GoAroundControlView goAroundControlView0) {
            }

            @Override  // android.widget.CompoundButton$OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton0, boolean z) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView_ViewBinding.2 extends DebouncingOnClickListener {
            final GoAroundControlView fRq;
            final GoAroundControlView_ViewBinding fRr;

            com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView_ViewBinding.2(GoAroundControlView goAroundControlView0) {
                GoAroundControlView_ViewBinding.this = goAroundControlView_ViewBinding0;
                this.fRq = goAroundControlView0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView_ViewBinding.3 extends DebouncingOnClickListener {
            final GoAroundControlView fRq;
            final GoAroundControlView_ViewBinding fRr;

            com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView_ViewBinding.3(GoAroundControlView_ViewBinding goAroundControlView_ViewBinding0, GoAroundControlView goAroundControlView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView_ViewBinding.4 extends DebouncingOnClickListener {
            final GoAroundControlView fRq;
            final GoAroundControlView_ViewBinding fRr;

            com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView_ViewBinding.4(GoAroundControlView goAroundControlView0) {
                GoAroundControlView_ViewBinding.this = goAroundControlView_ViewBinding0;
                this.fRq = goAroundControlView0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView_ViewBinding.5 extends DebouncingOnClickListener {
            final GoAroundControlView fRq;
            final GoAroundControlView_ViewBinding fRr;

            com.dji.industry.pilot.missionflight.waypoint.goaround.GoAroundControlView_ViewBinding.5(GoAroundControlView_ViewBinding goAroundControlView_ViewBinding0, GoAroundControlView goAroundControlView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        GoAroundControlView goAroundControlView0 = this.fRk;
        if(goAroundControlView0 != null) {
            this.fRk = null;
            goAroundControlView0.tipsView = null;
            goAroundControlView0.tipsViewIndex = null;
            goAroundControlView0.tipsViewLayout = null;
            goAroundControlView0.startPointCheckbox = null;
            goAroundControlView0.startPointControlBtn = null;
            goAroundControlView0.cancelControlBtn = null;
            goAroundControlView0.startPointControlView = null;
            goAroundControlView0.endPointStartBtn = null;
            goAroundControlView0.endPointPreBtn = null;
            goAroundControlView0.endPointControlView = null;
            ((CompoundButton)this.fRl).setOnCheckedChangeListener(null);
            this.fRl = null;
            this.fRm.setOnClickListener(null);
            this.fRm = null;
            this.fRn.setOnClickListener(null);
            this.fRn = null;
            this.fRo.setOnClickListener(null);
            this.fRo = null;
            this.fRp.setOnClickListener(null);
            this.fRp = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

