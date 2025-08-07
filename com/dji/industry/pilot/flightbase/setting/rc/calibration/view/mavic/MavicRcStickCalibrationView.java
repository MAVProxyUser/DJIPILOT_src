package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import butterknife.Unbinder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog.Builder;
import com.dji.industry.pandora.uikit.dialog.SimpleDialog;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.event.DroneEvent;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import dji.common.remotecontroller.CalibrationState;
import dji.internal.logics.calibration.CalibrationCallback;
import dji.internal.logics.calibration.RemoteControllerCalibrationInfo;
import dji.keysdk.DJIKey;

public class MavicRcStickCalibrationView extends ScrollView implements KeyView, CalibrationCallback {
    public interface IGoToWheelCalibrationListener {
        void aKu();
    }

    private static final int MAX_CHANNEL;
    private static final int MIDDLE_VALUE;
    private static final int MIN_CHANNEL;
    private static final String TAG;
    private View bOP;
    AircraftRepository dJo;
    RemoteControllerRepository dky;
    private KeyPresenter dtQ;
    private static final int ekT;
    private static final int ekU;
    private CalibrationState elA;
    private View.OnClickListener elB;
    private View.OnClickListener elC;
    private static final int elf;
    private DJIKey elg;
    private DJIKey elh;
    private DJIKey eli;
    private DJIKey elj;
    private DJIKey elk;
    private DJIKey ell;
    private DJIKey elm;
    private DJIKey eln;
    private DJIKey elo;
    private int elp;
    private int elq;
    private int elr;
    private int els;
    private int elt;
    private int elu;
    private int elv;
    private int elw;
    private IGoToWheelCalibrationListener elx;
    private SimpleDialog ely;
    private Handler elz;
    TextView hintText;
    Button interactionBtn;
    private boolean isRcConnected;
    MavicRemoteControllerCalibrationSquareView leftJoystick;
    private Unbinder mUnbinder;
    MavicRemoteControllerCalibrationSquareView rightJoystick;

    public MavicRcStickCalibrationView(Context context0) {
        this(context0, null);
    }

    public MavicRcStickCalibrationView(Context context0, AttributeSet attributeSet0) {
    }

    public MavicRcStickCalibrationView(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MavicRcStickCalibrationView(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Kkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private static void Kkkkkkkkkkkkkkkkkkkkkkkk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Wwwwwwwwwwwwwww(DialogInterface dialogInterface0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0) {
        if(this.hintText != null && this.interactionBtn != null) {
            if(calibrationState0 != CalibrationState.NORMAL && calibrationState0 != CalibrationState.OTHER) {
                if(calibrationState0 == CalibrationState.MIDDLE) {
                    this.hintText.setVisibility(4);
                    this.interactionBtn.setEnabled(false);
                    this.interactionBtn.setText(0x7F111BB1);  // string:setting_ui_rc_start "Start"
                    return;
                }
                if(calibrationState0 == CalibrationState.LIMITS) {
                    this.hintText.setText(0x7F111B66);  // string:setting_ui_rc_calibration_hint_calibration "Push the stick as indicated. 
                                                        // Repeat."
                    this.hintText.setVisibility(0);
                    this.interactionBtn.setEnabled(false);
                    this.interactionBtn.setText(0x7F111B64);  // string:setting_ui_rc_calibration_continue "Next"
                    return;
                }
                if(calibrationState0 == CalibrationState.TIMEOUT) {
                    if(this.ely == null) {
                        this.ely = new Builder(this.getContext()).gj(0x7F111B71).gs(0x7F1100F4).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-..Lambda.MavicRcStickCalibrationView.LDofVxyhyz4M77aLrN817UNBvVk.INSTANCE).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new -..Lambda.MavicRcStickCalibrationView.JWODNHTNNLXlBgLqPtthQdQE_RA(this)).QY();  // string:setting_ui_rc_calibration_time_out "The last remote controller calibration 
                                                                                                                                                                                                                                                                                                                                    // has been time out, the calibration state will be reset."
                    }
                    if(this.ely != null && !this.ely.isShowing()) {
                        this.ely.show();
                        return;
                    }
                }
                else if(calibrationState0 == CalibrationState.QUIT) {
                    this.leftJoystick.reset();
                    this.rightJoystick.reset();
                    this.interactionBtn.setEnabled(true);
                    this.interactionBtn.setText(0x7F111B74);  // string:setting_ui_rc_cele "Calibrate"
                    this.interactionBtn.setOnClickListener(this.elB);
                    return;
                }
            }
            else {
                this.hintText.setText(0x7F111B67);  // string:setting_ui_rc_calibration_hint_start "Tap Calibrate and follow instructions."
                this.interactionBtn.setEnabled(true);
                this.interactionBtn.setText(0x7F111B74);  // string:setting_ui_rc_cele "Calibrate"
            }
        }
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0) {
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerCalibrationInfo remoteControllerCalibrationInfo0) {
    }

    private void aKl() {
    }

    private void aKp() {
    }

    private void ao(View view0) {
    }

    private void ap(View view0) {
    }

    private void init() {
    }

    public static void lambda$JWODNHTNNLXlBgLqPtthQdQE_RA(MavicRcStickCalibrationView mavicRcStickCalibrationView0, DialogInterface dialogInterface0) {
    }

    public static void lambda$LDofVxyhyz4M77aLrN817UNBvVk(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$NvIDcHwpJ8eNs-1-xQHPpw3A6LE(MavicRcStickCalibrationView mavicRcStickCalibrationView0, View view0) {
        mavicRcStickCalibrationView0.ao(view0);
    }

    public static void lambda$i-7aAw6SkM3BoZ6SgJxNIKOpXOw(MavicRcStickCalibrationView mavicRcStickCalibrationView0, CalibrationState calibrationState0) {
    }

    public static void lambda$jzdIOBl4NFYPWyIj5aKNJHih9fc(MavicRcStickCalibrationView mavicRcStickCalibrationView0, View view0) {
    }

    public static void lambda$lmRD_YprBasdiNk8uBEji6K-0kI(MaterialDialog materialDialog0, DialogAction dialogAction0) {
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
    }

    public void setListener(IGoToWheelCalibrationListener mavicRcStickCalibrationView$IGoToWheelCalibrationListener0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

