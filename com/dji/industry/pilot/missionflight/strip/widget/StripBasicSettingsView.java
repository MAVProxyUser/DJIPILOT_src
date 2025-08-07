package com.dji.industry.pilot.missionflight.strip.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.ToggleButton;
import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.TextCell;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.cache.converter.MissionType;
import com.dji.industry.pilot.data.model.missionflight.MappingCameraModel;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import com.dji.industry.pilot.missionflight.strip.setting.model.Overview;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripAdvancedModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripBasicModel;
import com.dji.industry.pilot.missionflight.strip.setting.model.StripCameraType;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableEditorCell;
import com.dji.industry.pilot.missionflight.waypoint.widget.AdjustableUnitSeekbarCell;
import com.dji.industry.pilot.missionflight.waypoint.widget.MissionEditCoordinateView;
import com.dji.mapkit.core.models.DJILatLng;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class StripBasicSettingsView extends LinearLayout implements MissionChangeObserver {
    public interface StripBasicSettingsViewListener {
        void bqM();

        void bqN();
    }

    private CompositeDisposable cCd;
    private MissionType fDk;
    List fIb;
    List fIc;
    StripSettingManager fJX;
    public static final int fKQ;
    public static final int fKR;
    public static final int fKS;
    public static final int fKT;
    private StripBasicSettingsViewListener fKU;
    private StripBasicModel fKV;
    private StripBasicModel fKW;
    private boolean fKX;
    private boolean fKo;
    TextCell mAdvancedSettingsItem;
    AdjustableUnitSeekbarCell mAltitudeItem;
    SpinnerCell mCameraTypeItem;
    SpinnerCell mCompletionActionItem;
    MissionEditCoordinateView mCoordinateView;
    TextCell mCreateCameraItem;
    AdjustableUnitSeekbarCell mCutDistanceItem;
    ToggleButton mExtandOutDistanceSwitch;
    View mExtandOutDistanceView;
    AdjustableEditorCell mGimbalItem;
    TextView mGsdTitle;
    TextView mGsdValue;
    ToggleButton mIncludeCenterLineSwitch;
    View mIncludeCenterLineView;
    AdjustableUnitSeekbarCell mLeftExtandDistanceItem;
    SpinnerCell mPhotoModeSpinner;
    AdjustableUnitSeekbarCell mRightExtandDistanceItem;
    AdjustableUnitSeekbarCell mSpeedItem;
    RadioGroup mStripLineSwitch;
    SpinnerCell mStripTaskModeItem;
    AdjustableUnitSeekbarCell mTakeoffSpeedItem;

    public StripBasicSettingsView(Context context0) {
    }

    public StripBasicSettingsView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public StripBasicSettingsView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void ED() {
    }

    private void Kkkkkkkkkkkk(Float float0) throws Exception {
        if(((float)this.fKV.getLeftExtandDistance()) != ((float)float0)) {
            this.fKV.setLeftExtandDistance(float0.intValue());
            if((this.fKX) && ((float)this.fKV.getRightExtandDistance()) != ((float)float0)) {
                this.mRightExtandDistanceItem.setValue(float0.floatValue());
                this.fKV.setRightExtandDistance(float0.intValue());
            }
            this.bqI();
        }
    }

    private void Kkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void V(List list0) {
    }

    public void Wwwwwww(MappingCameraModel mappingCameraModel0) {
        this.mCreateCameraItem.setTitle((mappingCameraModel0 == null ? AndUtil.iY(0x7F1111A4) : mappingCameraModel0.getName()));  // string:mapping_camera_list_item "Custom Cameras"
        this.fKV.Wwwwwwwww(mappingCameraModel0);
        this.fKV.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripCameraType.OTHER);
        this.ta(this.fKV.getAltitude());
        this.bqL();
        this.ED();
    }

    private void Wwwwwwww(double f, double f1) {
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int v, DJILatLng dJILatLng0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(RadioGroup radioGroup0, int v) {
        switch(v) {
            case 0x7F0A0E9D: {  // id:strip_band_rb
                this.fJX.brR();
                this.tz(0);
                return;
            }
            case 0x7F0A0EC9: {  // id:strip_line_rb
                this.fJX.jn(true);
                this.tz(1);
                return;
            }
            default: {
                return;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripBasicModel stripBasicModel0) {
        if(this.fKV != null) {
            return;
        }
        this.initListeners();
        this.fKV = new StripBasicModel();
        this.fKW = new StripBasicModel();
        this.fDk = MissionType.Strip;
        this.mAltitudeItem.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(12.0f, 500.0f, 1.0f, 0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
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
        boolean z = overview0.isClearable();
        this.mCoordinateView.setEnable(z);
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
        if(this.fJX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKV)) {
            this.fJX.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKV);
            this.fKW.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKV);
            return;
        }
        LogUtil.saveLog("StripInvalidModel", this.fKV.toString());
        if(!this.fJX.brI()) {
            ToastBox.dh(AndUtil.iY(0x7F111E0B));  // string:strip_no_field_notice "Enter Linear Flight Mission and create mapping area"
        }
        else if(this.fJX.bqc()) {
            ToastBox.dh(AndUtil.iY(0x7F1111D3));  // string:mapping_param_invalid "Parameter out of range"
        }
        else {
            ToastBox.dh(AndUtil.iY(0x7F1111CE));  // string:mapping_no_camera_notice "Please choose a camera"
        }
        this.fKV.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fKW);
        this.ED();
    }

    private void bqJ() {
    }

    private void bqL() {
    }

    private void initListeners() {
    }

    private void initialize() {
    }

    public static void lambda$3xTWhOuutZoknTyJSBkvNWxBxXg(StripBasicSettingsView stripBasicSettingsView0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$5KT-0IecrOe6tI6poPmFldQD0Ck(StripBasicSettingsView stripBasicSettingsView0, Float float0) {
    }

    public static void lambda$5rjUlgrQ9qkHafJJEiXf2p6EJCE(StripBasicSettingsView stripBasicSettingsView0, Float float0) {
    }

    public static void lambda$Eo_c-xIOwjjq3ll0lMC16V7L2EM(StripBasicSettingsView stripBasicSettingsView0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$FyW-U1jrXocd4dMlzooxVAd04jk(StripBasicSettingsView stripBasicSettingsView0, Float float0) {
    }

    public static void lambda$_E9TGqbB_XK11WL2ZGeiL_IXdwk(StripBasicSettingsView stripBasicSettingsView0, Float float0) {
    }

    public static void lambda$ewYnE5GfADRWfKsl1WiWTsIKgvI(StripBasicSettingsView stripBasicSettingsView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$hbC3ipT5XtsK3ct3siH1uJbk6B0(StripBasicSettingsView stripBasicSettingsView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$m6xUwrbJwhetYfYwiqW4OoDXOdc(StripBasicSettingsView stripBasicSettingsView0, double f, double f1) {
    }

    public static void lambda$mIWmjfffVR2NSKTCiDVqbZwtpxk(StripBasicSettingsView stripBasicSettingsView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$nGWV9hShWbP8SHryPVnYC7enwCQ(StripBasicSettingsView stripBasicSettingsView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
        stripBasicSettingsView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(spinnerCell0, v, v1, s);
    }

    public static void lambda$oZZH6oiu2fzfzitF_8CexJpkhDU(StripBasicSettingsView stripBasicSettingsView0, RadioGroup radioGroup0, int v) {
    }

    public static void lambda$uYgRhSo8pXTL6dgVcIJ7ksJPkIU(StripBasicSettingsView stripBasicSettingsView0, Float float0) {
    }

    public static void lambda$x4sdcaBR55ZCtBtEbAaEI__Bkh8(StripBasicSettingsView stripBasicSettingsView0, Float float0) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onClear() {
    }

    public void onClick(View view0) {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void onStripMissionNameChange(String s) {
    }

    private void qE() {
    }

    @Override  // com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager$MissionChangeObserver
    public void sL(int v) {
    }

    public void setBasicViewListener(StripBasicSettingsViewListener stripBasicSettingsView$StripBasicSettingsViewListener0) {
    }

    private void ta(int v) {
        if(this.mGsdValue != null) {
            float f = StripCameraType.isP4Series(this.fKV.bsb()) ? this.tb(v) : this.tc(v);
            this.mGsdValue.setText(AndUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(0x7F1111C0, new Object[]{f}));  // string:mapping_gsd_value "%.2fcm/pixel"
        }
    }

    private float tb(int v) {
        StripCameraType stripCameraType0 = this.fKV.bsb();
        if(stripCameraType0 != StripCameraType.OTHER) {
            return ((float)(v * 100)) / stripCameraType0.getGsdBase();
        }
        MappingCameraModel mappingCameraModel0 = this.fKV.bsc();
        if(mappingCameraModel0 != null) {
            double f = (double)(mappingCameraModel0.abb() * 1000.0f * mappingCameraModel0.getFocalLength() / 35.0f);
            return f == 0.0 ? 0.0f : ((float)(v * 100)) / ((float)f);
        }
        return 0.0f;
    }

    private float tc(int v) {
        StripCameraType stripCameraType0 = this.fKV.bsb();
        if(stripCameraType0 != StripCameraType.OTHER) {
            return Math.max(stripCameraType0.getSensorH() * ((float)(v * 100)) / (stripCameraType0.getFocalLength() * ((float)stripCameraType0.getImageHeight())), ((float)(v * 100)) * stripCameraType0.getSensorW() / (stripCameraType0.getFocalLength() * ((float)stripCameraType0.getImageWidth())));
        }
        MappingCameraModel mappingCameraModel0 = this.fKV.bsc();
        if(mappingCameraModel0 == null) {
            return 0.0f;
        }
        return mappingCameraModel0.getImageHeight() == 0 || mappingCameraModel0.getImageWidth() == 0 ? this.tb(v) : Math.max(mappingCameraModel0.abc() * ((float)(v * 100)) / (mappingCameraModel0.getFocalLength() * ((float)mappingCameraModel0.getImageHeight())), ((float)(v * 100)) * mappingCameraModel0.abb() / (mappingCameraModel0.getFocalLength() * ((float)mappingCameraModel0.getImageWidth())));
    }

    private void tz(int v) {
    }
}

