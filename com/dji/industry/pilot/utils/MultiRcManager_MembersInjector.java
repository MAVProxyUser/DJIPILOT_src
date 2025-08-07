package com.dji.industry.pilot.utils;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class MultiRcManager_MembersInjector implements MembersInjector {
    private final Provider csY;
    private final Provider csw;
    private final Provider dFo;
    private final Provider dSP;
    private final Provider deA;
    private final Provider dga;
    private final Provider eUO;

    public MultiRcManager_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        this.csw = provider0;
        this.deA = provider1;
        this.csY = provider2;
        this.eUO = provider3;
        this.dga = provider4;
        this.dSP = provider5;
        this.dFo = provider6;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MultiRcManager)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager multiRcManager0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new MultiRcManager_MembersInjector(provider0, provider1, provider2, provider3, provider4, provider5, provider6);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager multiRcManager0, FirmwareUpgradeRepository firmwareUpgradeRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager multiRcManager0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager multiRcManager0, RemoteControllerInteractor remoteControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager multiRcManager0, AircraftRepository aircraftRepository0) {
        multiRcManager0.dev = aircraftRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager multiRcManager0, CameraRepository cameraRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager multiRcManager0, MediaRepository mediaRepository0) {
        multiRcManager0.eTY = mediaRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiRcManager multiRcManager0, DatabaseUpgradeManager databaseUpgradeManager0) {
    }
}

