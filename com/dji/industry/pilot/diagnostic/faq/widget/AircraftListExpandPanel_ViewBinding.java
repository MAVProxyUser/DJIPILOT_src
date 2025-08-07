package com.dji.industry.pilot.diagnostic.faq.widget;

import android.view.View;
import butterknife.Unbinder;

public class AircraftListExpandPanel_ViewBinding implements Unbinder {
    private AircraftListExpandPanel dbr;

    public AircraftListExpandPanel_ViewBinding(AircraftListExpandPanel aircraftListExpandPanel0) {
        this(aircraftListExpandPanel0, aircraftListExpandPanel0);
    }

    public AircraftListExpandPanel_ViewBinding(AircraftListExpandPanel aircraftListExpandPanel0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        AircraftListExpandPanel aircraftListExpandPanel0 = this.dbr;
        if(aircraftListExpandPanel0 != null) {
            this.dbr = null;
            aircraftListExpandPanel0.mAircraftRecyclerViewExpand = null;
            aircraftListExpandPanel0.mPlaceHolder = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

