package com.dji.industry.pilot.flighthub.center;

import android.view.View;
import butterknife.Unbinder;

public class FlightHubCenterActivity_ViewBinding implements Unbinder {
    private FlightHubCenterActivity exC;

    public FlightHubCenterActivity_ViewBinding(FlightHubCenterActivity flightHubCenterActivity0) {
    }

    public FlightHubCenterActivity_ViewBinding(FlightHubCenterActivity flightHubCenterActivity0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        FlightHubCenterActivity flightHubCenterActivity0 = this.exC;
        if(flightHubCenterActivity0 != null) {
            this.exC = null;
            flightHubCenterActivity0.toolbar = null;
            flightHubCenterActivity0.mTitleTv = null;
            flightHubCenterActivity0.mMenuLayout = null;
            flightHubCenterActivity0.mDetailsLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

