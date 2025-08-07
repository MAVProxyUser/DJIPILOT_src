package com.dji.industry.pilot.flightbase.setting.battery;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pilot.flightbase.setting.battery.items.BatteryInfoDetailView;

public class BatteryInfoDetailFragment_ViewBinding implements Unbinder {
    private BatteryInfoDetailFragment dNq;

    public BatteryInfoDetailFragment_ViewBinding(BatteryInfoDetailFragment batteryInfoDetailFragment0, View view0) {
        this.dNq = batteryInfoDetailFragment0;
        batteryInfoDetailFragment0.mBatteryInfoView = (BatteryInfoDetailView)Utils.findRequiredViewAsType(view0, 0x7F0A0C84, "field \'mBatteryInfoView\'", BatteryInfoDetailView.class);  // id:setting_menu_battery_info_detail
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        BatteryInfoDetailFragment batteryInfoDetailFragment0 = this.dNq;
        if(batteryInfoDetailFragment0 != null) {
            this.dNq = null;
            batteryInfoDetailFragment0.mBatteryInfoView = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

