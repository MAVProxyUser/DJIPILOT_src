package com.dji.industry.pilot.flightrecord;

import dagger.MembersInjector;
import javax.inject.Provider;

public final class FlightRecordPlayerActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;

    public FlightRecordPlayerActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPlayerActivity flightRecordPlayerActivity0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        return new FlightRecordPlayerActivity_MembersInjector(provider0, provider1, provider2, provider3);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordPlayerActivity flightRecordPlayerActivity0, Presenter flightRecordPlayerContract$Presenter0) {
        flightRecordPlayerActivity0.ezT = flightRecordPlayerContract$Presenter0;
    }
}

