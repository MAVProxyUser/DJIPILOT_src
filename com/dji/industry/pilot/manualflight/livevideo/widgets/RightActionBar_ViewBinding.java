package com.dji.industry.pilot.manualflight.livevideo.widgets;

import android.view.View;
import butterknife.Unbinder;
import butterknife.internal.Utils;
import com.dji.industry.pandora.uikit.widget.CheckableImageButton;
import com.dji.industry.pilot.manualflight.camera.HyperanalyticInfoView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.focusmode.FocusModeLazyWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DisplayModeWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.DualLight245MSXWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.FFCWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.IsothermButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.ThermalMeteringButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2DisplayModeWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2MsxLevelWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.thermal.XT2SettingButton;

public class RightActionBar_ViewBinding implements Unbinder {
    private RightActionBar ffV;

    public RightActionBar_ViewBinding(RightActionBar rightActionBar0) {
    }

    public RightActionBar_ViewBinding(RightActionBar rightActionBar0, View view0) {
        this.ffV = rightActionBar0;
        rightActionBar0.mSpace = Utils.findRequiredView(view0, 0x7F0A06C7, "field \'mSpace\'");  // id:liveVideo_actionBar_space
        rightActionBar0.mOpticalZoomBtn = (CheckableImageButton)Utils.findRequiredViewAsType(view0, 0x7F0A06C6, "field \'mOpticalZoomBtn\'", CheckableImageButton.class);  // id:liveVideo_actionBar_optical_zoom_civ
        rightActionBar0.mFocusRingBtn = (FocusModeLazyWidget)Utils.findRequiredViewAsType(view0, 0x7F0A06C0, "field \'mFocusRingBtn\'", FocusModeLazyWidget.class);  // id:liveVideo_actionBar_focus_ring_civ
        rightActionBar0.mZoomExposeBtn = (CheckableImageButton)Utils.findRequiredViewAsType(view0, 0x7F0A06CB, "field \'mZoomExposeBtn\'", CheckableImageButton.class);  // id:liveVideo_actionBar_zoom_and_expose_civ
        rightActionBar0.mThermalScaleFl = (DigitalZoomWidget)Utils.findRequiredViewAsType(view0, 0x7F0A06C3, "field \'mThermalScaleFl\'", DigitalZoomWidget.class);  // id:liveVideo_actionBar_iv_thermal_zoom_fl
        rightActionBar0.mXT2DisplayModeWidget = (XT2DisplayModeWidget)Utils.findRequiredViewAsType(view0, 0x7F0A06C9, "field \'mXT2DisplayModeWidget\'", XT2DisplayModeWidget.class);  // id:liveVideo_actionBar_xt2_display_mode
        rightActionBar0.mDualLight245MSXWidget = (DualLight245MSXWidget)Utils.findRequiredViewAsType(view0, 0x7F0A0375, "field \'mDualLight245MSXWidget\'", DualLight245MSXWidget.class);  // id:dual_245_camera_msx_button
        rightActionBar0.mFFCWidget = (FFCWidget)Utils.findRequiredViewAsType(view0, 0x7F0A06BE, "field \'mFFCWidget\'", FFCWidget.class);  // id:liveVideo_actionBar_ffc_widget
        rightActionBar0.mAeLockWidget = (AeLockWidget)Utils.findRequiredViewAsType(view0, 0x7F0A06B9, "field \'mAeLockWidget\'", AeLockWidget.class);  // id:liveVideo_actionBar_ae_lock
        rightActionBar0.mThermalMeteringBtn = (ThermalMeteringButton)Utils.findRequiredViewAsType(view0, 0x7F0A06C4, "field \'mThermalMeteringBtn\'", ThermalMeteringButton.class);  // id:liveVideo_actionBar_metering_mode
        rightActionBar0.mXT2SettingButton = (XT2SettingButton)Utils.findRequiredViewAsType(view0, 0x7F0A06CA, "field \'mXT2SettingButton\'", XT2SettingButton.class);  // id:liveVideo_actionBar_xt2_setting_btn
        rightActionBar0.mXT2MsxLevelWidget = (XT2MsxLevelWidget)Utils.findRequiredViewAsType(view0, 0x7F0A06C5, "field \'mXT2MsxLevelWidget\'", XT2MsxLevelWidget.class);  // id:liveVideo_actionBar_msxLevel_widget
        rightActionBar0.mFocusDistanceButton = (FocusDistanceButton)Utils.findRequiredViewAsType(view0, 0x7F0A06BF, "field \'mFocusDistanceButton\'", FocusDistanceButton.class);  // id:liveVideo_actionBar_focus_distance_open_btn
        rightActionBar0.mIsothermButton = (IsothermButton)Utils.findRequiredViewAsType(view0, 0x7F0A06C2, "field \'mIsothermButton\'", IsothermButton.class);  // id:liveVideo_actionBar_isotherm_widget
        rightActionBar0.mDisplayModeWidget = (DisplayModeWidget)Utils.findRequiredViewAsType(view0, 0x7F0A06BC, "field \'mDisplayModeWidget\'", DisplayModeWidget.class);  // id:liveVideo_actionBar_display_mode
        rightActionBar0.mHyperanalyticInfoView = (HyperanalyticInfoView)Utils.findRequiredViewAsType(view0, 0x7F0A01F1, "field \'mHyperanalyticInfoView\'", HyperanalyticInfoView.class);  // id:camera_hyperanalytic_info_view
        rightActionBar0.mAverageMeteringWidget = (AverageMeteringWidget)Utils.findRequiredViewAsType(view0, 0x7F0A06BB, "field \'mAverageMeteringWidget\'", AverageMeteringWidget.class);  // id:liveVideo_actionBar_average_metering
    }

    @Override  // butterknife.Unbinder
    public void unbind() {
    }
}

