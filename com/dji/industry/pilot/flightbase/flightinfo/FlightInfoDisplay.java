package com.dji.industry.pilot.flightbase.flightinfo;

import android.view.View;
import com.dji.industry.pilot.common.event.SimpleEvent;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.LensIndex;
import com.dji.industry.pilot.flightbase.avoidance.OmniPerceptionRadarSoundAlert;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel.CameraListener;
import com.dji.industry.pilot.tracking.TrackingLiveStreamModel;

public class FlightInfoDisplay implements IFlightInfoDisplay {
    private View dye;
    private final TrackingLiveStreamModel dyf;
    private View dyg;
    private FlightInfoPanel dyh;
    private View dyi;
    private View dyj;
    private View dyk;
    private boolean dyl;
    private int dym;
    private boolean dyn;
    private final OmniPerceptionRadarSoundAlert dyo;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightInfoDisplay flightInfoDisplay0, int v) {
        flightInfoDisplay0.ng(v);
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.IFlightInfoDisplay
    public void Z(View view0) {

        class com.dji.industry.pilot.flightbase.flightinfo.FlightInfoDisplay.1 implements CameraListener {
            final FlightInfoDisplay dyp;

            com.dji.industry.pilot.flightbase.flightinfo.FlightInfoDisplay.1(FlightInfoDisplay flightInfoDisplay0) {
            }

            @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LensIndex lensIndex0) {
            }

            @Override  // com.dji.industry.pilot.tracking.TrackingLiveStreamModel$CameraListener
            public void tooSimple(CameraIndex cameraIndex0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.IFlightInfoDisplay
    public void ats() {
        if(this.dye == null) {
            return;
        }
        if(this.dyl) {
            this.atu();
        }
        else {
            this.att();
        }
        this.ng(this.dym);
    }

    private void att() {
    }

    private void atu() {
    }

    public static boolean atv() {
    }

    public static boolean atw() {
    }

    private void atx() {
    }

    private void aty() {
    }

    private void atz() {
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.IFlightInfoDisplay
    public void destroy() {
    }

    private void dm(boolean z) {
    }

    @Override  // com.dji.industry.pilot.flightbase.flightinfo.IFlightInfoDisplay
    public View getView() {
    }

    private void ng(int v) {
    }

    public void onDataDisplayVisibilityChanged(SimpleEvent simpleEvent0) {
    }
}

