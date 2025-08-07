package com.dji.industry.pilot.flightbase.setting.common;

import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.impl.BatteryDataRepository;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class CommonMenuPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csV;
    private final Provider csW;
    private final Provider csx;
    private final Provider dEc;
    private final Provider dFo;
    private final Provider dQN;
    private final Provider dQO;
    private final Provider dQP;
    private final Provider dtI;
    private final Provider dzX;
    private final Provider dzY;
    private final Provider dzy;

    public CommonMenuPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, FlyZoneRepository flyZoneRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, KeyManagerDataRepository keyManagerDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, BatteryDataRepository batteryDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, PayloadDataRepository payloadDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, AircraftInteractor aircraftInteractor0) {
        commonMenuPresenter0.mAircraftInteractor = aircraftInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, FlightHubInteractor flightHubInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, GimbalInteractor gimbalInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, RemoteControllerInteractor remoteControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, CameraRepository cameraRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, UserRepository userRepository0) {
        commonMenuPresenter0.csM = userRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonMenuPresenter commonMenuPresenter0, View commonMenuContract$View0) {
    }
}

