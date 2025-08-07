package com.dji.industry.pilot.flightbase.setting.rc.calibration.view;

import android.view.View;
import butterknife.Unbinder;

public class RcOriginCalibrationView_ViewBinding implements Unbinder {
    private RcOriginCalibrationView elb;

    public RcOriginCalibrationView_ViewBinding(RcOriginCalibrationView rcOriginCalibrationView0) {
    }

    public RcOriginCalibrationView_ViewBinding(RcOriginCalibrationView rcOriginCalibrationView0, View view0) {
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
        RcOriginCalibrationView rcOriginCalibrationView0 = this.elb;
        if(rcOriginCalibrationView0 != null) {
            this.elb = null;
            rcOriginCalibrationView0.mLeftStickView = null;
            rcOriginCalibrationView0.mRightStickView = null;
            rcOriginCalibrationView0.mLeftWheelPgb = null;
            rcOriginCalibrationView0.mRightWheelPgb = null;
            rcOriginCalibrationView0.mRcRightWheel = null;
            rcOriginCalibrationView0.mLeftDialPgb = null;
            rcOriginCalibrationView0.mRightDialPgb = null;
            rcOriginCalibrationView0.mBtnCele = null;
            rcOriginCalibrationView0.mTvStatus = null;
            rcOriginCalibrationView0.mTvTitle2 = null;
            rcOriginCalibrationView0.mRcStickImage = null;
            rcOriginCalibrationView0.mRcLeftWheelImage = null;
            rcOriginCalibrationView0.mRcProItemLayout = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}

