package com.dji.industry.pilot.flightbase.setting.common.widget;

import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class VersionPreciseDbBaseView_MembersInjector implements MembersInjector {
    private final Provider dSO;
    private final Provider dSP;
    private final Provider dtI;

    public VersionPreciseDbBaseView_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionPreciseDbBaseView versionPreciseDbBaseView0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new VersionPreciseDbBaseView_MembersInjector(provider0, provider1, provider2);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionPreciseDbBaseView versionPreciseDbBaseView0, FlyZoneRepository flyZoneRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionPreciseDbBaseView versionPreciseDbBaseView0, FlightControllerRepository flightControllerRepository0) {
        versionPreciseDbBaseView0.dSM = flightControllerRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VersionPreciseDbBaseView versionPreciseDbBaseView0, DatabaseUpgradeManager databaseUpgradeManager0) {
    }
}

