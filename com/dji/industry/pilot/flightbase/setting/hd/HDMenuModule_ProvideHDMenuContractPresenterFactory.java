package com.dji.industry.pilot.flightbase.setting.hd;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class HDMenuModule_ProvideHDMenuContractPresenterFactory implements Factory {
    private final Provider csI;
    private final HDMenuModule dYH;

    public HDMenuModule_ProvideHDMenuContractPresenterFactory(HDMenuModule hDMenuModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMenuModule hDMenuModule0, HDMenuPresenter hDMenuPresenter0) {
    }

    public static HDMenuModule_ProvideHDMenuContractPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDMenuModule hDMenuModule0, Provider provider0) {
        return new HDMenuModule_ProvideHDMenuContractPresenterFactory(hDMenuModule0, provider0);
    }

    public Presenter aGb() {
        HDMenuPresenter hDMenuPresenter0 = (HDMenuPresenter)this.csI.get();
        return HDMenuModule_ProvideHDMenuContractPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dYH, hDMenuPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.aGb();
    }
}

