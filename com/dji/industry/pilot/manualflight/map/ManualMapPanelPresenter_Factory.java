package com.dji.industry.pilot.manualflight.map;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class ManualMapPanelPresenter_Factory implements Factory {
    private final Provider csT;

    public ManualMapPanelPresenter_Factory(Provider provider0) {
    }

    public static ManualMapPanelPresenter_Factory Wwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new ManualMapPanelPresenter_Factory(provider0);
    }

    public ManualMapPanelPresenter bkm() {
    }

    public static ManualMapPanelPresenter bkn() {
        return new ManualMapPanelPresenter();
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.bkm();
    }
}

