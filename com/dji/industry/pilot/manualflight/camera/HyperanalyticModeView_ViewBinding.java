package com.dji.industry.pilot.manualflight.camera;

import android.view.View;
import butterknife.Unbinder;

public class HyperanalyticModeView_ViewBinding implements Unbinder {
    private HyperanalyticModeView eYl;

    public HyperanalyticModeView_ViewBinding(HyperanalyticModeView hyperanalyticModeView0) {
        this(hyperanalyticModeView0, hyperanalyticModeView0);
    }

    public HyperanalyticModeView_ViewBinding(HyperanalyticModeView hyperanalyticModeView0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        HyperanalyticModeView hyperanalyticModeView0 = this.eYl;
        if(hyperanalyticModeView0 != null) {
            this.eYl = null;
            hyperanalyticModeView0.mAreaView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

