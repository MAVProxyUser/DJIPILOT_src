package com.dji.industry.pilot.missionflight.waypoint.precise;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class PreciseGuideDialog_ViewBinding implements Unbinder {
    private PreciseGuideDialog fSe;
    private View fSf;
    private View fSg;
    private View fyQ;

    public PreciseGuideDialog_ViewBinding(PreciseGuideDialog preciseGuideDialog0) {
        this(preciseGuideDialog0, preciseGuideDialog0.getWindow().getDecorView());
    }

    public PreciseGuideDialog_ViewBinding(PreciseGuideDialog preciseGuideDialog0, View view0) {

        class com.dji.industry.pilot.missionflight.waypoint.precise.PreciseGuideDialog_ViewBinding.1 extends DebouncingOnClickListener {
            final PreciseGuideDialog fSh;
            final PreciseGuideDialog_ViewBinding fSi;

            com.dji.industry.pilot.missionflight.waypoint.precise.PreciseGuideDialog_ViewBinding.1(PreciseGuideDialog_ViewBinding preciseGuideDialog_ViewBinding0, PreciseGuideDialog preciseGuideDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fSh.onSave(view0);
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.precise.PreciseGuideDialog_ViewBinding.2 extends DebouncingOnClickListener {
            final PreciseGuideDialog fSh;
            final PreciseGuideDialog_ViewBinding fSi;

            com.dji.industry.pilot.missionflight.waypoint.precise.PreciseGuideDialog_ViewBinding.2(PreciseGuideDialog_ViewBinding preciseGuideDialog_ViewBinding0, PreciseGuideDialog preciseGuideDialog0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.precise.PreciseGuideDialog_ViewBinding.3 extends DebouncingOnClickListener {
            final PreciseGuideDialog fSh;
            final PreciseGuideDialog_ViewBinding fSi;

            com.dji.industry.pilot.missionflight.waypoint.precise.PreciseGuideDialog_ViewBinding.3(PreciseGuideDialog_ViewBinding preciseGuideDialog_ViewBinding0, PreciseGuideDialog preciseGuideDialog0) {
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

