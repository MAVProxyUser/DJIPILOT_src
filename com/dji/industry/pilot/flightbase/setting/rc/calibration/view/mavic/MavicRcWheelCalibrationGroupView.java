package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View;
import butterknife.Unbinder;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.layout.DividerLinearLayout;
import dji.common.remotecontroller.CalibrationState;
import dji.internal.logics.calibration.CalibrationCallback;
import dji.internal.logics.calibration.RemoteControllerCalibrationInfo;

public class MavicRcWheelCalibrationGroupView extends DividerLinearLayout implements CalibrationCallback {
    public interface IMavicRcWheelCalibrationListener {
        void aKv();
    }

    private static final int MAX_CHANNEL;
    private static final int MIDDLE_VALUE;
    private static final int MIN_CHANNEL;
    private static final String TAG;
    private View bOP;
    private CalibrationState elA;
    private IMavicRcWheelCalibrationListener elE;
    private Handler handler;
    private Unbinder mUnbinder;
    MavicRemoteControllerWheelCalibrationView wheelCalibrationView;

    public MavicRcWheelCalibrationGroupView(Context context0) {
    }

    public MavicRcWheelCalibrationGroupView(Context context0, AttributeSet attributeSet0) {
    }

    public MavicRcWheelCalibrationGroupView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MavicRcWheelCalibrationGroupView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0) {
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerCalibrationInfo remoteControllerCalibrationInfo0) {
    }

    private void aKx() {
    }

    private void aKy() {
        LogUtil.e("WheelCalibration", "Quit");
        new Builder(this.getContext()).gj(0x7F111B6D).gs(0x7F1100F4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MavicRcWheelCalibrationGroupView.FSKy0v73aWYkSdPRgiut5HJGcCo(this)).QY().show();  // string:setting_ui_rc_calibration_status_finish "Remote Controller Calibration Completed"
    }

    private void addListener() {
    }

    private void init() {
    }

    public static void lambda$FSKy0v73aWYkSdPRgiut5HJGcCo(MavicRcWheelCalibrationGroupView mavicRcWheelCalibrationGroupView0, DialogInterface dialogInterface0) {
    }

    public static void lambda$WY1I6Ejhl1TIV2rvg_7daFiQLj4(MavicRcWheelCalibrationGroupView mavicRcWheelCalibrationGroupView0) {
    }

    public static void lambda$X0AjVfBz7z_XW5b_9N6GWXQQgGA(MavicRcWheelCalibrationGroupView mavicRcWheelCalibrationGroupView0) {
    }

    public static void lambda$izDS8heuccJfTZ-2IBv5AyMJynA(MavicRcWheelCalibrationGroupView mavicRcWheelCalibrationGroupView0, DialogInterface dialogInterface0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    private int pg(int v) {
    }

    private void ph(int v) {
    }

    private void removeListener() {
    }

    public void setListener(IMavicRcWheelCalibrationListener mavicRcWheelCalibrationGroupView$IMavicRcWheelCalibrationListener0) {
    }
}

