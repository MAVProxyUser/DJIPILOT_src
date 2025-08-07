package com.dji.industry.pilot.injection.components;

import com.dji.industry.pilot.diagnostic.hms.widget.HmsBatteryModuleStatus;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsCommonModuleStatusView;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsGimbalModuleStatusView;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsHdModuleStatusView;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsRemoteControllerModuleStatusView;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsRtkModuleStatusView;
import com.dji.industry.pilot.diagnostic.hms.widget.HomePageHmsButton;
import com.dji.industry.pilot.flightbase.checklist.leds.BottomAuxiliaryLightWidget;
import com.dji.industry.pilot.flightbase.checklist.leds.LEDsHideModeWidget;
import com.dji.industry.pilot.flightbase.checklist.leds.TopAuxiliaryLightWidget;
import com.dji.industry.pilot.flightbase.flightinfo.GPSInfoWidget;
import com.dji.industry.pilot.flightbase.flightinfo.TempInfoWidget;
import com.dji.industry.pilot.flightbase.flyzone.views.NfzRedAlertView;
import com.dji.industry.pilot.flightbase.flyzone.views.NfzYellowAlertView;
import com.dji.industry.pilot.flightbase.setting.accessory.speaker.view.SpeakerVoicesListView;
import com.dji.industry.pilot.flightbase.setting.common.widget.VersionAppOldCircleView;
import com.dji.industry.pilot.flightbase.setting.common.widget.VersionFlyFirmwareView2;
import com.dji.industry.pilot.flightbase.setting.common.widget.VersionPreciseDbBaseView;
import com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCaliCheckDialog;
import com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCenterCell;
import com.dji.industry.pilot.flightbase.setting.onboard.view.OnBoardInfoItemView;
import com.dji.industry.pilot.flightbase.setting.rc.calibration.view.RcOriginCalibrationView;
import com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic.MavicRcStickCalibrationView;
import com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnContentView;
import com.dji.industry.pilot.flightbase.setting.rc.professional.RcProItemView;
import com.dji.industry.pilot.flighthub.view.FlightHubStatusView;
import com.dji.industry.pilot.homepage.flymonitor.FlyMonitorService;
import com.dji.industry.pilot.manualflight.accessory.FpvLiveSharePanel;
import com.dji.industry.pilot.manualflight.accessory.FpvRealTimeVoiceWidget;
import com.dji.industry.pilot.manualflight.accessory.FpvSpeakerPanel;
import com.dji.industry.pilot.manualflight.accessory.FpvSpeakerVoiceListWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.FocusRingWheel;
import com.dji.industry.pilot.manualflight.livevideo.widgets.MultiCtrlGimbalsPopupWindow;
import com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.NavigationLEDButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadActionBar;
import com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadListWidget;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView;
import com.dji.industry.pilot.playback.view.PlayBackButton;
import com.dji.industry.pilot.view.ADSBWidget;
import com.dji.industry.pilot.view.GPSInfoDialog;
import com.dji.industry.pilot.view.LiveShareWidget;
import com.dji.industry.pilot.view.LteSignalWidget;
import com.dji.industry.pilot.view.ReadyToGoHomeDialog;
import com.dji.industry.pilot.view.SDCardStateWidget;

public interface ViewComponent {
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsBatteryModuleStatus arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsCommonModuleStatusView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsGimbalModuleStatusView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHdModuleStatusView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsRemoteControllerModuleStatusView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsRtkModuleStatusView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePageHmsButton arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BottomAuxiliaryLightWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsHideModeWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TopAuxiliaryLightWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TempInfoWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzYellowAlertView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSInfoWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzRedAlertView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionAppOldCircleView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionFlyFirmwareView2 arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionPreciseDbBaseView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCaliCheckDialog arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCenterCell arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardInfoItemView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcOriginCalibrationView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MavicRcStickCalibrationView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProCustomBtnContentView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProItemView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubStatusView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvLiveSharePanel arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvRealTimeVoiceWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerPanel arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusRingWheel arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiCtrlGimbalsPopupWindow arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomScaleWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NavigationLEDButton arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalSourceChangeView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadActionBar arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadListWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListView arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackButton arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ADSBWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSInfoDialog arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LteSignalWidget arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReadyToGoHomeDialog arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDCardStateWidget arg1);
}

