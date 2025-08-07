package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class AdjustableEditorCell_ViewBinding implements Unbinder {
    private AdjustableEditorCell fVo;
    private View fVp;
    private View fVq;

    public AdjustableEditorCell_ViewBinding(AdjustableEditorCell adjustableEditorCell0) {
    }

    public AdjustableEditorCell_ViewBinding(AdjustableEditorCell adjustableEditorCell0, View view0) {

        class com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell_ViewBinding.1 extends DebouncingOnClickListener {
            final AdjustableEditorCell fVr;
            final AdjustableEditorCell_ViewBinding fVs;

            com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell_ViewBinding.1(AdjustableEditorCell_ViewBinding adjustableEditorCell_ViewBinding0, AdjustableEditorCell adjustableEditorCell0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fVr.onDecreaseBtnClick();
            }
        }


        class com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell_ViewBinding.2 extends DebouncingOnClickListener {
            final AdjustableEditorCell fVr;
            final AdjustableEditorCell_ViewBinding fVs;

            com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell_ViewBinding.2(AdjustableEditorCell_ViewBinding adjustableEditorCell_ViewBinding0, AdjustableEditorCell adjustableEditorCell0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
                this.fVr.onIncreaseBtnClick();
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

