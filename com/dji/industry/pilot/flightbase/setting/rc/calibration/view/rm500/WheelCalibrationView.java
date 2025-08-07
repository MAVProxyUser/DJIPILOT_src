package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.dji.industry.pilot.flightbase.setting.rc.calibration.view.DJICalProgressBar;
import dji.common.remotecontroller.CalibrationState;
import dji.internal.logics.calibration.CalibrationCallback;
import dji.internal.logics.calibration.RemoteControllerCalibrationInfo;

public class WheelCalibrationView extends LinearLayout implements IRcCalibrationView, CalibrationCallback {
    private static final int MIDDLE_VALUE;
    private final String TAG;
    private static final int ekT;
    private static final int ekU;
    private CalibrationState emO;
    private OnCalibrationListener ena;
    private static final int ene;
    private CalibrationState enf;
    protected DJICalProgressBar mLeftWheelPgb;
    protected DJICalProgressBar mRightWheelPgb;

    public WheelCalibrationView(Context context0, AttributeSet attributeSet0) {
    }

    private void Mm(int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.IRcCalibrationView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0) {
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0) {
        this.emO = calibrationState0;
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerCalibrationInfo remoteControllerCalibrationInfo0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.IRcCalibrationView
    public boolean aKB() {
        return this.enf == CalibrationState.QUIT;
    }

    private void init() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // android.view.View
    protected void onFinishInflate() {
    }

    private int pg(int v) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.IRcCalibrationView
    public void removeListener() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.IRcCalibrationView
    public void reset() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.IRcCalibrationView
    public void setListener(OnCalibrationListener onCalibrationListener0) {
    }
}

