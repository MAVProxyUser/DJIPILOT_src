package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500;

import android.view.View;
import android.widget.Button;
import butterknife.Unbinder;
import butterknife.internal.Utils;

public class RM500CalibrationView_ViewBinding implements Unbinder {
    private RM500CalibrationView emQ;

    public RM500CalibrationView_ViewBinding(RM500CalibrationView rM500CalibrationView0) {
    }

    public RM500CalibrationView_ViewBinding(RM500CalibrationView rM500CalibrationView0, View view0) {
        this.emQ = rM500CalibrationView0;
        rM500CalibrationView0.mInteractionBtn = (Button)Utils.findRequiredViewAsType(view0, 0x7F0A0485, "field \'mInteractionBtn\'", Button.class);  // id:fpv_rcsetting_cele_btn
        rM500CalibrationView0.mViewPager = (CalibrationViewPager)Utils.findRequiredViewAsType(view0, 0x7F0A01CF, "field \'mViewPager\'", CalibrationViewPager.class);  // id:calibration_pages
        rM500CalibrationView0.mRgStick = (CalibrationRadioButton)Utils.findRequiredViewAsType(view0, 0x7F0A0DE9, "field \'mRgStick\'", CalibrationRadioButton.class);  // id:setting_ui_rc_calibration_stick_rg
        rM500CalibrationView0.mRgWheel = (CalibrationRadioButton)Utils.findRequiredViewAsType(view0, 0x7F0A0DEB, "field \'mRgWheel\'", CalibrationRadioButton.class);  // id:setting_ui_rc_calibration_wheel_rg
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

