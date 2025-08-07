package com.dji.industry.pilot.missionflight.strip.panel;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector.SimpleOnGestureListener;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.transition.ChangeBounds;
import androidx.transition.TransitionManager;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import com.dji.industry.pilot.missionflight.strip.setting.model.Overview;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripAdvancedModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripBasicModel;
import com.dji.industry.pilot.missionflight.strip.widget.StripSettingPanel;
import com.dji.mapkit.core.models.DJILatLng;
import java.util.List;

public class StripEditPanel extends ConstraintLayout implements MissionChangeObserver {
    private MissionWorkMode dro;
    public static final int fFX;
    private GestureDetector fFZ;
    private boolean fGa;
    private ChangeBounds fGb;
    private ConstraintSet fGc;
    private ConstraintSet fGd;
    private Runnable fGe;
    StripSettingManager fJX;
    private final Overview fKa;
    Button mClearBtn;
    Button mDeleteBtn;
    ToggleButton mPanelExpandBtn;
    Button mRunStripSelectAreaBtn;
    View mShowPanelGestureView;
    View mStripInfoView;
    View mStripMissionBar;
    View mStripPanelContainer;
    View mStripSelectExeAreasHint;
    StripSettingPanel mStripSettingPanel;

    public StripEditPanel(Context context0) {
        super(context0);
        this.fKa = new Overview();
        this.fGc = new ConstraintSet();
        this.fGd = new ConstraintSet();
        this.fGe = new Runnable() {
            final StripEditPanel fKb;

            @Override
            public void run() {
                this.fKb.mStripInfoView.setVisibility(0);
            }
        };
        this.initialize();
    }

    public StripEditPanel(Context context0, AttributeSet attributeSet0) {
    }

    public StripEditPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
        return this.fFZ.onTouchEvent(motionEvent0);
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    static MissionWorkMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEditPanel stripEditPanel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedModel stripAdvancedModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripEditPanel stripEditPanel0, boolean z) {
        stripEditPanel0.jm(z);
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, List list0, List list1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aC(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aD(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void aI(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void af(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ag(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void ay(List list0) {
    }

    private void bgp() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void bqa() {
        this.fJX.bnc();
    }

    private void bqb() {
    }

    private void initialize() {

        class com.dji.industry.pilot.missionflight.strip.panel.StripEditPanel.1 extends GestureDetector.SimpleOnGestureListener {
            final StripEditPanel fKb;

            com.dji.industry.pilot.missionflight.strip.panel.StripEditPanel.1() {
                StripEditPanel.this = stripEditPanel0;
                super();
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            }
        }

    }

    private void jc(boolean z) {
        if(!z) {
            StripSettingPanel stripSettingPanel0 = this.mStripSettingPanel;
            if(stripSettingPanel0 != null) {
                stripSettingPanel0.bqY();
            }
        }
        TransitionManager.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.fGb);
        this.mShowPanelGestureView.setVisibility((z ? 8 : 0));
        if(z) {
            this.fGd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
            return;
        }
        this.fGc.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    private void jm(boolean z) {
    }

    public static void lambda$Ok1GPs0a82GLq0nSoo3VHTzukiQ(StripEditPanel stripEditPanel0) {
    }

    public static boolean lambda$W-LrCczF9eZgnKorRtMPnmzF34I(StripEditPanel stripEditPanel0, View view0, MotionEvent motionEvent0) {
    }

    public static void lambda$kBpOZycm7X2VMGR09b3IrM1spZI(StripEditPanel stripEditPanel0, CompoundButton compoundButton0, boolean z) {
        stripEditPanel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(compoundButton0, z);
    }

    public static void lambda$rvOng3skYgkdTK5f8Ly5do76-Ic(StripEditPanel stripEditPanel0) {
    }

    public static void lambda$wmIW-PxudltgHklPTb1vpwyJ1SM(StripEditPanel stripEditPanel0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onClear() {
    }

    void onClearBtnClick() {
    }

    void onDeleteBtnClick() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    void onRunStripSelectAreaBtnClick() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onStripMissionNameChange(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    public void setWorkMode(MissionWorkMode missionWorkMode0) {
    }

    class com.dji.industry.pilot.missionflight.strip.panel.StripEditPanel.3 {
        static final int[] drs;

        static {
        }
    }

}

