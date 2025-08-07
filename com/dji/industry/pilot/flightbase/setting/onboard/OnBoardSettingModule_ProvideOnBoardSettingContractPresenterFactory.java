package com.dji.industry.pilot.flightbase.setting.onboard;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class OnBoardSettingModule_ProvideOnBoardSettingContractPresenterFactory implements Factory {
    private final Provider csI;
    private final OnBoardSettingModule efg;

    public OnBoardSettingModule_ProvideOnBoardSettingContractPresenterFactory(OnBoardSettingModule onBoardSettingModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardSettingModule onBoardSettingModule0, OnBoardSettingPresenter onBoardSettingPresenter0) {
        return (Presenter)Preconditions.checkNotNull(onBoardSettingModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(onBoardSettingPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static OnBoardSettingModule_ProvideOnBoardSettingContractPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardSettingModule onBoardSettingModule0, Provider provider0) {
    }

    public Presenter aIm() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

