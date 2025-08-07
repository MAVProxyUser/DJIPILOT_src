package com.dji.industry.pilot.flightbase.setting.rc.controllermode.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class RcSlaveStickModeWidget_ViewBinding implements Unbinder {
    private RcSlaveStickModeWidget ent;

    public RcSlaveStickModeWidget_ViewBinding(RcSlaveStickModeWidget rcSlaveStickModeWidget0) {
        this(rcSlaveStickModeWidget0, rcSlaveStickModeWidget0);
    }

    public RcSlaveStickModeWidget_ViewBinding(RcSlaveStickModeWidget rcSlaveStickModeWidget0, View view0) {
        this.ent = rcSlaveStickModeWidget0;
        rcSlaveStickModeWidget0.mTvModeName = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B2C, "field \'mTvModeName\'", TextView.class);  // id:rc_setting_slave_stick_mode_name
        rcSlaveStickModeWidget0.mIvModeLeft = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0B2A, "field \'mIvModeLeft\'", ImageView.class);  // id:rc_setting_slave_stick_mode_left
        rcSlaveStickModeWidget0.mIvModeRight = (ImageView)Utils.findRequiredViewAsType(view0, 0x7F0A0B2D, "field \'mIvModeRight\'", ImageView.class);  // id:rc_setting_slave_stick_mode_right
        rcSlaveStickModeWidget0.mTvModeLeftDesc = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B2B, "field \'mTvModeLeftDesc\'", TextView.class);  // id:rc_setting_slave_stick_mode_left_desc
        rcSlaveStickModeWidget0.mTvModeRightDesc = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B2E, "field \'mTvModeRightDesc\'", TextView.class);  // id:rc_setting_slave_stick_mode_right_desc
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

