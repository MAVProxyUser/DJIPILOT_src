package com.dji.industry.pilot.diagnostic.hms.widget;

import com.dji.industry.pilot.data.repository.BatteryRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HmsBatteryModuleStatus_MembersInjector implements MembersInjector {
    private final Provider deA;
    private final Provider deY;

    public HmsBatteryModuleStatus_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new HmsBatteryModuleStatus_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsBatteryModuleStatus hmsBatteryModuleStatus0, BatteryRepository batteryRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsBatteryModuleStatus hmsBatteryModuleStatus0, AircraftRepository aircraftRepository0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsBatteryModuleStatus hmsBatteryModuleStatus0) {
    }
}

