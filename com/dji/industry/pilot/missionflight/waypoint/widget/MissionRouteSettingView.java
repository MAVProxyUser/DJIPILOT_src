package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.dji.industry.pandora.uikit.materialdialogs.DialogAction;
import com.dji.industry.pandora.uikit.materialdialogs.MaterialDialog;
import com.dji.industry.pandora.uikit.widget.cell.SpinnerCell;
import com.dji.industry.pandora.uikit.widget.cell.SwitcherCell;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointRouteSettingCallback;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.GimbalPitchRotationOption;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointMissionFinishedActionOption;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointMissionFlightPathModeOption;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointMissionHeadingModeOption;
import com.dji.industry.pilot.missionflight.waypoint.setting.convertor.WaypointPointTypeOption;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Route;
import dji.common.mission.waypoint.WaypointMissionGotoWaypointMode;
import dji.common.mission.waypoint.WaypointMissionHeadingMode;
import io.reactivex.disposables.CompositeDisposable;

public class MissionRouteSettingView extends FrameLayout implements WaypointRouteSettingCallback {
    private CompositeDisposable cCd;
    WaypointSettingsManager fCn;
    private final Route fTQ;
    private GimbalPitchRotationOption fXK;
    private WaypointMissionFlightPathModeOption fXL;
    private WaypointMissionFinishedActionOption fXM;
    private WaypointPointTypeOption fXN;
    private WaypointMissionHeadingModeOption fXO;
    SpinnerCell mCompletionActionCell;
    SpinnerCell mDroneYawCell;
    SpinnerCell mGimbalControlCell;
    AdjustableSeekbarCell mHeightCell;
    SpinnerCell mPointTypeCell;
    View mPointTypeHintBtn;
    SwitcherCell mPowerSaveModeCell;
    AdjustableSeekbarCell mSpeedCell;
    SpinnerCell mTurningModeCell;

    public MissionRouteSettingView(Context context0) {
    }

    public MissionRouteSettingView(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public MissionRouteSettingView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void IIlll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
        this.fTQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionGotoWaypointMode.POINT_TO_POINT);
        this.bqI();
    }

    private void IIllll(MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    private void Kkkk(DialogInterface dialogInterface0) {
    }

    private void Kkkkkkkk(Float float0) throws Exception {
    }

    private void Kkkkkkkkk(Float float0) throws Exception {
        if(this.fTQ.bvl()) {
            if(this.fTQ.bvm() != ((float)float0)) {
                this.fTQ.J(float0.floatValue());
                this.bqI();
                return;
            }
        }
        else if(this.fTQ.getHeight() != ((float)float0)) {
            this.fTQ.setHeight(float0.floatValue());
            this.bqI();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
        WaypointMissionHeadingMode waypointMissionHeadingMode0 = (WaypointMissionHeadingMode)this.fXO.tV(v1);
        if(this.fTQ.bvB() != waypointMissionHeadingMode0) {
            this.fTQ.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointMissionHeadingMode0);
            this.bqI();
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(SwitcherCell switcherCell0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.missionflight.waypoint.setting.WaypointRouteSettingCallback
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Route route0) {
    }

    private void amQ() {
    }

    private void bqI() {
        this.fCn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTQ);
    }

    private void bws() {
    }

    private void bwt() {
    }

    private void initialize() {
    }

    public static void lambda$0Awe91yYEqlRERanO8i2EHvLq-8(MissionRouteSettingView missionRouteSettingView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$7KFQCs7GmU7V8jxhNnycwtpd7Gg(MissionRouteSettingView missionRouteSettingView0, Float float0) {
    }

    public static void lambda$AbUsDttoEyrqagjwT7cmoWu3AoY(MissionRouteSettingView missionRouteSettingView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$He1jfe2DbRXE9FPOXa3eT2qRNR8(MissionRouteSettingView missionRouteSettingView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
    }

    public static void lambda$MhhFdBV7uICkMx-cwWmP1bGJYCg(MissionRouteSettingView missionRouteSettingView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$PsTDxl8AapYp5-kFS7qai3elHxM(MissionRouteSettingView missionRouteSettingView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    public static void lambda$Tfa1sngq1ABlYToYgT_HbHBCqlk(MissionRouteSettingView missionRouteSettingView0, MaterialDialog materialDialog0, DialogAction dialogAction0) {
        missionRouteSettingView0.IIlll(materialDialog0, dialogAction0);
    }

    public static void lambda$bSJDJ60poQx1I2FTaz8Ly_D5jd0(MissionRouteSettingView missionRouteSettingView0, Float float0) {
    }

    public static void lambda$sA8T2E_wx-1n3eVueDs73WceLHk(MissionRouteSettingView missionRouteSettingView0, DialogInterface dialogInterface0) {
    }

    public static void lambda$sfBY7YeRoCzdG2vUUlJJAMBtVos(MissionRouteSettingView missionRouteSettingView0, SpinnerCell spinnerCell0, int v, int v1, String s) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    public void onPointTypeHintClick() {
    }
}

