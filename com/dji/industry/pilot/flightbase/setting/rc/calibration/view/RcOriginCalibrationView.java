package com.dji.industry.pilot.flightbase.setting.rc.calibration.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import butterknife.Unbinder;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import dji.common.remotecontroller.AircraftMappingStyle;
import dji.common.remotecontroller.CalibrationState;
import dji.internal.logics.calibration.RemoteControllerCalibrationInfo;
import dji.internal.logics.calibration.RemoteControllerOriginCalibrationLogics.OriginCalibrationCallback;
import dji.internal.logics.calibration.RemoteControllerOriginCalibrationLogics;
import dji.keysdk.DJIKey;

public class RcOriginCalibrationView extends ScrollView implements OriginCalibrationCallback {
    private static final int MAX_CHANNEL;
    private static final int MIDDLE_VALUE;
    private static final int MIN_CHANNEL;
    private static final String TAG;
    private static final int ath;
    private View bOP;
    AircraftRepository dJo;
    RemoteControllerRepository dky;
    KeyPresenter drg;
    private static final int ekJ;
    private static final int ekK;
    private static final int ekL;
    private static final int ekM;
    private static final int ekN;
    private static final int ekO;
    private static final int ekP;
    private static final int ekQ;
    private static final int ekR;
    private static final int ekS;
    private static final int ekT;
    private static final int ekU;
    private static final int ekV;
    private int ekW;
    private RemoteControllerOriginCalibrationLogics ekX;
    DJIKey ekY;
    private boolean isRcConnected;
    TextView mBtnCele;
    DJICalProgressBar mLeftDialPgb;
    DJIStickCircleView mLeftStickView;
    DJICalProgressBar mLeftWheelPgb;
    ImageView mRcLeftWheelImage;
    LinearLayout mRcProItemLayout;
    LinearLayout mRcRightWheel;
    ImageView mRcStickImage;
    DJICalProgressBar mRightDialPgb;
    DJIStickCircleView mRightStickView;
    DJICalProgressBar mRightWheelPgb;
    TextView mTvStatus;
    TextView mTvTitle2;
    private Unbinder mUnbinder;
    private View.OnClickListener mWidgetClickListener;

    public RcOriginCalibrationView(Context context0) {
    }

    public RcOriginCalibrationView(Context context0, AttributeSet attributeSet0) {
    }

    public RcOriginCalibrationView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public RcOriginCalibrationView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Kkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
        int v3 = this.pg(v1);
        int v4 = this.pg(v2);
        DJIStickCircleView dJIStickCircleView0 = v == 0 ? this.mLeftStickView : this.mRightStickView;
        int v5 = 0;
        int v6 = v4 >= 0 ? 0 : -v4;
        if(v4 <= 0) {
            v4 = 0;
        }
        if(v3 < 0) {
            v5 = -v3;
        }
        dJIStickCircleView0.Wwwwwwwwwww(v6, (v3 <= 0 ? 0 : v3), v4, v5);
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Mm(int v, int v1) {
    }

