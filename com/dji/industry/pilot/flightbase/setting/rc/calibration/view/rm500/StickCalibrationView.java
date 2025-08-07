package com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.common.remotecontroller.CalibrationState;
import dji.internal.logics.calibration.CalibrationCallback;
import dji.internal.logics.calibration.RM500CalibrationLogic;
import dji.internal.logics.calibration.RemoteControllerCalibrationInfo;
import dji.keysdk.DJIKey;
import dji.log.DJILog;
import dji.midware.data.model.P3.DataRcSetCalibration.MODE;
import dji.midware.data.model.P3.DataRcSetCalibration;

public class StickCalibrationView extends LinearLayout implements KeyView, IRcCalibrationView, CalibrationCallback {
    private static final int MAX_CHANNEL;
    private static final int MIDDLE_VALUE;
    private static final int MIN_CHANNEL;
    private final String TAG;
    private KeyPresenter drg;
    private DJIKey dsT;
    private static final int ekT;
    private static final int ekU;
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
    private CalibrationState emO;
    private int emR;
    private int emS;
    private int emT;
    private int emU;
    private int emV;
    private int emW;
    private int emX;
    private int emY;
    private boolean emZ;
    private OnCalibrationListener ena;
    protected HallStickCalibrationView mLeftJoystick;
    protected HallStickCalibrationView mRightJoystick;

    public StickCalibrationView(Context context0, AttributeSet attributeSet0) {
    }

    private void Kkkkkkkkkkkkkkkkk(int v, int v1, int v2) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.IRcCalibrationView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0) {
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CalibrationState calibrationState0) {
    }

    @Override  // dji.internal.logics.calibration.CalibrationCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerCalibrationInfo remoteControllerCalibrationInfo0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rc.calibration.view.rm500.IRcCalibrationView
    public boolean aKB() {
    }

    private void aKp() {
    }

    private void init() {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elg);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elh);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eli);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elj);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elk);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ell);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elm);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eln);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.elo);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dsT);
        this.drg.onStart();
        RM500CalibrationLogic.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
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

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
        DJILog.d("eleven", "key=" + dJIKey0 + " value=" + object0, new Object[0]);
        if(this.emO == CalibrationState.TIMEOUT) {
            this.reset();
            return;
        }
        if(!dJIKey0.equals(this.dsT)) {
            int v = (int)(((Integer)object0));
            if(dJIKey0.equals(this.elg)) {
                this.mLeftJoystick.setSegmentNum(v);
                this.mRightJoystick.setSegmentNum(v);
            }
            if((this.mLeftJoystick.aKz()) && (this.mRightJoystick.aKz()) && (DataRcSetCalibration.getInstance().dwK().equals(MODE.Limits))) {
                if(dJIKey0.equals(this.elh)) {
                    this.emV = v;
                }
                else if(dJIKey0.equals(this.eli)) {
                    this.emX = v;
                }
                else if(dJIKey0.equals(this.elj)) {
                    this.emW = v;
                }
                else if(dJIKey0.equals(this.elk)) {
                    this.emY = v;
                }
                else if(dJIKey0.equals(this.ell)) {
                    this.emR = v;
                }
                else if(dJIKey0.equals(this.elm)) {
                    this.emT = v;
                }
                else if(dJIKey0.equals(this.eln)) {
                    this.emS = v;
                }
                else if(dJIKey0.equals(this.elo)) {
                    this.emU = v;
                }
                if((dJIKey0.equals(this.elh)) || (dJIKey0.equals(this.eli)) || (dJIKey0.equals(this.elj)) || (dJIKey0.equals(this.elk))) {
                    this.mRightJoystick.Wwwwwwwww(this.emY, this.emV, this.emW, this.emX);
                }
                if((dJIKey0.equals(this.ell)) || (dJIKey0.equals(this.elm)) || (dJIKey0.equals(this.eln)) || (dJIKey0.equals(this.elo))) {
                    this.mLeftJoystick.Wwwwwwwww(this.emU, this.emR, this.emS, this.emT);
                }
                if(this.emY == 0x7FFF && this.emV == 0x7FFF && this.emX == 0x7FFF && this.emW == 0x7FFF && this.emU == 0x7FFF && this.emR == 0x7FFF && this.emT == 0x7FFF && this.emS == 0x7FFF) {
                    this.emZ = true;
                    if(this.aKB()) {
                        OnCalibrationListener onCalibrationListener0 = this.ena;
                        if(onCalibrationListener0 != null) {
                            onCalibrationListener0.pl(1);
                            return;
                        }
                    }
                }
            }
            else {
                this.reset();
            }
        }
        else if(!((Boolean)object0).booleanValue()) {
            this.reset();
            return;
        }
    }
}

