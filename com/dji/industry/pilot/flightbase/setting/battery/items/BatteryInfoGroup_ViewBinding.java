package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class BatteryInfoGroup_ViewBinding implements Unbinder {
    private BatteryInfoGroup dOx;

    public BatteryInfoGroup_ViewBinding(BatteryInfoGroup batteryInfoGroup0) {
    }

    public BatteryInfoGroup_ViewBinding(BatteryInfoGroup batteryInfoGroup0, View view0) {
        this.dOx = batteryInfoGroup0;
        batteryInfoGroup0.mBatteryChargeRemaining = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0C78, "field \'mBatteryChargeRemaining\'", TextView.class);  // id:setting_menu_battery_charge_remain
        batteryInfoGroup0.mFlightTime = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0C82, "field \'mFlightTime\'", TextView.class);  // id:setting_menu_battery_fly_time
        batteryInfoGroup0.mContainer = (ViewGroup)Utils.findRequiredViewAsType(view0, 0x7F0A0C8C, "field \'mContainer\'", ViewGroup.class);  // id:setting_menu_battery_info_view_layout
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

