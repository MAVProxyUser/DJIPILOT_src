package com.dji.industry.pilot.missionflight.common.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.keyprovider.KeyModel.Builder;
import com.dji.industry.pilot.common.keyprovider.KeyPresenter;
import com.dji.industry.pilot.common.keyprovider.KeyView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import dji.common.flightcontroller.RTKState;
import dji.keysdk.CameraKey;
import dji.keysdk.DJIKey;
import dji.keysdk.FlightControllerKey;
import java.text.DecimalFormat;

public class MissionExecutionProgressPanel extends LinearLayout implements KeyView {
    private double dHO;
    private double dHP;
    private double dIF;
    private double dIG;
    private KeyPresenter drg;
    private boolean dtA;
    private String dyA;
    private static DecimalFormat dys;
    private String dyz;
    private DJIKey eqV;
    public static final int fxF;
    private DJIKey fxG;
    private DJIKey fxH;
    private DJIKey fxI;
    private DJIKey fxJ;
    private DJIKey fxK;
    private DJIKey fxL;
    private DJIKey fxM;
    private DJIKey fxN;
    private DJIKey fxO;
    private DJIKey fxP;
    private DJIKey fxQ;
    private DJIKey fxR;
    private DJIKey fxS;
    private DJIKey fxT;
    private DJIKey fxU;
    private float fxV;
    private float fxW;
    private float fxX;
    private float fxY;
    private RTKState fxZ;
    private boolean fya;
    private boolean fyb;
    private boolean fyc;
    private boolean fyd;
    private boolean fye;
    private boolean fyf;
    private boolean fyg;
    private boolean fyh;
    private int fyi;
    private int fyj;
    private int fyk;
    private Runnable fyl;
    TextView mDistanceTv;
    ProgressBar mExecuteProgressBar;
    View mGpsInfoLayout;
    TextView mHSpeedTv;
    TextView mHeightTv;
    TextView mLatTv;
    TextView mLngTv;
    View mMissionRouteInfoLayout;
    TextView mMissionWaypointsTv;
    View mPhotoLabelTv;
    TextView mPhotosTv;
    View mProgressLayout;
    TextView mProgressValueTv;
    TextView mRouteDistanceTv;
    TextView mStatusText;
    TextView mTimeLeftTv;
    ImageView mVSpeedArrowImg;
    TextView mVSpeedTv;

    static {
    }

    public MissionExecutionProgressPanel(Context context0) {
    }

    public MissionExecutionProgressPanel(Context context0, AttributeSet attributeSet0) {
    }

