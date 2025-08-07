package com.dji.industry.pilot.homepage;

import android.content.Context;
import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.interactor.UpgradeInteractor;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HomePresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csV;
    private final Provider csW;
    private final Provider csX;
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider dBH;
    private final Provider dEc;
    private final Provider dFo;
    private final Provider dQN;
    private final Provider dSP;
    private final Provider dYM;
    private final Provider dbk;
    private final Provider deD;
    private final Provider dga;
    private final Provider dzy;
    private final Provider eGi;
    private final Provider eGj;
    private final Provider eGk;
    private final Provider eGl;
    private final Provider edT;

    public HomePresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17, Provider provider18, Provider provider19, Provider provider20, Provider provider21) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, Context context0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, MissionFlightInteractor missionFlightInteractor0) {
        homePresenter0.eFM = missionFlightInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, AccessoryRepository accessoryRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, DataLockerRepository dataLockerRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, DiagnosticRepository diagnosticRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, FirmwareUpgradeRepository firmwareUpgradeRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, KeyManagerDataRepository keyManagerDataRepository0) {
        homePresenter0.edR = keyManagerDataRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, UpgradeSelfRepository upgradeSelfRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, PayloadDataRepository payloadDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, ActivationInteractor activationInteractor0) {
        homePresenter0.csO = activationInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, AirLinkInteractor airLinkInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, FlightControllerInteractor flightControllerInteractor0) {
        homePresenter0.csN = flightControllerInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, FlightHubInteractor flightHubInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, GimbalInteractor gimbalInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, RemoteControllerInteractor remoteControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, UpgradeInteractor upgradeInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, CameraRepository cameraRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, UserRepository userRepository0) {
        homePresenter0.csM = userRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, View homeContract$View0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomePresenter homePresenter0, DatabaseUpgradeManager databaseUpgradeManager0) {
    }
}

