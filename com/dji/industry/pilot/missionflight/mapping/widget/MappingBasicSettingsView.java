package com.dji.industry.pilot.missionflight.mapping.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ToggleButton;
import butterknife.OnClick;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingAdvanced2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic2DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingBasic3DModel;
import com.dji.industry.pilot.missionflight.mapping.setting.model.MappingCameraType;
import com.dji.industry.pilot.missionflight.mapping.setting.model.Overview;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableUnitSeekbarCell;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditCoordinateView;
import com.dji.mapkit.core.models.DJILatLng;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MappingBasicSettingsView extends LinearLayout implements MissionChangeObserver {
    public interface MappingBasicSettingsViewListener {
        void bqM();

        void bqN();
    }

    private CompositeDisposable cCd;
    private MissionType fDk;
    MappingSettingManager fFU;
    public static final int fHW;
    public static final int fHX;
    private MappingBasicSettingsViewListener fHY;
    private MappingBasic2DModel fHZ;
    private MappingBasic2DModel fIa;
    List fIb;
    List fIc;
    TextCell mAdvancedSettingsItem;
    AdjustableUnitSeekbarCell mAltitudeItem;
    SpinnerCell mCameraTypeItem;
    SpinnerCell mCompletionActionItem;
    MissionEditCoordinateView mCoordinateView;
    TextCell mCreateCameraItem;
    ToggleButton mElevationOptimizeSwitch;
    View mElevationOptimizeView;
    AdjustableEditorCell mGimbalItem;
    TextView mGsdTitle;
    TextView mGsdValue;
    AdjustableUnitSeekbarCell mInclineSpeedItem;
    SpinnerCell mPhotoModeSpinner;
    AdjustableUnitSeekbarCell mSpeedItem;
    AdjustableUnitSeekbarCell mTakeoffSpeedItem;

    public MappingBasicSettingsView(Context context0) {
    }

    public MappingBasicSettingsView(Context context0, AttributeSet attributeSet0) {
    }

    public MappingBasicSettingsView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.fDk = null;
        this.cCd = new CompositeDisposable();
        this.fIb = new ArrayList(Arrays.asList(MappingCameraType.values()));
        this.fIc = new ArrayList();
        this.initialize();
    }

    private void ED() {
    }

    private void Kkkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
        if(((MappingBasic3DModel)this.fHZ).aaW() != ((float)float0)) {
            ((MappingBasic3DModel)this.fHZ).Ooooooooo(float0.floatValue());
            this.bqI();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    private void Wwwwwwwww(double f, double f1) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    public void Wwwwwwwwwwwwwwwww(MappingCameraModel mappingCameraModel0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwww(float f, float f1, float f2, float f3) {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
        if(this.fHZ.aaS() != z) {
            this.fHZ.aW(z);
            this.bqI();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AdjustableEditorCell adjustableEditorCell0, double f) {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingBasic2DModel mappingBasic2DModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
        if(this.fHZ.bqz().getIndex() != v1) {
            this.fHZ.bqz().setIndex(v1);
            this.bqI();
        }
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingAdvanced2DModel mappingAdvanced2DModel0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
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

    private void bqI() {
        if(this.fFU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fHZ)) {
            this.fFU.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fHZ);
            this.fIa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fHZ);
            return;
        }
        LogUtil.saveLog("MappingInvalidModel", this.fHZ.toString());
        if(!this.fFU.bqf()) {
            ToastBox.dh(AndUtil.iY(0x7F1111CF));  // string:mapping_no_field_notice "You haven\'t created a mapping area."
        }
        else if(this.fFU.bqc()) {
            ToastBox.dh(AndUtil.iY(0x7F1111D3));  // string:mapping_param_invalid "Parameter out of range"
        }
        else {
            ToastBox.dh(AndUtil.iY(0x7F1111CE));  // string:mapping_no_camera_notice "Please choose a camera"
        }
        this.fHZ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fIa);
        this.ED();
    }

    private void bqJ() {
    }

    private void bqK() {
    }

    private void bqL() {
    }

    private void initListeners() {
    }

    private void initialize() {
    }

    public static void lambda$-PrjJQte_ZM2HAEUcKnUdQo2d4Y(MappingBasicSettingsView mappingBasicSettingsView0, Float float0) {
    }

    public static void lambda$92EiVf2bjykevgFcenH4ISoWdz0(MappingBasicSettingsView mappingBasicSettingsView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
        mappingBasicSettingsView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spinnerCell0, v, v1, s);
    }

    public static void lambda$UbhYKangMa-xguhYh4DjBKhMPCY(MappingBasicSettingsView mappingBasicSettingsView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$dbRolmk0Iykdqg4rmD5NTnZh_y8(MappingBasicSettingsView mappingBasicSettingsView0, Float float0) {
    }

    public static void lambda$gOLp8tIjA7WcjRvtGDB03DjZvbI(MappingBasicSettingsView mappingBasicSettingsView0, double f, double f1) {
    }

    public static void lambda$hXe5MBoQw2pSA3i4QSUt4RR14kU(MappingBasicSettingsView mappingBasicSettingsView0, Float float0) {
    }

    public static void lambda$kg7NsSNdQK--NKh1QAskwg9tiQc(MappingBasicSettingsView mappingBasicSettingsView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
        mappingBasicSettingsView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spinnerCell0, v, v1, s);
    }

    public static void lambda$nK3zdrL1Rt_J0bW4OrNo6NmmZEM(MappingBasicSettingsView mappingBasicSettingsView0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$s3Rsx6ZGFmtxQEtNJZpAbBPLvkk(MappingBasicSettingsView mappingBasicSettingsView0, Float float0) {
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

    @OnClick({0x7F0A07D9, 0x7F0A07B9})  // id:mapping_create_camera_item
    public void onClick(View view0) {
        switch(view0.getId()) {
            case 0x7F0A07B9: {  // id:mapping_advanced_settings_item
                MappingBasicSettingsViewListener mappingBasicSettingsView$MappingBasicSettingsViewListener0 = this.fHY;
                if(mappingBasicSettingsView$MappingBasicSettingsViewListener0 != null) {
                    mappingBasicSettingsView$MappingBasicSettingsViewListener0.bqM();
                    return;
                }
                return;
            }
            case 0x7F0A07D9: {  // id:mapping_create_camera_item
                MappingBasicSettingsViewListener mappingBasicSettingsView$MappingBasicSettingsViewListener1 = this.fHY;
                if(mappingBasicSettingsView$MappingBasicSettingsViewListener1 != null) {
                    mappingBasicSettingsView$MappingBasicSettingsViewListener1.bqN();
                    return;
                }
                return;
            }
            default: {
                return;
            }
        }
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void onMappingMissionNameChange(String s) {
    }

    private void qE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    public void setBasicViewListener(MappingBasicSettingsViewListener mappingBasicSettingsView$MappingBasicSettingsViewListener0) {
    }

    public void showElevationOptiHint(View view0) {
    }

    private void ta(int v) {
    }

    private float tb(int v) {
    }

    private float tc(int v) {
    }
}

