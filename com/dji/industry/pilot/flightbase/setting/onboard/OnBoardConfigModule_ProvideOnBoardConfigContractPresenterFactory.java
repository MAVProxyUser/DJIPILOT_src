package com.dji.industry.pilot.flightbase.setting.onboard;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class OnBoardConfigModule_ProvideOnBoardConfigContractPresenterFactory implements Factory {
    private final Provider csI;
    private final OnBoardConfigModule eeR;

    public OnBoardConfigModule_ProvideOnBoardConfigContractPresenterFactory(OnBoardConfigModule onBoardConfigModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardConfigModule onBoardConfigModule0, OnBoardConfigPresenter onBoardConfigPresenter0) {
        return (Presenter)Preconditions.checkNotNull(onBoardConfigModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardConfigPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static OnBoardConfigModule_ProvideOnBoardConfigContractPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardConfigModule onBoardConfigModule0, Provider provider0) {
    }

    public Presenter aIb() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

