package com.dji.industry.pilot.injection.components;

import com.dji.industry.pilot.common.AppActivity;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UpgradeInteractor;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import com.dji.industry.pilot.upgrade2.controller.UpgradeController;
import io.reactivex.disposables.CompositeDisposable;

public interface ActivityComponent {
    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppActivity arg1);

    AppActivity arj();

    UpgradeInteractor ark();

    AircraftInteractor arl();

    CompositeDisposable arm();

    CameraInteractor arn();

    GimbalInteractor aro();

    MissionInteractor arp();

    AirLinkInteractor arq();

    PerceptionInteractor arr();

    ActivationInteractor ars();

    FlightHubInteractor art();

    RemoteControllerInteractor aru();

    MissionFlightInteractor arv();

    UpgradeCheckStateController arw();

    UpgradeController arx();
}

