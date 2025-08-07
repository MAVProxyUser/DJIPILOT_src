package com.dji.industry.pilot.manualflight;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class ManualModule_ProvideManualContractPresenterFactory implements Factory {
    private final Provider csI;
    private final ManualModule eTU;

    public ManualModule_ProvideManualContractPresenterFactory(ManualModule manualModule0, Provider provider0) {
        this.eTU = manualModule0;
        this.csI = provider0;
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualModule manualModule0, ManualPresenter manualPresenter0) {
    }

    public static ManualModule_ProvideManualContractPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualModule manualModule0, Provider provider0) {
        return new ManualModule_ProvideManualContractPresenterFactory(manualModule0, provider0);
    }

    public Presenter bbi() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

