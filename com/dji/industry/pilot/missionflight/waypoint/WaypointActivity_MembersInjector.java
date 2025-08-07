package com.dji.industry.pilot.missionflight.waypoint;

import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class WaypointActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;
    private final Provider fCo;
    private final Provider fQl;

    public WaypointActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwww(WaypointActivity waypointActivity0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0, Presenter waypointContract$Presenter0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointActivity waypointActivity0, WaypointSettingsManager waypointSettingsManager0) {
        waypointActivity0.fCn = waypointSettingsManager0;
    }
}

