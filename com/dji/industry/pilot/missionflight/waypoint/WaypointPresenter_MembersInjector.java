package com.dji.industry.pilot.missionflight.waypoint;

import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class WaypointPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider dfN;
    private final Provider dzy;
    private final Provider eGl;
    private final Provider eHF;
    private final Provider fCo;

    public WaypointPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0) {
        WaypointPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointPresenter0, ((View)this.csT.get()));
        WaypointPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointPresenter0, ((MissionFlightInteractor)this.eGl.get()));
        WaypointPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointPresenter0, ((WaypointSettingsManager)this.fCo.get()));
        WaypointPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointPresenter0, ((RemoteControllerInteractor)this.dfN.get()));
        WaypointPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointPresenter0, ((FlightControllerRepository)this.eHF.get()));
        WaypointPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointPresenter0, ((CameraInteractor)this.dzy.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0, MissionFlightInteractor missionFlightInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0, RemoteControllerInteractor remoteControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0, FlightControllerRepository flightControllerRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0, View waypointContract$View0) {
        waypointPresenter0.fQr = waypointContract$View0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointPresenter waypointPresenter0, WaypointSettingsManager waypointSettingsManager0) {
        waypointPresenter0.fCn = waypointSettingsManager0;
    }
}

