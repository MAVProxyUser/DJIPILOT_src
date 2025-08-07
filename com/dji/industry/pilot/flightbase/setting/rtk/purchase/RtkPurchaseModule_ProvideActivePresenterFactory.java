package com.dji.industry.pilot.flightbase.setting.rtk.purchase;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class RtkPurchaseModule_ProvideActivePresenterFactory implements Factory {
    private final Provider csI;
    private final RtkPurchaseModule ewM;

    public RtkPurchaseModule_ProvideActivePresenterFactory(RtkPurchaseModule rtkPurchaseModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPurchaseModule rtkPurchaseModule0, RtkPurchasePresenter rtkPurchasePresenter0) {
    }

    public static RtkPurchaseModule_ProvideActivePresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPurchaseModule rtkPurchaseModule0, Provider provider0) {
    }

    public Presenter aOh() {
        RtkPurchasePresenter rtkPurchasePresenter0 = (RtkPurchasePresenter)this.csI.get();
        return RtkPurchaseModule_ProvideActivePresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ewM, rtkPurchasePresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

