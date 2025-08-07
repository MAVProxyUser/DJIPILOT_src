package com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class RcSlaveStickModeView_ViewBinding implements Unbinder {
    private RcSlaveStickModeView enr;

    public RcSlaveStickModeView_ViewBinding(RcSlaveStickModeView rcSlaveStickModeView0) {
    }

    public RcSlaveStickModeView_ViewBinding(RcSlaveStickModeView rcSlaveStickModeView0, View view0) {
        this.enr = rcSlaveStickModeView0;
        rcSlaveStickModeView0.mStickModeLayout1 = Utils.findRequiredView(view0, 0x7F0A0D58, "field \'mStickModeLayout1\'");  // id:setting_menu_rc_slave_stick_mode_layout_1
        rcSlaveStickModeView0.mStickModeLayout2 = Utils.findRequiredView(view0, 0x7F0A0D59, "field \'mStickModeLayout2\'");  // id:setting_menu_rc_slave_stick_mode_layout_2
        rcSlaveStickModeView0.mStickModeLayout3 = Utils.findRequiredView(view0, 0x7F0A0D5A, "field \'mStickModeLayout3\'");  // id:setting_menu_rc_slave_stick_mode_layout_3
        rcSlaveStickModeView0.mStickModeLayout4 = Utils.findRequiredView(view0, 0x7F0A0D5B, "field \'mStickModeLayout4\'");  // id:setting_menu_rc_slave_stick_mode_layout_4
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

