package com.dji.industry.pilot.flightbase.setting.common;

import android.view.View;
import butterknife.Unbinder;

public class UnitsMenuFragment_ViewBinding implements Unbinder {
    private UnitsMenuFragment dRr;

    public UnitsMenuFragment_ViewBinding(UnitsMenuFragment unitsMenuFragment0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        UnitsMenuFragment unitsMenuFragment0 = this.dRr;
        if(unitsMenuFragment0 != null) {
            this.dRr = null;
            unitsMenuFragment0.unitSpinner = null;
            unitsMenuFragment0.temperatureUnitSpinner = null;
            unitsMenuFragment0.gpsFormatSpinner = null;
            unitsMenuFragment0.areaFormatSpinner = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

