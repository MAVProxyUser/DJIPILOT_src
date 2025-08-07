package com.dji.industry.pilot.missionflight.waypoint.precise;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class PreciseMapPreview_ViewBinding implements Unbinder {
    private View fSA;
    private View fSm;
    private PreciseMapPreview fSz;

    public PreciseMapPreview_ViewBinding(PreciseMapPreview preciseMapPreview0) {
    }

    public PreciseMapPreview_ViewBinding(PreciseMapPreview preciseMapPreview0, View view0) {

        class com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMapPreview_ViewBinding.1 extends DebouncingOnClickListener {
            final PreciseMapPreview fSB;
            final PreciseMapPreview_ViewBinding fSC;

            com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMapPreview_ViewBinding.1(PreciseMapPreview_ViewBinding preciseMapPreview_ViewBinding0, PreciseMapPreview preciseMapPreview0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMapPreview_ViewBinding.2 extends DebouncingOnClickListener {
            final PreciseMapPreview fSB;
            final PreciseMapPreview_ViewBinding fSC;

            com.dji.industry.pilot.missionflight.waypoint.precise.PreciseMapPreview_ViewBinding.2(PreciseMapPreview preciseMapPreview0) {
                PreciseMapPreview_ViewBinding.this = preciseMapPreview_ViewBinding0;
                this.fSB = preciseMapPreview0;
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fSB.onCropClick();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

