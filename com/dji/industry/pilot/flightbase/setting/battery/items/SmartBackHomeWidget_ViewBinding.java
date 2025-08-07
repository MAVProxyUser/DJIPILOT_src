package com.dji.industry.pilot.flightbase.setting.battery.items;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;

public class SmartBackHomeWidget_ViewBinding implements Unbinder {
    private SmartBackHomeWidget dPl;

    public SmartBackHomeWidget_ViewBinding(SmartBackHomeWidget smartBackHomeWidget0) {
    }

    public SmartBackHomeWidget_ViewBinding(SmartBackHomeWidget smartBackHomeWidget0, View view0) {
        this.dPl = smartBackHomeWidget0;
        smartBackHomeWidget0.mSettingMenuBatterySmartBack = (SwitcherCell)Utils.findRequiredViewAsType(view0, 0x7F0A0C93, "field \'mSettingMenuBatterySmartBack\'", SwitcherCell.class);  // id:setting_menu_battery_smart_back
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

