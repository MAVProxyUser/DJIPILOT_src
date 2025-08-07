package com.dji.industry.pilot.missionflight.mapping.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import butterknife.OnClick;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingAdvanced2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingAdvanced3DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.Overview;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableUnitSeekbarCell;
import com.dji.mapkit.core.models.DJILatLng;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class MappingAdvancedSettingsView extends LinearLayout implements MissionChangeObserver {
    public interface MappingAdvancedSettingsViewListener {
        void onBackToBasicBtnClick();
    }

    private static final String TAG;
    private CompositeDisposable cCd;
    private MissionType fDk;
    MappingSettingManager fFU;
    private MappingAdvancedSettingsViewListener fHP;
    private MappingAdvanced2DModel fHQ;
    private MappingAdvanced2DModel fHR;
    ImageView mActionBackImg;
    AdjustableEditorCell mMappingDirection;
    AdjustableEditorCell mMappingInclineOverlapH;
    AdjustableEditorCell mMappingInclineOverlapW;
    AdjustableUnitSeekbarCell mMappingMargin;
    AdjustableEditorCell mMappingOverlapH;
    AdjustableEditorCell mMappingOverlapW;
    AdjustableUnitSeekbarCell mMappingRelativeAltitude;

    public MappingAdvancedSettingsView(Context context0) {
    }

    public MappingAdvancedSettingsView(Context context0, AttributeSet attributeSet0) {
    }

    public MappingAdvancedSettingsView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void ED() {
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
        if(!AndUtil.Kkkkkkkkkkkkkkkkkkkkkk(this.fHQ.bqv(), float0.floatValue())) {
            this.fHQ.sO(float0.intValue());
            this.bqI();
        }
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
        this.mMappingMargin.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f1, f, f3, 2);
        this.mMappingMargin.setValue(f2);
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel mappingAdvanced2DModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0, double f) {
        if(((double)((MappingAdvanced3DModel)this.fHQ).aaZ()) != f) {
            ((MappingAdvanced3DModel)this.fHQ).kh(((int)f));
            this.bqI();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel mappingAdvanced2DModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionType missionType0, float f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Overview overview0) {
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

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void bpW() {
    }

    private void bqH() {
        this.mMappingInclineOverlapW.setVisibility(0);
        this.mMappingInclineOverlapH.setVisibility(0);
        this.mMappingInclineOverlapW.setOnValueChangedListener(new -..Lambda.MappingAdvancedSettingsView.BvZjMEZ7vNAr0VGsTGSMYu_SeMk(this));
        this.mMappingInclineOverlapH.setOnValueChangedListener(new -..Lambda.MappingAdvancedSettingsView.U8CeogJFFIU9MS_3dbbGEWRtuO4(this));
    }

    private void bqI() {
        if(this.fFU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fHQ)) {
            this.fFU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fHQ);
            this.fHR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fHQ);
            return;
        }
        if(!this.fFU.bqf()) {
            ToastBox.dh(AndUtil.iY(0x7F1111CF));  // string:mapping_no_field_notice "You haven\'t created a mapping area."
        }
        else if(this.fFU.bqc()) {
            ToastBox.dh(AndUtil.iY(0x7F1111D3));  // string:mapping_param_invalid "Parameter out of range"
        }
        else {
            ToastBox.dh(AndUtil.iY(0x7F1111CE));  // string:mapping_no_camera_notice "Please choose a camera"
        }
        MappingAdvanced2DModel mappingAdvanced2DModel0 = this.fHQ;
        if(mappingAdvanced2DModel0 != null) {
            MappingAdvanced2DModel mappingAdvanced2DModel1 = this.fHR;
            if(mappingAdvanced2DModel1 != null) {
                mappingAdvanced2DModel0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mappingAdvanced2DModel1);
            }
        }
        this.ED();
    }

    private void initListeners() {
    }

    private void initialize() {
    }

    public static void lambda$-LFvOQr4hy6ob6Dvd91k2c7y0PM(MappingAdvancedSettingsView mappingAdvancedSettingsView0, Float float0) {
        mappingAdvancedSettingsView0.Kkkkkkkkkkkkkkkkkkkkk(float0);
    }

    public static void lambda$BvZjMEZ7vNAr0VGsTGSMYu_SeMk(MappingAdvancedSettingsView mappingAdvancedSettingsView0, AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    public static void lambda$Sbz31cPuSYmyWM7biGMX7dHAwTg(MappingAdvancedSettingsView mappingAdvancedSettingsView0, AdjustableEditorCell adjustableEditorCell0, double f) {
        mappingAdvancedSettingsView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(adjustableEditorCell0, f);
    }

    public static void lambda$U8CeogJFFIU9MS_3dbbGEWRtuO4(MappingAdvancedSettingsView mappingAdvancedSettingsView0, AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    public static void lambda$VwNzUd-PP2FfqagEI01lMdHSqDo(MappingAdvancedSettingsView mappingAdvancedSettingsView0, AdjustableEditorCell adjustableEditorCell0, double f) {
        mappingAdvancedSettingsView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(adjustableEditorCell0, f);
    }

    public static void lambda$_dJeOHDJsd_HyjHMQNKoRA_rhZM(MappingAdvancedSettingsView mappingAdvancedSettingsView0, Float float0) {
        mappingAdvancedSettingsView0.Kkkkkkkkkkkkkkkkkkkkkk(float0);
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MappingSettingManager mappingSettingManager0 = this.fFU;
        if(mappingSettingManager0 != null) {
            mappingSettingManager0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onClear() {
    }

    @OnClick({0x7F0A0049})  // id:action_back_img
    public void onClick() {
        MappingAdvancedSettingsViewListener mappingAdvancedSettingsView$MappingAdvancedSettingsViewListener0 = this.fHP;
        if(mappingAdvancedSettingsView$MappingAdvancedSettingsViewListener0 != null) {
            mappingAdvancedSettingsView$MappingAdvancedSettingsViewListener0.onBackToBasicBtnClick();
        }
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

    public void setAdvancedViewListener(MappingAdvancedSettingsViewListener mappingAdvancedSettingsView$MappingAdvancedSettingsViewListener0) {
    }
}

