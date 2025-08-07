package com.dji.industry.pilot.homepage.setting.about.fragment;

import com.dji.industry.pilot.domain.interactor.UpgradeInteractor;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class AboutPresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider csV;
    private final Provider eGi;

    public AboutPresenter_Factory(Provider provider0, Provider provider1, Provider provider2) {
        this.csT = provider0;
        this.csV = provider1;
        this.eGi = provider2;
    }

    public static AboutPresenter_Factory Wwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public AboutPresenter aUb() {
        AboutPresenter aboutPresenter0 = AboutPresenter_Factory.aUc();
        AboutPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(aboutPresenter0, ((View)this.csT.get()));
        AboutPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(aboutPresenter0, ((UserRepository)this.csV.get()));
        AboutPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(aboutPresenter0, ((UpgradeInteractor)this.eGi.get()));
        return aboutPresenter0;
    }

    public static AboutPresenter aUc() {
        return new AboutPresenter();
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.aUb();
    }
}

