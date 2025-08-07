package com.dji.industry.pilot.missionflight.strip.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;

public class StripAdvancedSettingsView_ViewBinding implements Unbinder {
    private View fHT;
    private StripAdvancedSettingsView fKN;

    public StripAdvancedSettingsView_ViewBinding(StripAdvancedSettingsView stripAdvancedSettingsView0) {
    }

    public StripAdvancedSettingsView_ViewBinding(StripAdvancedSettingsView stripAdvancedSettingsView0, View view0) {

        class com.dji.industry.pilot.missionflight.strip.widget.StripAdvancedSettingsView_ViewBinding.1 extends DebouncingOnClickListener {
            final StripAdvancedSettingsView fKO;
            final StripAdvancedSettingsView_ViewBinding fKP;

            com.dji.industry.pilot.missionflight.strip.widget.StripAdvancedSettingsView_ViewBinding.1(StripAdvancedSettingsView_ViewBinding stripAdvancedSettingsView_ViewBinding0, StripAdvancedSettingsView stripAdvancedSettingsView0) {
            }

            @Override  // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view0) {
            }
        }

    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        StripAdvancedSettingsView stripAdvancedSettingsView0 = this.fKN;
        if(stripAdvancedSettingsView0 != null) {
            this.fKN = null;
            stripAdvancedSettingsView0.mActionBackImg = null;
            stripAdvancedSettingsView0.mStripOverlapW = null;
            stripAdvancedSettingsView0.mStripOverlapH = null;
            stripAdvancedSettingsView0.mStripInclineOverlapW = null;
            stripAdvancedSettingsView0.mStripInclineOverlapH = null;
            stripAdvancedSettingsView0.mStripRelativeAltitude = null;
            this.fHT.setOnClickListener(null);
            this.fHT = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