    private void Wwwwwwwwww(int v, int v1, int v2, int v3) {
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0) {
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerCalibrationInfo remoteControllerCalibrationInfo0) {
        int v = remoteControllerCalibrationInfo0.getThrottle();
        int v1 = remoteControllerCalibrationInfo0.getRudder();
        int v2 = remoteControllerCalibrationInfo0.getElevator();
        int v3 = remoteControllerCalibrationInfo0.getAileron();
        int v4 = remoteControllerCalibrationInfo0.getGyroValue();
        int v5 = this.aKs() ? remoteControllerCalibrationInfo0.daW() : remoteControllerCalibrationInfo0.getRightGyroValue();
        int v6 = remoteControllerCalibrationInfo0.getLeftLeverValue();
        int v7 = remoteControllerCalibrationInfo0.getRightLeverValue();
        CalibrationState calibrationState0 = this.ekX.dba();
        if(CalibrationState.LIMITS == calibrationState0 || CalibrationState.QUIT == calibrationState0) {
            this.tooSimple(1, v);
            this.tooSimple(2, v1);
            this.tooSimple(4, v2);
            this.tooSimple(8, v3);
            this.tooSimple(16, v4);
            this.tooSimple(0x20, v5);
            this.tooSimple(0x40, v6);
            this.tooSimple(0x80, v7);
            if(!this.aKr()) {
                if(this.aKs()) {
                    this.mBtnCele.setEnabled(calibrationState0 == CalibrationState.QUIT);
                }
                else if((this.ekW & 0x1F) == 0x1F) {
                    if(calibrationState0 == CalibrationState.QUIT && !this.mBtnCele.isEnabled()) {
                        this.mBtnCele.setEnabled(true);
                    }
                    this.mTvStatus.setText(0x7F111B95);  // string:setting_ui_rc_finish_tip "Push all sticks throughout their maximum range 
                                                         // and repeat several times. Then press Finish to complete the calibration."
                }
            }
            else if((this.ekW & 0xFF) == 0xFF) {
                if(calibrationState0 == CalibrationState.QUIT && !this.mBtnCele.isEnabled()) {
                    this.mBtnCele.setEnabled(true);
                }
                this.mTvStatus.setText(0x7F111B95);  // string:setting_ui_rc_finish_tip "Push all sticks throughout their maximum range 
                                                     // and repeat several times. Then press Finish to complete the calibration."
            }
        }
        this.Wwwwwwwwww(v, v1, v2, v3);
        this.Mm(0, v4);
        this.Mm(1, v5);
        this.tooYoung(0, v6);
        this.tooYoung(1, v7);
    }

    private void aKl() {
    }

    private void aKm() {
    }

    private void aKn() {
    }

    private void aKo() {
    }

    private void aKp() {
    }

    private void aKq() {
    }

    private boolean aKr() {
    }

    private boolean aKs() {
    }

    @Override  // dji.internal.logics.calibration.RemoteControllerOriginCalibrationLogics$OriginCalibrationCallback
    public void aKt() {
        this.aKq();
    }

    private void an(View view0) {
    }

    private void fB(boolean z) {
    }

    private void init() {
    }

    public static void lambda$VPmDji-S1nPij3qKizVtRRlN_Dw(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$ql3rWjiKza5J4pY2eebnCQ79vqU(RcOriginCalibrationView rcOriginCalibrationView0, View view0) {
    }

    public static void lambda$x7gxdViVCYs_hQXgCJxqQgGWfkE(RcOriginCalibrationView rcOriginCalibrationView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.widget.ScrollView
    protected void onDetachedFromWindow() {
    }

    public void onDroneEventChange(DroneEvent droneEvent0) {
    }

    private int pg(int v) {
        int v1 = v < 0x400 ? -((0x400 - v) * 100 / 660) : (v - 0x400) * 100 / 660;
        if(v1 > 100) {
            return 100;
        }
        return v1 >= -100 ? v1 : -100;
    }

    private void tooSimple(int v, int v1) {
    }

    private void tooYoung(int v, int v1) {
    }

    class com.dji.industry.pilot.flightbase.setting.rc.calibration.view.RcOriginCalibrationView.1 {
        static final int[] ekZ;

        static {
            com.dji.industry.pilot.flightbase.setting.rc.calibration.view.RcOriginCalibrationView.1.ekZ = new int[AircraftMappingStyle.values().length];
            try {
                com.dji.industry.pilot.flightbase.setting.rc.calibration.view.RcOriginCalibrationView.1.ekZ[AircraftMappingStyle.STYLE_1.ordinal()] = 1;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rc.calibration.view.RcOriginCalibrationView.1.ekZ[AircraftMappingStyle.STYLE_2.ordinal()] = 2;
            }
            catch(NoSuchFieldError unused_ex) {
            }
            try {
                com.dji.industry.pilot.flightbase.setting.rc.calibration.view.RcOriginCalibrationView.1.ekZ[AircraftMappingStyle.STYLE_3.ordinal()] = 3;
            }
            catch(NoSuchFieldError unused_ex) {
            }
        }
    }

}

