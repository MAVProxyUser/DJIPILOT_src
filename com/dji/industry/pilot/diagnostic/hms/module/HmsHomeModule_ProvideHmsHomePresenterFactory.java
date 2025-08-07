package com.dji.industry.pilot.diagnostic.hms.module;

import com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract.Presenter;
import com.dji.industry.pilot.diagnostic.hms.presenter.HmsHomePresenter;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class HmsHomeModule_ProvideHmsHomePresenterFactory implements Factory {
    private final Provider csI;
    private final HmsHomeModule def;

    public HmsHomeModule_ProvideHmsHomePresenterFactory(HmsHomeModule hmsHomeModule0, Provider provider0) {
        this.def = hmsHomeModule0;
        this.csI = provider0;
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomeModule hmsHomeModule0, HmsHomePresenter hmsHomePresenter0) {
    }

    public static HmsHomeModule_ProvideHmsHomePresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomeModule hmsHomeModule0, Provider provider0) {
        return new HmsHomeModule_ProvideHmsHomePresenterFactory(hmsHomeModule0, provider0);
    }

    public Presenter alG() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.alG();
    }
}

