package com.dji.industry.pilot.flightbase.setting.perception;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class PerceptionMenuModule_ProvidePerceptionMenuContractPresenterFactory implements Factory {
    private final Provider csI;
    private final PerceptionMenuModule ehH;

    public PerceptionMenuModule_ProvidePerceptionMenuContractPresenterFactory(PerceptionMenuModule perceptionMenuModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuModule perceptionMenuModule0, PerceptionMenuPresenter perceptionMenuPresenter0) {
        return (Presenter)Preconditions.checkNotNull(perceptionMenuModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(perceptionMenuPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static PerceptionMenuModule_ProvidePerceptionMenuContractPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuModule perceptionMenuModule0, Provider provider0) {
    }

    public Presenter aIR() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

