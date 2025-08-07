package com.dji.industry.pilot.missionflight.mapping.panel;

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
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingAdvanced2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.Overview;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingSettingPanel;
import com.dji.industry.pilot.missionflight.mapping.widget.MappingWaylineSelectView;
import com.dji.mapkit.core.models.DJILatLng;
import java.util.List;

public class MappingEditPanel extends ConstraintLayout implements MissionChangeObserver {
    private MissionWorkMode dro;
    MappingSettingManager fFU;
    public static final int fFX;
    private final Overview fFY;
    private GestureDetector fFZ;
    private boolean fGa;
    private ChangeBounds fGb;
    private ConstraintSet fGc;
    private ConstraintSet fGd;
    private Runnable fGe;
    Button mClearBtn;
    Button mDeleteBtn;
    View mHintView;
    View mMappingInfoView;
    View mMappingMissionBar;
    View mMappingPanelContainer;
    MappingSettingPanel mMappingSettingPanel;
    ToggleButton mPanelExpandBtn;
    View mShowPanelGestureView;
    MappingWaylineSelectView mWaylineSelectView;

    public MappingEditPanel(Context context0) {
    }

    public MappingEditPanel(Context context0, AttributeSet attributeSet0) {
    }

    public MappingEditPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(View view0, MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
    }

    static MissionWorkMode Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingEditPanel mappingEditPanel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel mappingAdvanced2DModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingEditPanel mappingEditPanel0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
        this.fFY.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(overview0);
        this.mClearBtn.setEnabled(overview0.isClearable());
        this.mDeleteBtn.setEnabled(overview0.isRemovable());
        if(!this.fGa && (overview0.isClearable())) {
            this.fGa = true;
            if(this.mHintView.getVisibility() == 0) {
                this.mHintView.setVisibility(8);
            }
            if(this.dro == MissionWorkMode.EDIT) {
                this.jd(true);
            }
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void af(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void ag(List list0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void ah(List list0) {
    }

    private void bgp() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void bqa() {
    }

    private void bqb() {
        this.jd(true);
    }

    private void initialize() {

        class com.dji.industry.pilot.missionflight.mapping.panel.MappingEditPanel.1 extends GestureDetector.SimpleOnGestureListener {
            final MappingEditPanel fGf;

            com.dji.industry.pilot.missionflight.mapping.panel.MappingEditPanel.1(MappingEditPanel mappingEditPanel0) {
            }

            @Override  // android.view.GestureDetector$SimpleOnGestureListener
            public boolean onFling(MotionEvent motionEvent0, MotionEvent motionEvent1, float f, float f1) {
            }
        }

    }

    private void jc(boolean z) {
        if(!z) {
            MappingSettingPanel mappingSettingPanel0 = this.mMappingSettingPanel;
            if(mappingSettingPanel0 != null) {
                mappingSettingPanel0.bqY();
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

    private void jd(boolean z) {
        this.mPanelExpandBtn.setChecked(z);
    }

    public static void lambda$BS4_NH2hMynv75Fv8IvXJcT0ZBc(MappingEditPanel mappingEditPanel0) {
    }

    public static boolean lambda$_I490NPq-xnptY33pAiVQ4k1HbE(MappingEditPanel mappingEditPanel0, View view0, MotionEvent motionEvent0) {
        return mappingEditPanel0.Wwwwwwwwwwwwwwwwwwwwwwwww(view0, motionEvent0);
    }

    public static void lambda$cXB3zZJB0cjmghdSSA7glmieUFo(MappingEditPanel mappingEditPanel0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$h5rOOBu5ZZr6FrkO-7bM8HZwQiQ(MappingEditPanel mappingEditPanel0) {
        mappingEditPanel0.bgp();
    }

    public static void lambda$xNN_RWl_0Zs0Xp8WlqF7OYxsGjs(MappingEditPanel mappingEditPanel0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onClear() {
    }

    void onClearBtnClick() {
    }

    void onDeleteBtnClick() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onMappingMissionNameChange(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    public void setWorkMode(MissionWorkMode missionWorkMode0) {
        switch(com.dji.industry.pilot.missionflight.mapping.panel.MappingEditPanel.3.drs[missionWorkMode0.ordinal()]) {
            case 1: {
                if(this.dro != MissionWorkMode.EDIT) {
                    if(this.fGa) {
                        this.post(new -..Lambda.MappingEditPanel.xNN_RWl_0Zs0Xp8WlqF7OYxsGjs(this));
                    }
                    else {
                        this.mHintView.setVisibility(0);
                    }
                }
                this.mMappingInfoView.setVisibility(0);
                this.mPanelExpandBtn.setVisibility(0);
                this.mMappingMissionBar.setVisibility(0);
                this.dro = missionWorkMode0;
                return;
            }
            case 2: {
                if(this.dro == MissionWorkMode.EDIT) {
                    this.jd(false);
                }
                if(this.dro != MissionWorkMode.PREVIEW) {
                    if(this.dro != MissionWorkMode.RUNNING && this.dro != MissionWorkMode.PAUSED) {
                        this.mMappingInfoView.setVisibility(0);
                    }
                    else {
                        this.postDelayed(this.fGe, 1500L);
                    }
                    this.mPanelExpandBtn.setVisibility(8);
                    this.mMappingMissionBar.setVisibility(8);
                    this.mHintView.setVisibility(8);
                }
                this.dro = missionWorkMode0;
                return;
            }
            case 3: 
            case 4: {
                if(this.dro == MissionWorkMode.EDIT) {
                    this.jd(false);
                }
                this.removeCallbacks(this.fGe);
                this.mMappingInfoView.setVisibility(8);
                this.mMappingMissionBar.setVisibility(8);
                this.mPanelExpandBtn.setVisibility(8);
                this.mHintView.setVisibility(8);
                this.dro = missionWorkMode0;
                return;
            }
            default: {
                this.dro = missionWorkMode0;
                return;
            }
        }
    }

    class com.dji.industry.pilot.missionflight.mapping.panel.MappingEditPanel.2 implements Runnable {
        final MappingEditPanel fGf;

        com.dji.industry.pilot.missionflight.mapping.panel.MappingEditPanel.2(MappingEditPanel mappingEditPanel0) {
        }

        @Override
        public void run() {
        }
    }


    class com.dji.industry.pilot.missionflight.mapping.panel.MappingEditPanel.3 {
        static final int[] drs;

        static {
        }
    }

}

