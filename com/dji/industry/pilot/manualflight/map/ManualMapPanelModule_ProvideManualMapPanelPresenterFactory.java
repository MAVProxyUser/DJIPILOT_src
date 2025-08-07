package com.dji.industry.pilot.manualflight.map;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class ManualMapPanelModule_ProvideManualMapPanelPresenterFactory implements Factory {
    private final Provider csI;
    private final ManualMapPanelModule fvp;

    public ManualMapPanelModule_ProvideManualMapPanelPresenterFactory(ManualMapPanelModule manualMapPanelModule0, Provider provider0) {
        this.fvp = manualMapPanelModule0;
        this.csI = provider0;
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualMapPanelModule manualMapPanelModule0, ManualMapPanelPresenter manualMapPanelPresenter0) {
        return (Presenter)Preconditions.checkNotNull(manualMapPanelModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(manualMapPanelPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static ManualMapPanelModule_ProvideManualMapPanelPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ManualMapPanelModule manualMapPanelModule0, Provider provider0) {
    }

    public Presenter bkk() {
        ManualMapPanelPresenter manualMapPanelPresenter0 = (ManualMapPanelPresenter)this.csI.get();
        return ManualMapPanelModule_ProvideManualMapPanelPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fvp, manualMapPanelPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.bkk();
    }
}

