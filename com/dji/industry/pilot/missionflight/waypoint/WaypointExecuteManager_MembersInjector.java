package com.dji.industry.pilot.missionflight.waypoint;

import com.dji.industry.pilot.data.interactor.MissionFlightInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class WaypointExecuteManager_MembersInjector implements MembersInjector {
    private final Provider eGl;

    public WaypointExecuteManager_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((WaypointExecuteManager)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointExecuteManager waypointExecuteManager0) {
        WaypointExecuteManager_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(waypointExecuteManager0, ((MissionFlightInteractor)this.eGl.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new WaypointExecuteManager_MembersInjector(provider0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointExecuteManager waypointExecuteManager0, MissionFlightInteractor missionFlightInteractor0) {
    }
}

