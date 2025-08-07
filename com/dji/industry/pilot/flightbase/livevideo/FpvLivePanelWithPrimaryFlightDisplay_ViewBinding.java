package com.dji.industry.pilot.flightbase.livevideo;

import android.view.View;

public class FpvLivePanelWithPrimaryFlightDisplay_ViewBinding extends FpvLivePanel_ViewBinding {
    private FpvLivePanelWithPrimaryFlightDisplay dEx;

    public FpvLivePanelWithPrimaryFlightDisplay_ViewBinding(FpvLivePanelWithPrimaryFlightDisplay fpvLivePanelWithPrimaryFlightDisplay0) {
    }

    public FpvLivePanelWithPrimaryFlightDisplay_ViewBinding(FpvLivePanelWithPrimaryFlightDisplay fpvLivePanelWithPrimaryFlightDisplay0, View view0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.livevideo.FpvLivePanel_ViewBinding
    public void unbind() {
        FpvLivePanelWithPrimaryFlightDisplay fpvLivePanelWithPrimaryFlightDisplay0 = this.dEx;
        if(fpvLivePanelWithPrimaryFlightDisplay0 != null) {
            this.dEx = null;
            fpvLivePanelWithPrimaryFlightDisplay0.mAircraftAttitudeView = null;
            super.unbind();
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

