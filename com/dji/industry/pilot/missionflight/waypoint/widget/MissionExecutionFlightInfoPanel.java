package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import dji.keysdk.DJIKey;

public class MissionExecutionFlightInfoPanel extends FrameLayout implements KeyView {
    interface SDCardStateListener {
        void bwr();
    }

    private double dHO;
    private double dHP;
    private double dIF;
    private double dIG;
    private KeyPresenter drg;
    private static final DJIKey fXn;
    private static final DJIKey fXo;
    private static final DJIKey fXp;
    private static final DJIKey fXq;
    private static final DJIKey fXr;
    private static final DJIKey fXs;
    private static final DJIKey fXt;
    private static final DJIKey fXu;
    private static final DJIKey fXv;
    private static final DJIKey fXw;
    private static final DJIKey fXx;
    private static final DJIKey fXy;
    private SDCardStateListener fXz;
    public static final int fxF;
    private float fxV;
    private float fxW;
    private float fxX;
    private float fxY;
    private boolean fyd;
    private boolean fye;
    private boolean fyf;
    private boolean fyg;
    private boolean fyh;
    TextView mDistanceTv;
    ProgressBar mExecuteProgressBar;
    TextView mHSpeedTv;
    TextView mHeightTv;
    TextView mLatTv;
    TextView mLngTv;
    TextView mPhotosTv;
    View mProgressLayout;
    TextView mProgressValueTv;
    TextView mStatusText;
    TextView mTimeLeftTv;
    ImageView mVSpeedArrowImg;
    TextView mVSpeedTv;

    static {
    }

    public MissionExecutionFlightInfoPanel(Context context0) {
    }

    public MissionExecutionFlightInfoPanel(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.dIF = 0.0;
        this.dIG = 0.0;
        this.dHO = 0.0;
        this.dHP = 0.0;
        this.fxV = 0.0f;
        this.fxW = 0.0f;
        this.fxX = 0.0f;
        this.fxY = 0.0f;
        LayoutInflater.from(context0).inflate(0x7F0D01EA, this, true);  // layout:mission_execution_flight_info
        ButterKnife.bind(this);
        this.initialize();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, boolean z1) {
    }

    private void blL() {
    }

    private void blM() {
    }

    private void blO() {
    }

    public void bwo() {
    }

    public void bwp() {
    }

    private void bwq() {
    }

    private void initialize() {
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXn);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXo);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXp);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXq);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXr);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXs);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXt);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXu);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXv);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXw);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXx);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionExecutionFlightInfoPanel.fXy);
    }

    public void iy(boolean z) {
    }

    public void kx(String s) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void rJ(int v) {
    }

    public void rK(int v) {
    }

    public void setSDCardStateListener(SDCardStateListener missionExecutionFlightInfoPanel$SDCardStateListener0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

