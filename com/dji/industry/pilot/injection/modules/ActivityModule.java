package com.dji.industry.pilot.injection.modules;

import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.repository.MediaDataRepository;
import com.dji.industry.pilot.data.repository.PerceptionDataRepository;
import com.dji.industry.pilot.data.repository.RemoteControllerDataRepository;
import com.dji.industry.pilot.data.repository.impl.BatteryDataRepository;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.data.repository.impl.RtkDataRepository;
import com.dji.industry.pilot.data.repository.impl.SettingDataRepository;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UpgradeInteractor;
import com.dji.industry.pilot.domain.interactor.UserInteractor;
import com.dji.industry.pilot.domain.repository.ActivationRepository;
import com.dji.industry.pilot.domain.repository.AirLinkRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import com.dji.industry.pilot.domain.repository.MissionRepository;
import com.dji.industry.pilot.domain.repository.PerceptionRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.domain.repository.UpgradeRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.ActivityScope;
import com.dji.industry.pilot.upgrade2.controller.BaseUpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.BaseUpgradeController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import dagger.Provides;
import io.reactivex.disposables.CompositeDisposable;

public class ActivityModule {
    private final AppActivity eNo;

    public ActivityModule(AppActivity appActivity0) {
        this.eNo = appActivity0;
    }

    @ActivityScope
    @Provides
    ActivationInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivationRepository activationRepository0) {
        return new ActivationInteractor(activationRepository0);
    }

    @ActivityScope
    @Provides
    AirLinkInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirLinkRepository airLinkRepository0) {
        return new AirLinkInteractor(airLinkRepository0);
    }

    AircraftInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftRepository aircraftRepository0) {
    }

    CameraInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraRepository cameraRepository0) {
    }

    FlightControllerInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightControllerRepository flightControllerRepository0) {
    }

    FlightHubInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightHubRepository flightHubRepository0, RemoteControllerRepository remoteControllerRepository0) {
    }

    MissionInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionRepository missionRepository0) {
    }

    PerceptionInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionRepository perceptionRepository0) {
    }

    @ActivityScope
    @Provides
    RemoteControllerInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerRepository remoteControllerRepository0) {
        return new RemoteControllerInteractor(remoteControllerRepository0);
    }

    UpgradeInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeRepository upgradeRepository0) {
    }

    GimbalInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GimbalRepository gimbalRepository0) {
    }

    @ActivityScope
    @Provides
    UserInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserRepository userRepository0) {
        return new UserInteractor(userRepository0);
    }

    UpgradeCheckStateController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeCheckStateController baseUpgradeCheckStateController0) {
    }

    public UpgradeController Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseUpgradeController baseUpgradeController0) {
    }

    AppActivity aVG() {
    }

    CompositeDisposable aVH() {
    }

    @ActivityScope
    @Provides
    SettingDataRepository aVI() {
        return SettingDataRepository.getInstance();
    }

    RemoteControllerDataRepository aVJ() {
    }

    PayloadDataRepository aVK() {
    }

    PerceptionDataRepository aVL() {
    }

    BatteryDataRepository aVM() {
    }

    MediaDataRepository aVN() {
    }

    RtkDataRepository aVO() {
    }
}

