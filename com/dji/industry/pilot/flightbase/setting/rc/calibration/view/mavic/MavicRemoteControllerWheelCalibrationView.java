package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.dji.industry.pandora.logger.LogUtil;

public class MavicRemoteControllerWheelCalibrationView extends View {
    private static final int Hz;
    private static final String TAG;
    private Paint bitmapPaint;
    private Bitmap elK;
    private static final int elL;
    private int elO;
    private int elP;
    double emA;
    private Paint eml;
    private static final int emn;
    private static final int emo;
    private static final int emp;
    private static final double emq;
    private static final double emr;
    private static final double ems;
    private Bitmap emt;
    private Bitmap emu;
    private float emv;
    private float emw;
    private float emx;
    private float emy;
    private boolean emz;

    static {
        MavicRemoteControllerWheelCalibrationView.Hz = MavicRemoteControllerWheelCalibrationView.dpToPx(15);
        MavicRemoteControllerWheelCalibrationView.emn = MavicRemoteControllerWheelCalibrationView.dpToPx(70);
        MavicRemoteControllerWheelCalibrationView.emo = MavicRemoteControllerWheelCalibrationView.dpToPx(0x73);
        MavicRemoteControllerWheelCalibrationView.emp = MavicRemoteControllerWheelCalibrationView.dpToPx(20);
        MavicRemoteControllerWheelCalibrationView.emq = (double)MavicRemoteControllerWheelCalibrationView.dpToPx(25);
        MavicRemoteControllerWheelCalibrationView.emr = (double)MavicRemoteControllerWheelCalibrationView.dpToPx(7);
        MavicRemoteControllerWheelCalibrationView.elL = Color.parseColor("#1FA3F6");
    }

    public MavicRemoteControllerWheelCalibrationView(Context context0) {
    }

    public MavicRemoteControllerWheelCalibrationView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public MavicRemoteControllerWheelCalibrationView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MavicRemoteControllerWheelCalibrationView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public static int dpToPx(int v) {
    }

    private void init() {
    }

    @Override  // android.view.View
    protected void onDraw(Canvas canvas0) {
        double f2;
        double f1;
        float f;
        super.onDraw(canvas0);
        canvas0.drawBitmap(this.emt, 0.0f, 0.0f, this.bitmapPaint);
        if(this.emv != -100.0f && !this.emz) {
            f = (float)(((double)MavicRemoteControllerWheelCalibrationView.emo) + MavicRemoteControllerWheelCalibrationView.emq * this.emA * -0.866025 + MavicRemoteControllerWheelCalibrationView.emr * -0.866025);
        }
        else {
            LogUtil.d("MavicRemoteController", "What");
            this.emz = true;
            f = (float)(((double)MavicRemoteControllerWheelCalibrationView.emo) + MavicRemoteControllerWheelCalibrationView.emq * this.emA * 0.866025 + MavicRemoteControllerWheelCalibrationView.emr * 0.866025);
        }
        f1 = (double)MavicRemoteControllerWheelCalibrationView.emp;
        f2 = MavicRemoteControllerWheelCalibrationView.emq * this.emA;
        canvas0.drawBitmap(this.elK, f, ((float)(f1 + f2 * 0.5)), this.bitmapPaint);
        canvas0.drawCircle(this.emx + ((float)MavicRemoteControllerWheelCalibrationView.Hz), this.emy + ((float)MavicRemoteControllerWheelCalibrationView.Hz), ((float)(MavicRemoteControllerWheelCalibrationView.Hz / 2)), this.eml);
    }

    @Override  // android.view.View
    protected void onSizeChanged(int v, int v1, int v2, int v3) {
    }

    public void setProgress(int v) {
    }

    protected void setProgressCircle(double f) {
    }
}

