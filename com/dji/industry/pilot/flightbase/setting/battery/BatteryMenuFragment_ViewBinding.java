package com.dji.industry.pilot.flightbase.setting.battery;

import android.view.View;
import butterknife.Unbinder;

public class BatteryMenuFragment_ViewBinding implements Unbinder {
    private BatteryMenuFragment dNs;

    public BatteryMenuFragment_ViewBinding(BatteryMenuFragment batteryMenuFragment0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        BatteryMenuFragment batteryMenuFragment0 = this.dNs;
        if(batteryMenuFragment0 != null) {
            this.dNs = null;
            batteryMenuFragment0.mBatteryDetailTv = null;
            batteryMenuFragment0.mBatteryInfoGroup = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

