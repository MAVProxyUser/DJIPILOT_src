package com.dji.industry.pilot.flightbase.setting.rc.controllermode;

import android.view.View;
import android.widget.TextView;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class RcControllerModeFragment_ViewBinding implements Unbinder {
    private RcControllerModeFragment enl;

    public RcControllerModeFragment_ViewBinding(RcControllerModeFragment rcControllerModeFragment0, View view0) {
        this.enl = rcControllerModeFragment0;
        rcControllerModeFragment0.mRcMasterContentTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B14, "field \'mRcMasterContentTv\'", TextView.class);  // id:rc_master_stick_mode_content
        rcControllerModeFragment0.mRcSlaveContentTv = (TextView)Utils.findRequiredViewAsType(view0, 0x7F0A0B2F, "field \'mRcSlaveContentTv\'", TextView.class);  // id:rc_slave_stick_mode_content
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

