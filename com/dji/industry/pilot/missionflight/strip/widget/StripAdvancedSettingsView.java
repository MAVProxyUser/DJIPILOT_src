package com.dji.industry.pilot.missionflight.strip.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.strip.StripActivity;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import com.dji.industry.pilot.missionflight.strip.setting.model.Overview;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripAdvancedModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripBasicModel;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell;
import com.dji.mapkit.core.models.DJILatLng;
import java.util.List;

public class StripAdvancedSettingsView extends LinearLayout implements MissionChangeObserver {
    public interface StripAdvancedSettingsViewListener {
        void onBackToBasicBtnClick();
    }

    private static final String TAG;
    private MissionType fDk;
    StripSettingManager fJX;
    private StripAdvancedSettingsViewListener fKK;
    private StripAdvancedModel fKL;
    private StripAdvancedModel fKM;
    ImageView mActionBackImg;
    AdjustableEditorCell mStripInclineOverlapH;
    AdjustableEditorCell mStripInclineOverlapW;
    AdjustableEditorCell mStripOverlapH;
    AdjustableEditorCell mStripOverlapW;
    AdjustableEditorCell mStripRelativeAltitude;

    public StripAdvancedSettingsView(Context context0) {
    }

    public StripAdvancedSettingsView(Context context0, AttributeSet attributeSet0) {
    }

    public StripAdvancedSettingsView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void ED() {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripAdvancedModel stripAdvancedModel0) {
        if(this.fKL != null) {
            return;
        }
        this.initListeners();
        this.fKL = new StripAdvancedModel();
        this.fKM = new StripAdvancedModel();
        this.fDk = MissionType.Strip;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0, double f) {
        if(((double)this.fKL.bqv()) != f) {
            this.fKL.sO(((int)f));
            this.bqI();
        }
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

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void bqI() {
        if(this.fJX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKL)) {
            this.fJX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKL);
            this.fKM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKL);
            return;
        }
        StripAdvancedModel stripAdvancedModel0 = this.fKL;
        if(stripAdvancedModel0 != null) {
            StripAdvancedModel stripAdvancedModel1 = this.fKM;
            if(stripAdvancedModel1 != null) {
                stripAdvancedModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripAdvancedModel1);
            }
        }
        this.ED();
    }

    private void initListeners() {
    }

    private void initialize() {
        StripAdvancedSettingsView.inflate(this.getContext(), 0x7F0D0301, this);  // layout:strip_advanced_settings_view
        this.setBackgroundColor(this.getResources().getColor(0x7F06026C));  // color:mission_edit_panel_bg
        this.setOrientation(1);
        this.setClickable(true);
        this.setFocusable(true);
        ButterKnife.bind(this);
        ((StripActivity)this.getContext()).brg().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    public static void lambda$CLixZWUhipxopWVc9s_4MtSCCjM(StripAdvancedSettingsView stripAdvancedSettingsView0, AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    public static void lambda$D-z056sV4kHQHqmnBhFj0rXGYFo(StripAdvancedSettingsView stripAdvancedSettingsView0, AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    public static void lambda$MCYf0S5mX5pm_nN3rS-BnyXxmis(StripAdvancedSettingsView stripAdvancedSettingsView0, AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onClear() {
    }

    @OnClick({0x7F0A0049})  // id:action_back_img
    public void onClick() {
        StripAdvancedSettingsViewListener stripAdvancedSettingsView$StripAdvancedSettingsViewListener0 = this.fKK;
        if(stripAdvancedSettingsView$StripAdvancedSettingsViewListener0 != null) {
            stripAdvancedSettingsView$StripAdvancedSettingsViewListener0.onBackToBasicBtnClick();
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onStripMissionNameChange(String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    public void setAdvancedViewListener(StripAdvancedSettingsViewListener stripAdvancedSettingsView$StripAdvancedSettingsViewListener0) {
    }
}

