package com.dji.industry.pilot.manualflight;

import com.dji.industry.pilot.data.repository.FlightRecordRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.RtkRepository;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.MissionInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.GimbalRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ManualFlyTipsNotifier_MembersInjector implements MembersInjector {
    private final Provider csY;
    private final Provider csx;
    private final Provider dYM;
    private final Provider dzY;
    private final Provider dzy;
    private final Provider eHF;
    private final Provider eTQ;
    private final Provider eTR;
    private final Provider eTS;
    private final Provider edS;
    private final Provider euF;

    public ManualFlyTipsNotifier_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((ManualFlyTipsNotifier)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9, Provider provider10) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, FlightRecordRepository flightRecordRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, KeyManagerDataRepository keyManagerDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, RtkRepository rtkRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, AirLinkInteractor airLinkInteractor0) {
        manualFlyTipsNotifier0.dYJ = airLinkInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, FlightControllerInteractor flightControllerInteractor0) {
        manualFlyTipsNotifier0.csP = flightControllerInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, MissionInteractor missionInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, PerceptionInteractor perceptionInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, FlightControllerRepository flightControllerRepository0) {
        manualFlyTipsNotifier0.dGo = flightControllerRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualFlyTipsNotifier manualFlyTipsNotifier0, GimbalRepository gimbalRepository0) {
    }
}

