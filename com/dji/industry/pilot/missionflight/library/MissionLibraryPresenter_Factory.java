package com.dji.industry.pilot.missionflight.library;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class MissionLibraryPresenter_Factory implements Factory {
    private final Provider dsW;
    private final Provider eGl;

    public MissionLibraryPresenter_Factory(Provider provider0, Provider provider1) {
        this.dsW = provider0;
        this.eGl = provider1;
    }

    public static MissionLibraryPresenter_Factory Wwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static MissionLibraryPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View missionLibraryContract$View0) {
        return new MissionLibraryPresenter(missionLibraryContract$View0);
    }

    public MissionLibraryPresenter bml() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

