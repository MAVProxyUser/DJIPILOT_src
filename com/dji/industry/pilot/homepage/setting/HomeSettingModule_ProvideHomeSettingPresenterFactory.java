package com.dji.industry.pilot.homepage.setting;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class HomeSettingModule_ProvideHomeSettingPresenterFactory implements Factory {
    private final Provider csI;
    private final HomeSettingModule eKF;

    public HomeSettingModule_ProvideHomeSettingPresenterFactory(HomeSettingModule homeSettingModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingModule homeSettingModule0, HomeSettingPresenter homeSettingPresenter0) {
    }

    public static HomeSettingModule_ProvideHomeSettingPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingModule homeSettingModule0, Provider provider0) {
    }

    public Presenter aTU() {
        HomeSettingPresenter homeSettingPresenter0 = (HomeSettingPresenter)this.csI.get();
        return HomeSettingModule_ProvideHomeSettingPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eKF, homeSettingPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

