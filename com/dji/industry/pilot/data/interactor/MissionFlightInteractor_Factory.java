package com.dji.industry.pilot.data.interactor;

import com.dji.industry.pilot.data.repository.MissionFlightRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class MissionFlightInteractor_Factory implements Factory {
    private final Provider cKK;

    public MissionFlightInteractor_Factory(Provider provider0) {
        this.cKK = provider0;
    }

    public static MissionFlightInteractor_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static MissionFlightInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MissionFlightRepository missionFlightRepository0) {
    }

    public MissionFlightInteractor Zh() {
        return MissionFlightInteractor_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MissionFlightRepository)this.cKK.get()));
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.Zh();
    }
}

