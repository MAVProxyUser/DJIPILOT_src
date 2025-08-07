package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic;

import android.view.View;
import android.widget.FrameLayout;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class MavicRcCalibrationView_ViewBinding implements Unbinder {
    private MavicRcCalibrationView ele;

    public MavicRcCalibrationView_ViewBinding(MavicRcCalibrationView mavicRcCalibrationView0) {
        this(mavicRcCalibrationView0, mavicRcCalibrationView0);
    }

    public MavicRcCalibrationView_ViewBinding(MavicRcCalibrationView mavicRcCalibrationView0, View view0) {
        this.ele = mavicRcCalibrationView0;
        mavicRcCalibrationView0.mFrameLayout = (FrameLayout)Utils.findRequiredViewAsType(view0, 0x7F0A0B16, "field \'mFrameLayout\'", FrameLayout.class);  // id:rc_mavic_calibration_container
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

