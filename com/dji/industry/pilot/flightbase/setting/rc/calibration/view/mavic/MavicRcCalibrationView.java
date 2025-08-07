package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import butterknife.Unbinder;
import com.dji.industry.pandora.uikit.layout.DividerRelativeLayout;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;

public class MavicRcCalibrationView extends DividerRelativeLayout implements KeyView, IGoToWheelCalibrationListener, IMavicRcWheelCalibrationListener {
    private final String TAG;
    private View bOP;
    private MavicRcStickCalibrationView elc;
    private MavicRcWheelCalibrationGroupView eld;
    FrameLayout mFrameLayout;
    private Unbinder mUnbinder;

    public MavicRcCalibrationView(Context context0) {
    }

    public MavicRcCalibrationView(Context context0, AttributeSet attributeSet0) {
    }

    public MavicRcCalibrationView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MavicRcCalibrationView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic.MavicRcStickCalibrationView$IGoToWheelCalibrationListener
    public void aKu() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic.MavicRcWheelCalibrationGroupView$IMavicRcWheelCalibrationListener
    public void aKv() {
    }

    private void aKw() {
    }

    private void init() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

