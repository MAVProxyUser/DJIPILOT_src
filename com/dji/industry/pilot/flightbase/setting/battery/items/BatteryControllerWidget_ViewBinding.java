package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.view.View;
import butterknife.Unbinder;

public class BatteryControllerWidget_ViewBinding implements Unbinder {
    private BatteryControllerWidget dNN;

    public BatteryControllerWidget_ViewBinding(BatteryControllerWidget batteryControllerWidget0) {
    }

    public BatteryControllerWidget_ViewBinding(BatteryControllerWidget batteryControllerWidget0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        BatteryControllerWidget batteryControllerWidget0 = this.dNN;
        if(batteryControllerWidget0 != null) {
            this.dNN = null;
            batteryControllerWidget0.mSettingMenuBatterySuperLowBattery = null;
            batteryControllerWidget0.mSettingMenuBatteryLowBattery = null;
            batteryControllerWidget0.mSettingMenuBatteryDischargeTime = null;
            batteryControllerWidget0.mSettingMenuBatteryDischargeTime1 = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

