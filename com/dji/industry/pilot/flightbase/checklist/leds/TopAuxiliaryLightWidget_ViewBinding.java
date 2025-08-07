package com.dji.industry.pilot.flightbase.checklist.leds;

import android.view.View;
import butterknife.Unbinder;

public class TopAuxiliaryLightWidget_ViewBinding implements Unbinder {
    private TopAuxiliaryLightWidget dvI;

    public TopAuxiliaryLightWidget_ViewBinding(TopAuxiliaryLightWidget topAuxiliaryLightWidget0) {
    }

    public TopAuxiliaryLightWidget_ViewBinding(TopAuxiliaryLightWidget topAuxiliaryLightWidget0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        TopAuxiliaryLightWidget topAuxiliaryLightWidget0 = this.dvI;
        if(topAuxiliaryLightWidget0 != null) {
            this.dvI = null;
            topAuxiliaryLightWidget0.mTitle = null;
            topAuxiliaryLightWidget0.mModeTab = null;
            topAuxiliaryLightWidget0.mLineView = null;
            topAuxiliaryLightWidget0.mAuxIv = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

