package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.data.cache.converter.PointTurnMode;
import com.dji.industry.pilot.data.model.WaypointMissionModel;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointPointSettingCallback;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointHeadingModeOption;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointHeadingModeOptionWithoutPoi;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointPointTypeOption;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointPrecisePointTypeOption;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointTurnModeOption;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.ActionSettingModel;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Overview;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Point;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import dji.common.mission.waypointv2.WaypointV2MissionTypes.WaypointV2FlightPathMode;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class MissionWaypointSettingView extends FrameLayout implements WaypointPointSettingCallback {
    public interface OnPointValueChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point arg1);

        void buI();

        void tU(int arg1);
    }

    private CompositeDisposable cCd;
    WaypointSettingsManager fCn;
    private final Point fTR;
    private WaypointPointTypeOption fXN;
    AdjustableSpinnerCell fYD;
    CheckBox fYE;
    private int fYF;
    private OnPointValueChangeListener fYG;
    private WaypointTurnModeOption fYH;
    private WaypointHeadingModeOption fYI;
    private WaypointHeadingModeOption fYJ;
    private WaypointHeadingModeOption fYK;
    private WaypointPointTypeOption fYL;
    private WaypointPrecisePointTypeOption fYM;
    MissionActionSettingView mActionSettingView;
    SpinnerCell mAircraftRotateCell;
    MissionEditCoordinateView mCoordinateView;
    MissionPointHeadingModeView mDroneYawCell;
    AdjustableSeekbarCell mGimbalPitchCell;
    AdjustableSeekbarCell mHeightCell;
    SpinnerCell mPointTypeCell;
    AdjustableSeekbarCell mSpeedCell;
    AdjustableSeekbarCell mTurningRadiusCell;
    CheckBox mUseWaylingHeightView;
    CheckBox mUseWaylingPointTypeView;
    CheckBox mUserWaylingSpeedView;
    NestedScrollView waypointScrollView;
    WaypointSwitchView waypointSwitchView;

    public MissionWaypointSettingView(Context context0) {
    }

    public MissionWaypointSettingView(Context context0, AttributeSet attributeSet0) {
    }

    public MissionWaypointSettingView(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        this.fTR = new Point();
        this.cCd = new CompositeDisposable();
        this.fYH = new WaypointTurnModeOption();
        this.fYI = new WaypointHeadingModeOption();
        this.fYJ = new WaypointHeadingModeOptionWithoutPoi();
        this.fYK = this.fYI;
        this.fYL = new WaypointPointTypeOption();
        this.fYM = new WaypointPrecisePointTypeOption();
        this.fXN = this.fYL;
        this.initialize();
    }

    private void Kkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkk(Float float0) throws Exception {
    }

    private void Wwwww(double f, double f1) {
        if(((this.fTR.getLat() != f)) || this.fTR.getLng() != f1) {
            this.fTR.Wwwwwwwwwww(f);
            this.fTR.Wwwwwwwwww(f1);
            OnPointValueChangeListener missionWaypointSettingView$OnPointValueChangeListener0 = this.fYG;
            if(missionWaypointSettingView$OnPointValueChangeListener0 != null) {
                missionWaypointSettingView$OnPointValueChangeListener0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTR);
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
        WaypointMissionHeadingMode waypointMissionHeadingMode0 = (WaypointMissionHeadingMode)this.fYK.tV(v1);
        if(waypointMissionHeadingMode0 != this.fTR.getHeadingMode()) {
            this.fTR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionHeadingMode0);
            this.bqI();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
        WaypointV2FlightPathMode waypointV2MissionTypes$WaypointV2FlightPathMode0 = (WaypointV2FlightPathMode)this.fXN.tV(v1);
        if(this.fTR.bvv() != waypointV2MissionTypes$WaypointV2FlightPathMode0) {
            this.fTR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointV2MissionTypes$WaypointV2FlightPathMode0);
            this.bqI();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(CompoundButton compoundButton0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(List list0, int v) {
    }

    static Point Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWaypointSettingView missionWaypointSettingView0) {
    }

    static OnPointValueChangeListener Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionWaypointSettingView missionWaypointSettingView0) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.WaypointPointSettingCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, ActionSettingModel actionSettingModel0) {
    }

    private void bqI() {
    }

    private void bwC() {
    }

    private void bws() {
        boolean z;
        this.fYK = this.fTR.bvw() ? this.fYI : this.fYJ;
        this.fYD.setEntries(this.fYK.buN());
        int v = 0;
        int v1 = 1;
        if(this.fTR.bvl()) {
            this.mHeightCell.setTitle(AndUtil.iY(0x7F111272));  // string:mission_edit_setting_absolute_height "Altitude"
            this.mHeightCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-1000.0f, 9999.0f, 10.0f, 1);
            this.mHeightCell.setShowSeekbar(false);
            this.mHeightCell.setValue(this.fTR.bvm());
        }
        else {
            this.mHeightCell.setTitle(AndUtil.iY(0x7F11127B));  // string:mission_edit_setting_item_height "Height"
            this.mHeightCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-200.0f, 500.0f, 10.0f, 1);
            this.mHeightCell.setShowSeekbar(true);
            this.mHeightCell.setValue(this.fTR.getHeight());
        }
        this.mUseWaylingHeightView.setChecked(this.fTR.bvn());
        this.mHeightCell.setEditable(((boolean)(this.fTR.bvn() ^ 1)));
        this.mUserWaylingSpeedView.setChecked(this.fTR.bvr());
        this.mSpeedCell.setValue(this.fTR.getSpeed());
        this.mSpeedCell.setEditable(((boolean)(this.fTR.bvr() ^ 1)));
        if(this.fTR.getHeadingMode() == WaypointMissionHeadingMode.USING_WAYPOINT_HEADING) {
            this.mAircraftRotateCell.ay(false);
        }
        else {
            this.mAircraftRotateCell.ay(true);
            this.fTR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PointTurnMode.AUTO);
        }
        if(this.fTR.bvt() != null) {
            this.mAircraftRotateCell.iL(this.fYH.ce(this.fTR.bvt()));
        }
        if(this.fTR.bvz()) {
            this.mGimbalPitchCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-90.0f, 30.0f, 1.0f, 1);
        }
        else {
            this.mGimbalPitchCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(-90.0f, 0.0f, 1.0f, 1);
        }
        this.mGimbalPitchCell.setValue(this.fTR.getGimbalPitch());
        this.mGimbalPitchCell.setEditable(this.fTR.bvq());
        this.mTurningRadiusCell.setValue(this.fTR.bvp());
        this.mCoordinateView.Wwwwww(this.fTR.getLat(), this.fTR.getLng());
        this.fYE.setChecked(this.fTR.bvs());
        if(this.fTR.getHeadingMode() != null) {
            this.fYD.iL(this.fYK.ce(this.fTR.getHeadingMode()));
        }
        WaypointMissionModel waypointMissionModel0 = this.fCn.buq();
        if(waypointMissionModel0 == null) {
            z = false;
            v1 = 0;
        }
        else {
            z = waypointMissionModel0.aaA().aam();
            if(this.fTR.bvv() != WaypointV2FlightPathMode.COORDINATE_TURN || (this.fTR.getIndex() == 0 || this.fTR.getIndex() == waypointMissionModel0.Yg().size() - 1)) {
                v1 = 0;
            }
        }
        this.mDroneYawCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTR, z);
        this.mTurningRadiusCell.setVisibility((v1 == 0 ? 8 : 0));
        this.mTurningRadiusCell.setValue(this.fTR.bvp());
        this.fXN = this.fTR.bvy() ? this.fYM : this.fYL;
        this.mPointTypeCell.setEntries(this.fXN.buN());
        SpinnerCell spinnerCell0 = this.mPointTypeCell;
        if(!z) {
            v = 8;
        }
        spinnerCell0.setVisibility(v);
        this.mUseWaylingPointTypeView.setChecked(this.fTR.bvu());
        this.mPointTypeCell.ay(this.fTR.bvu());
        if(this.fTR.bvv() != null) {
            this.mPointTypeCell.iL(this.fXN.ce(this.fTR.bvv()));
        }
    }

    private void initListeners() {

        class com.dji.industry.pilot.missionflight.waypoint.widget.MissionWaypointSettingView.1 implements SwitchPointViewListener {
            final MissionWaypointSettingView fYN;

            com.dji.industry.pilot.missionflight.waypoint.widget.MissionWaypointSettingView.1(MissionWaypointSettingView missionWaypointSettingView0) {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.WaypointSwitchView$SwitchPointViewListener
            public void bwD() {
            }

            @Override  // com.dji.industry.pilot.missionflight.waypoint.widget.WaypointSwitchView$SwitchPointViewListener
            public void bwE() {
            }
        }

    }

    private void initialize() {
    }

    public static void lambda$78e6YUcSxViRjl_zL9DwFEcyr9w(MissionWaypointSettingView missionWaypointSettingView0, CompoundButton compoundButton0, boolean z) {
        missionWaypointSettingView0.Wwwwwwwwwwwwwwwwwwwwwwww(compoundButton0, z);
    }

    public static void lambda$Bphoxj_3mwIvU3ht6MNQRUuewKA(MissionWaypointSettingView missionWaypointSettingView0, int v) {
    }

    public static void lambda$HaOWN-0fS3vCuoCjaD27It6p5mw(MissionWaypointSettingView missionWaypointSettingView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$I-nAGmaN7L9mOTied90EvfdymI0(MissionWaypointSettingView missionWaypointSettingView0, Float float0) {
        missionWaypointSettingView0.Kkkkkkkkkkkk(float0);
    }

    public static void lambda$NogsMYO6mkeHsehIsToSWGjjun0(MissionWaypointSettingView missionWaypointSettingView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$Xkw29rBbPo1qccxJDwBBekpSBT4(MissionWaypointSettingView missionWaypointSettingView0, double f, double f1) {
    }

    public static void lambda$Y79VOiyqxX81hQZ_TwKXlVn8qDI(MissionWaypointSettingView missionWaypointSettingView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$a6f3DVyTBvpkPY8C-Gmid-hO7v0(MissionWaypointSettingView missionWaypointSettingView0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$cIhU1zvR22jlxNaLelaF7WXsrG0(MissionWaypointSettingView missionWaypointSettingView0, CompoundButton compoundButton0, boolean z) {
        missionWaypointSettingView0.Wwwwwwwwwwwwwwwwwwwwwww(compoundButton0, z);
    }

    public static void lambda$epr5ue7iIuU4Yb49RG9rBPVfbB0(MissionWaypointSettingView missionWaypointSettingView0, List list0, int v) {
        missionWaypointSettingView0.Wwwwwwwwwwwwwwwwwwwwwwww(list0, v);
    }

    public static void lambda$ixwCujdPFYg8L9ZzReU_nWnHBPc(MissionWaypointSettingView missionWaypointSettingView0, Float float0) {
        missionWaypointSettingView0.Kkkkkkkkkkkkkkk(float0);
    }

    public static void lambda$mEnmliMpP3EVNIRVKeG-pqHjOc4(MissionWaypointSettingView missionWaypointSettingView0, CompoundButton compoundButton0, boolean z) {
    }

    public static void lambda$pnMY8b6LseBJ9Yg5s_uJyJNVenk(MissionWaypointSettingView missionWaypointSettingView0, Float float0) {
    }

    public static void lambda$rxxj-WsYeNQZh2QR1eroYCSg2VY(MissionWaypointSettingView missionWaypointSettingView0, Float float0) {
    }

    private void nq(int v) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.WaypointPointSettingCallback
    public void onOverviewChange(Overview overview0) {
        if(overview0 != null) {
            this.fYF = overview0.bqE();
            WaypointMissionModel waypointMissionModel0 = this.fCn.buq();
            this.mDroneYawCell.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTR, waypointMissionModel0 != null && (waypointMissionModel0.aaA().aam()));
            this.bws();
            this.bwC();
        }
    }
}

