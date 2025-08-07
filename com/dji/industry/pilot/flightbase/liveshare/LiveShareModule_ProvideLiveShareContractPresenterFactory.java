package com.dji.industry.pilot.flightbase.liveshare;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class LiveShareModule_ProvideLiveShareContractPresenterFactory implements Factory {
    private final Provider csI;
    private final LiveShareModule dBG;

    public LiveShareModule_ProvideLiveShareContractPresenterFactory(LiveShareModule liveShareModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareModule liveShareModule0, LiveSharePresenter liveSharePresenter0) {
        return (Presenter)Preconditions.checkNotNull(liveShareModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(liveSharePresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static LiveShareModule_ProvideLiveShareContractPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveShareModule liveShareModule0, Provider provider0) {
    }

    public Presenter auN() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.auN();
    }
}

