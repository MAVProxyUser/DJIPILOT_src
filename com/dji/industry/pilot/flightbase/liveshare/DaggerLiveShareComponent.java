package com.dji.industry.pilot.flightbase.liveshare;

import android.content.Context;
import com.dji.industry.pandora.media.MediaFetcher;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.BatteryRepository;
import com.dji.industry.pilot.data.repository.CameraStreamRepository;
import com.dji.industry.pilot.data.repository.DJISaveCompressedFlightLogManager;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository_Factory;
import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsBatteryModuleStatus;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsBatteryModuleStatus_MembersInjector;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsCommonModuleStatusView;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsGimbalModuleStatusView;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsHdModuleStatusView;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsRemoteControllerModuleStatusView;
import com.dji.industry.pilot.diagnostic.hms.widget.HmsRtkModuleStatusView;
import com.dji.industry.pilot.diagnostic.hms.widget.HomePageHmsButton;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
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
import com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCaliCheckDialog_MembersInjector;
import com.dji.industry.pilot.flightbase.setting.flyc.masscenter.MassCenterCell;
import com.dji.industry.pilot.flightbase.setting.onboard.view.OnBoardInfoItemView;
import com.dji.industry.pilot.flightbase.setting.rc.calibration.view.RcOriginCalibrationView;
import com.dji.industry.pilot.flightbase.setting.rc.calibration.view.mavic.MavicRcStickCalibrationView;
import com.dji.industry.pilot.flightbase.setting.rc.professional.RcProCustomBtnContentView;
import com.dji.industry.pilot.flightbase.setting.rc.professional.RcProItemView;
import com.dji.industry.pilot.flighthub.view.FlightHubStatusView;
import com.dji.industry.pilot.homepage.flymonitor.FlyMonitorService;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.manualflight.accessory.FpvLiveSharePanel;
import com.dji.industry.pilot.manualflight.accessory.FpvRealTimeVoiceWidget;
import com.dji.industry.pilot.manualflight.accessory.FpvSpeakerPanel;
import com.dji.industry.pilot.manualflight.accessory.FpvSpeakerPanel_MembersInjector;
import com.dji.industry.pilot.manualflight.accessory.FpvSpeakerVoiceListWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.FocusRingWheel;
import com.dji.industry.pilot.manualflight.livevideo.widgets.MultiCtrlGimbalsPopupWindow;
import com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget;
import com.dji.industry.pilot.manualflight.livevideo.widgets.ZoomScaleWidget_MembersInjector;
import com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.NavigationLEDButton;
import com.dji.industry.pilot.manualflight.livevideo.widgets.accessory.NavigationLEDButton_MembersInjector;
import com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView;
import com.dji.industry.pilot.manualflight.livevideo.widgets.multirc.MultiRcGimbalSourceChangeView_MembersInjector;
import com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadActionBar;
import com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadActionBar_MembersInjector;
import com.dji.industry.pilot.manualflight.livevideo.widgets.payload.PayloadListWidget;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListPresenter;
import com.dji.industry.pilot.missionflight.mapping.checklist.MappingCheckListView;
import com.dji.industry.pilot.playback.view.PlayBackButton;
import com.dji.industry.pilot.view.ADSBWidget;
import com.dji.industry.pilot.view.ADSBWidget_MembersInjector;
import com.dji.industry.pilot.view.GPSInfoDialog;
import com.dji.industry.pilot.view.LteSignalWidget;
import com.dji.industry.pilot.view.ReadyToGoHomeDialog;
import com.dji.industry.pilot.view.SDCardStateWidget;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerLiveShareComponent implements LiveShareComponent {
    public static final class Builder {
        private AppComponent csZ;
        private LiveShareModule dBE;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightbase.liveshare.DaggerLiveShareComponent.1 daggerLiveShareComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareModule liveShareModule0) {
        }

        public LiveShareComponent auI() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_context implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_context(AppComponent appComponent0) {
        }

        public Context arB() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private Provider contextProvider;
    private final AppComponent csZ;
    private Provider dBB;
    private Provider dBC;
    private Provider dBD;

    private DaggerLiveShareComponent(LiveShareModule liveShareModule0, AppComponent appComponent0) {
    }

    DaggerLiveShareComponent(LiveShareModule liveShareModule0, AppComponent appComponent0, com.dji.industry.pilot.flightbase.liveshare.DaggerLiveShareComponent.1 daggerLiveShareComponent$10) {
    }

    private AircraftInteractor Uy() {
    }

    private HmsBatteryModuleStatus Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsBatteryModuleStatus hmsBatteryModuleStatus0) {
        HmsBatteryModuleStatus_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hmsBatteryModuleStatus0, ((BatteryRepository)Preconditions.checkNotNull(this.csZ.aVb(), "Cannot return null from a non-@Nullable component method")));
        HmsBatteryModuleStatus_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hmsBatteryModuleStatus0, ((AircraftRepository)Preconditions.checkNotNull(this.csZ.aUL(), "Cannot return null from a non-@Nullable component method")));
        return hmsBatteryModuleStatus0;
    }

    private HmsCommonModuleStatusView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsCommonModuleStatusView hmsCommonModuleStatusView0) {
    }

    private HmsGimbalModuleStatusView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0) {
    }

    private HmsHdModuleStatusView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHdModuleStatusView hmsHdModuleStatusView0) {
    }

    private HmsRemoteControllerModuleStatusView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsRemoteControllerModuleStatusView hmsRemoteControllerModuleStatusView0) {
    }

    private HmsRtkModuleStatusView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsRtkModuleStatusView hmsRtkModuleStatusView0) {
    }

    private HomePageHmsButton Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePageHmsButton homePageHmsButton0) {
    }

    private BottomAuxiliaryLightWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BottomAuxiliaryLightWidget bottomAuxiliaryLightWidget0) {
    }

    private LEDsHideModeWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsHideModeWidget lEDsHideModeWidget0) {
    }

    private TopAuxiliaryLightWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TopAuxiliaryLightWidget topAuxiliaryLightWidget0) {
    }

    private TempInfoWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TempInfoWidget tempInfoWidget0) {
    }

    private NfzYellowAlertView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzYellowAlertView nfzYellowAlertView0) {
    }

    private FlightControllerDataRepository Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerDataRepository flightControllerDataRepository0) {
    }

    private LiveShareWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareWidget liveShareWidget0) {
        LiveShareWidget_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveShareWidget0, ((Presenter)this.dBD.get()));
        return liveShareWidget0;
    }

    private SpeakerVoicesListView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0) {
    }

    private VersionAppOldCircleView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionAppOldCircleView versionAppOldCircleView0) {
    }

    private VersionFlyFirmwareView2 Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionFlyFirmwareView2 versionFlyFirmwareView20) {
    }

    private VersionPreciseDbBaseView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionPreciseDbBaseView versionPreciseDbBaseView0) {
    }

    private MassCaliCheckDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCaliCheckDialog massCaliCheckDialog0) {
        MassCaliCheckDialog_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(massCaliCheckDialog0, this.auG());
        return massCaliCheckDialog0;
    }

    private MassCenterCell Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCenterCell massCenterCell0) {
    }

    private OnBoardInfoItemView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardInfoItemView onBoardInfoItemView0) {
    }

    private RcOriginCalibrationView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcOriginCalibrationView rcOriginCalibrationView0) {
    }

    private MavicRcStickCalibrationView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MavicRcStickCalibrationView mavicRcStickCalibrationView0) {
    }

    private RcProCustomBtnContentView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProCustomBtnContentView rcProCustomBtnContentView0) {
    }

    private RcProItemView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProItemView rcProItemView0) {
    }

    private FlightHubStatusView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubStatusView flightHubStatusView0) {
    }

    private FlyMonitorService Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService flyMonitorService0) {
    }

    private FpvRealTimeVoiceWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0) {
    }

    private FpvSpeakerPanel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerPanel fpvSpeakerPanel0) {
        FpvSpeakerPanel_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fpvSpeakerPanel0, ((AccessoryRepository)Preconditions.checkNotNull(this.csZ.aVa(), "Cannot return null from a non-@Nullable component method")));
        return fpvSpeakerPanel0;
    }

    private FpvSpeakerVoiceListWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0) {
    }

    private FocusRingWheel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusRingWheel focusRingWheel0) {
    }

    private MultiCtrlGimbalsPopupWindow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiCtrlGimbalsPopupWindow multiCtrlGimbalsPopupWindow0) {
    }

    private ZoomScaleWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomScaleWidget zoomScaleWidget0) {
        ZoomScaleWidget_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(zoomScaleWidget0, this.auE());
        return zoomScaleWidget0;
    }

    private NavigationLEDButton Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NavigationLEDButton navigationLEDButton0) {
        NavigationLEDButton_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(navigationLEDButton0, ((FlightControllerRepository)Preconditions.checkNotNull(this.csZ.aUP(), "Cannot return null from a non-@Nullable component method")));
        return navigationLEDButton0;
    }

    private MultiRcGimbalSourceChangeView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0) {
        MultiRcGimbalSourceChangeView_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcGimbalSourceChangeView0, ((CameraStreamRepository)Preconditions.checkNotNull(this.csZ.aVn(), "Cannot return null from a non-@Nullable component method")));
        MultiRcGimbalSourceChangeView_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcGimbalSourceChangeView0, ((CameraRepository)Preconditions.checkNotNull(this.csZ.aUM(), "Cannot return null from a non-@Nullable component method")));
        MultiRcGimbalSourceChangeView_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(multiRcGimbalSourceChangeView0, ((AirLinkRepository)Preconditions.checkNotNull(this.csZ.aUR(), "Cannot return null from a non-@Nullable component method")));
        return multiRcGimbalSourceChangeView0;
    }

    private PayloadActionBar Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadActionBar payloadActionBar0) {
        PayloadActionBar_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadActionBar0, ((PayloadRepository)Preconditions.checkNotNull(this.csZ.aUZ(), "Cannot return null from a non-@Nullable component method")));
        PayloadActionBar_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadActionBar0, ((MediaFetcher)Preconditions.checkNotNull(this.csZ.aVg(), "Cannot return null from a non-@Nullable component method")));
        return payloadActionBar0;
    }

    private MappingCheckListView Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListView mappingCheckListView0) {
    }

    private PlayBackButton Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackButton playBackButton0) {
    }

    private ADSBWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ADSBWidget aDSBWidget0) {
        ADSBWidget_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(aDSBWidget0, ((FlightControllerRepository)Preconditions.checkNotNull(this.csZ.aUP(), "Cannot return null from a non-@Nullable component method")));
        return aDSBWidget0;
    }

    private GPSInfoDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSInfoDialog gPSInfoDialog0) {
    }

    private LteSignalWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LteSignalWidget lteSignalWidget0) {
    }

    private ReadyToGoHomeDialog Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReadyToGoHomeDialog readyToGoHomeDialog0) {
    }

    private SDCardStateWidget Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDCardStateWidget sDCardStateWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsBatteryModuleStatus hmsBatteryModuleStatus0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsCommonModuleStatusView hmsCommonModuleStatusView0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hmsCommonModuleStatusView0);
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHdModuleStatusView hmsHdModuleStatusView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsRemoteControllerModuleStatusView hmsRemoteControllerModuleStatusView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsRtkModuleStatusView hmsRtkModuleStatusView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePageHmsButton homePageHmsButton0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BottomAuxiliaryLightWidget bottomAuxiliaryLightWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LEDsHideModeWidget lEDsHideModeWidget0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lEDsHideModeWidget0);
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TopAuxiliaryLightWidget topAuxiliaryLightWidget0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(topAuxiliaryLightWidget0);
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(TempInfoWidget tempInfoWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzYellowAlertView nfzYellowAlertView0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareModule liveShareModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSInfoWidget gPSInfoWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzRedAlertView nfzRedAlertView0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.liveshare.LiveShareComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareWidget liveShareWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SpeakerVoicesListView speakerVoicesListView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionAppOldCircleView versionAppOldCircleView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionFlyFirmwareView2 versionFlyFirmwareView20) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionPreciseDbBaseView versionPreciseDbBaseView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCaliCheckDialog massCaliCheckDialog0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MassCenterCell massCenterCell0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardInfoItemView onBoardInfoItemView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcOriginCalibrationView rcOriginCalibrationView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MavicRcStickCalibrationView mavicRcStickCalibrationView0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(mavicRcStickCalibrationView0);
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProCustomBtnContentView rcProCustomBtnContentView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcProItemView rcProItemView0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rcProItemView0);
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubStatusView flightHubStatusView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyMonitorService flyMonitorService0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvLiveSharePanel fpvLiveSharePanel0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvRealTimeVoiceWidget fpvRealTimeVoiceWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerPanel fpvSpeakerPanel0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FocusRingWheel focusRingWheel0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiCtrlGimbalsPopupWindow multiCtrlGimbalsPopupWindow0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ZoomScaleWidget zoomScaleWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NavigationLEDButton navigationLEDButton0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcGimbalSourceChangeView multiRcGimbalSourceChangeView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadActionBar payloadActionBar0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadListWidget payloadListWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingCheckListView mappingCheckListView0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackButton playBackButton0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ADSBWidget aDSBWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GPSInfoDialog gPSInfoDialog0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(com.dji.industry.pilot.view.LiveShareWidget liveShareWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LteSignalWidget lteSignalWidget0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ReadyToGoHomeDialog readyToGoHomeDialog0) {
    }

    @Override  // com.dji.industry.pilot.injection.components.ViewComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SDCardStateWidget sDCardStateWidget0) {
    }

    public static Builder auC() {
    }

    private FlightHubInteractor auD() {
    }

    private CameraInteractor auE() {
    }

    private FlightControllerDataRepository auF() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerDataRepository_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DJISaveCompressedFlightLogManager)Preconditions.checkNotNull(this.csZ.aVc(), "Cannot return null from a non-@Nullable component method")), ((CameraStreamRepository)Preconditions.checkNotNull(this.csZ.aVn(), "Cannot return null from a non-@Nullable component method"))));
    }

    private FlightControllerInteractor auG() {
    }

    private MappingCheckListPresenter auH() {
    }

    class com.dji.industry.pilot.flightbase.liveshare.DaggerLiveShareComponent.1 {
    }

}

