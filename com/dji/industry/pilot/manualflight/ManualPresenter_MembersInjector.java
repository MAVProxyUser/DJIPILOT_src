package com.dji.industry.pilot.manualflight;

import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.data.repository.FlightControllerDataRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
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
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ManualPresenter_MembersInjector implements MembersInjector {
    private final Provider csY;
    private final Provider csx;
    private final Provider dBA;
    private final Provider dEc;
    private final Provider dFo;
    private final Provider dMQ;
    private final Provider dSP;
    private final Provider dYM;
    private final Provider dzX;
    private final Provider dzy;
    private final Provider eTQ;
    private final Provider eUN;
    private final Provider eUO;
    private final Provider eUP;
    private final Provider edS;
    private final Provider edT;
    private final Provider eoF;
    private final Provider exm;

    public ManualPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10, Provider provider11, Provider provider12, Provider provider13, Provider provider14, Provider provider15, Provider provider16, Provider provider17) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, AccessoryRepository accessoryRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, FlightControllerDataRepository flightControllerDataRepository0) {
        manualPresenter0.dBu = flightControllerDataRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, KeyManagerDataRepository keyManagerDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, PayloadDataRepository payloadDataRepository0) {
        manualPresenter0.eTZ = payloadDataRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, ActivationInteractor activationInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, AirLinkInteractor airLinkInteractor0) {
        manualPresenter0.dYJ = airLinkInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, FlightHubInteractor flightHubInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, GimbalInteractor gimbalInteractor0) {
        manualPresenter0.dsR = gimbalInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, MissionInteractor missionInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, PerceptionInteractor perceptionInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, RemoteControllerInteractor remoteControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, CameraRepository cameraRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, MediaRepository mediaRepository0) {
        manualPresenter0.eTY = mediaRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, RemoteControllerRepository remoteControllerRepository0) {
        manualPresenter0.cNd = remoteControllerRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualPresenter manualPresenter0, DatabaseUpgradeManager databaseUpgradeManager0) {
    }
}

