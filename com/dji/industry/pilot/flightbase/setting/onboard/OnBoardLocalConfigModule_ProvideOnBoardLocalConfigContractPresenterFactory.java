package com.dji.industry.pilot.flightbase.setting.onboard;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class OnBoardLocalConfigModule_ProvideOnBoardLocalConfigContractPresenterFactory implements Factory {
    private final Provider csI;
    private final OnBoardLocalConfigModule efb;

    public OnBoardLocalConfigModule_ProvideOnBoardLocalConfigContractPresenterFactory(OnBoardLocalConfigModule onBoardLocalConfigModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigModule onBoardLocalConfigModule0, OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0) {
    }

    public static OnBoardLocalConfigModule_ProvideOnBoardLocalConfigContractPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnBoardLocalConfigModule onBoardLocalConfigModule0, Provider provider0) {
        return new OnBoardLocalConfigModule_ProvideOnBoardLocalConfigContractPresenterFactory(onBoardLocalConfigModule0, provider0);
    }

    public Presenter aIg() {
        OnBoardLocalConfigPresenter onBoardLocalConfigPresenter0 = (OnBoardLocalConfigPresenter)this.csI.get();
        return OnBoardLocalConfigModule_ProvideOnBoardLocalConfigContractPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.efb, onBoardLocalConfigPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

