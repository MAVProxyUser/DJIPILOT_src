package com.dji.industry.pilot.flightbase.setting.rtk.item;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class RtkBatteryInfoSubWidget_ViewBinding implements Unbinder {
    private RtkBatteryInfoSubWidget eux;

    public RtkBatteryInfoSubWidget_ViewBinding(RtkBatteryInfoSubWidget rtkBatteryInfoSubWidget0) {
        this(rtkBatteryInfoSubWidget0, rtkBatteryInfoSubWidget0);
    }

    public RtkBatteryInfoSubWidget_ViewBinding(RtkBatteryInfoSubWidget rtkBatteryInfoSubWidget0, View view0) {
        this.eux = rtkBatteryInfoSubWidget0;
        rtkBatteryInfoSubWidget0.mVolumeWg = (RtkBatteryInfoItemWidget)Utils.findRequiredViewAsType(view0, 0x7F0A0BCD, "field \'mVolumeWg\'", RtkBatteryInfoItemWidget.class);  // id:rtk_battery_volume
        rtkBatteryInfoSubWidget0.mVoltageWg = (RtkBatteryInfoItemWidget)Utils.findRequiredViewAsType(view0, 0x7F0A0BCC, "field \'mVoltageWg\'", RtkBatteryInfoItemWidget.class);  // id:rtk_battery_voltage
        rtkBatteryInfoSubWidget0.mCurrentWg = (RtkBatteryInfoItemWidget)Utils.findRequiredViewAsType(view0, 0x7F0A0BC9, "field \'mCurrentWg\'", RtkBatteryInfoItemWidget.class);  // id:rtk_battery_current
        rtkBatteryInfoSubWidget0.mTemperatureWg = (RtkBatteryInfoItemWidget)Utils.findRequiredViewAsType(view0, 0x7F0A0BCB, "field \'mTemperatureWg\'", RtkBatteryInfoItemWidget.class);  // id:rtk_battery_temperature
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

