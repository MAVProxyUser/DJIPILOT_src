package com.dji.industry.pilot.flightrecord;

import com.dji.industry.pilot.data.repository.FlightRecordRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlightRecordPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider eAS;

    public FlightRecordPresenter_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPresenter flightRecordPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new FlightRecordPresenter_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPresenter flightRecordPresenter0, FlightRecordRepository flightRecordRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPresenter flightRecordPresenter0, View flightRecordContract$View0) {
    }
}

