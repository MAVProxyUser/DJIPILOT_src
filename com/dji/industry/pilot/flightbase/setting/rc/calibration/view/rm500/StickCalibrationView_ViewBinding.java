package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class StickCalibrationView_ViewBinding implements Unbinder {
    private StickCalibrationView enb;

    public StickCalibrationView_ViewBinding(StickCalibrationView stickCalibrationView0) {
        this(stickCalibrationView0, stickCalibrationView0);
    }

    public StickCalibrationView_ViewBinding(StickCalibrationView stickCalibrationView0, View view0) {
        this.enb = stickCalibrationView0;
        stickCalibrationView0.mLeftJoystick = (HallStickCalibrationView)Utils.findRequiredViewAsType(view0, 0x7F0A0816, "field \'mLeftJoystick\'", HallStickCalibrationView.class);  // id:mavic_rc_calibration_left_joystick_square
        stickCalibrationView0.mRightJoystick = (HallStickCalibrationView)Utils.findRequiredViewAsType(view0, 0x7F0A0818, "field \'mRightJoystick\'", HallStickCalibrationView.class);  // id:mavic_rc_calibration_right_joystick_square
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

