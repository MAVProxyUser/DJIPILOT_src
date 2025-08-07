package com.dji.industry.pilot.missionflight.strip.widget;

import android.view.View;
import butterknife.Unbinder;

public class StripInfoPanel_ViewBinding implements Unbinder {
    private StripInfoPanel fLt;

    public StripInfoPanel_ViewBinding(StripInfoPanel stripInfoPanel0) {
        this(stripInfoPanel0, stripInfoPanel0);
    }

    public StripInfoPanel_ViewBinding(StripInfoPanel stripInfoPanel0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        StripInfoPanel stripInfoPanel0 = this.fLt;
        if(stripInfoPanel0 != null) {
            this.fLt = null;
            stripInfoPanel0.mDistanceTv = null;
            stripInfoPanel0.mEstimatedTimeTv = null;
            stripInfoPanel0.mWaypointsTv = null;
            stripInfoPanel0.mPhotosTv = null;
            stripInfoPanel0.mAreasTv = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

