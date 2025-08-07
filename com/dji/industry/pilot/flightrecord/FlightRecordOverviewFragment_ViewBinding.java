package com.dji.industry.pilot.flightrecord;

import android.view.View;
import butterknife.Unbinder;

public class FlightRecordOverviewFragment_ViewBinding implements Unbinder {
    private FlightRecordOverviewFragment ezQ;

    public FlightRecordOverviewFragment_ViewBinding(FlightRecordOverviewFragment flightRecordOverviewFragment0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        FlightRecordOverviewFragment flightRecordOverviewFragment0 = this.ezQ;
        if(flightRecordOverviewFragment0 != null) {
            this.ezQ = null;
            flightRecordOverviewFragment0.mTotalTimeIv = null;
            flightRecordOverviewFragment0.mTotalDistanceIv = null;
            flightRecordOverviewFragment0.mTotalTimesIv = null;
            flightRecordOverviewFragment0.mFootprintLayoutLy = null;
            flightRecordOverviewFragment0.mFootprintCoverLy = null;
            flightRecordOverviewFragment0.mTopDistanceTv = null;
            flightRecordOverviewFragment0.mTopSpeedTv = null;
            flightRecordOverviewFragment0.mTopAltitudeTv = null;
            flightRecordOverviewFragment0.mFlightRecordTotalTimeIv = null;
            flightRecordOverviewFragment0.mFlightRecordTotalDistanceIv = null;
            flightRecordOverviewFragment0.mFlightRecordTotalTimesIv = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