    public MissionExecutionProgressPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MissionExecutionProgressPanel(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.fxG = FlightControllerKey.create("HomeLocationLatitude");
        this.fxH = FlightControllerKey.create("HomeLocationLongitude");
        this.fxI = FlightControllerKey.create("AircraftLocationLatitude");
        this.fxJ = FlightControllerKey.create("AircraftLocationLongitude");
        this.fxK = FlightControllerKey.create("Altitude");
        this.fxL = FlightControllerKey.create("VelocityX");
        this.fxM = FlightControllerKey.create("VelocityY");
        this.fxN = FlightControllerKey.create("VelocityZ");
        this.fxO = CameraKey.create("SDCardIsInserted", CameraIndex.CAMERA_1.value());
        this.fxP = CameraKey.create("SDCardIsInserted", CameraIndex.CAMERA_2.value());
        this.fxQ = CameraKey.create("SDCardIsInserted", CameraIndex.CAMERA_3.value());
        this.fxR = CameraKey.create("InnerStorageInsert");
        this.eqV = FlightControllerKey.createRTKKey("RTKState");
        this.fxS = CameraKey.create("Connection", CameraIndex.CAMERA_1.value());
        this.fxT = CameraKey.create("Connection", CameraIndex.CAMERA_2.value());
        this.fxU = CameraKey.create("Connection", CameraIndex.CAMERA_3.value());
        this.fyl = new -..Lambda.MissionExecutionProgressPanel.wrQEkAzpt1nmRYTqOUaaashhmW0(this);
        this.initialize();
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(float f, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String s, boolean z, boolean z1) {
        this.removeCallbacks(this.fyl);
        this.iy(true);
        this.mStatusText.setText(s);
        this.mStatusText.setTextColor((AndUtil.iY(0x7F1112C5).equals(s) ? AndUtil.jb(0x7F060271) : AndUtil.jb(0x7F060389)));  // string:mission_execution_finished "Mission execution finished."
        Drawable drawable0 = z ? null : AndUtil.jc(0x7F080633);  // drawable:mission_execution_status_error
        if(drawable0 != null) {
            drawable0.setBounds(0, 0, drawable0.getMinimumWidth(), drawable0.getMinimumHeight());
        }
        this.mStatusText.setCompoundDrawablePadding(((int)AndUtil.getDimension(0x7F070717)));  // dimen:mission_execution_flight_info_status_drawable_padding
        this.mStatusText.setCompoundDrawables(drawable0, null, null, null);
        if(z1) {
            this.postDelayed(this.fyl, 3000L);
        }
    }

    private void atD() {
    }

    private void ayo() {
        this.fxG = FlightControllerKey.create("HomeLocationLatitude");
        this.fxH = FlightControllerKey.create("HomeLocationLongitude");
        this.fxI = FlightControllerKey.create("AircraftLocationLatitude");
        this.fxJ = FlightControllerKey.create("AircraftLocationLongitude");
        this.fxK = FlightControllerKey.create("Altitude");
        this.fxL = FlightControllerKey.create("VelocityX");
        this.fxM = FlightControllerKey.create("VelocityY");
        this.fxN = FlightControllerKey.create("VelocityZ");
        this.fxO = CameraKey.create("SDCardIsInserted", CameraIndex.CAMERA_1.value());
        this.fxP = CameraKey.create("SDCardIsInserted", CameraIndex.CAMERA_2.value());
        this.fxQ = CameraKey.create("SDCardIsInserted", CameraIndex.CAMERA_3.value());
        this.fxR = CameraKey.create("InnerStorageInsert");
        this.eqV = FlightControllerKey.createRTKKey("RTKState");
        this.drg = new Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this).UP().UN();
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxG);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxH);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxI);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxJ);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxK);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxL);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxM);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxN);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxO);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxP);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxQ);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxR);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eqV);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxS);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxT);
        this.drg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fxU);
    }

    private void blK() {
    }

    private void blL() {
    }

    private void blM() {
    }

    private void blN() {
    }

    private void blO() {
    }

    private void blP() {
    }

    private void initialize() {
    }

    public void iy(boolean z) {
        int v = 0;
        this.mStatusText.setVisibility((z ? 0 : 8));
        View view0 = this.mProgressLayout;
        if(z) {
            v = 8;
        }
        view0.setVisibility(v);
    }

    public void lambda$new$0$MissionExecutionProgressPanel() {
        this.iy(false);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.drg.onStart();
        RxBus.aWN().register(this);
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onEventGPSFormatPatternChanged(Integer integer0) {
    }

    @Subscribe(tags = {@Tag("tag_show_gps_changed")}, thread = EventThread.MAIN_THREAD)
    public void onEventGPSShownChanged(Boolean boolean0) {
        this.mGpsInfoLayout.setVisibility((boolean0.booleanValue() ? 0 : 8));
    }

    public void onEventUnitChanged(Integer integer0) {
    }

    public void rJ(int v) {
    }

    public void rK(int v) {
    }

    public void rL(int v) {
    }

    public void rM(int v) {
    }

    public void reset() {
    }

    public void setIsMonitor(boolean z) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void transformValue(DJIKey dJIKey0, Object object0) {
    }

    @Override  // com.dji.industry.pilot.common.keyprovider.KeyView
    public void updateWidget(DJIKey dJIKey0, Object object0) {
    }
}

