package com.dji.industry.pilot.homepage.dpad.contract;

import com.dji.industry.pilot.homepage.dpad.DpadAppListPresenter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DpadAppListModule_ProvideDpadAppListPresenterFactory implements Factory {
    private final Provider csI;
    private final DpadAppListModule eGw;

    public DpadAppListModule_ProvideDpadAppListPresenterFactory(DpadAppListModule dpadAppListModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DpadAppListModule dpadAppListModule0, DpadAppListPresenter dpadAppListPresenter0) {
        return (Presenter)Preconditions.checkNotNull(dpadAppListModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dpadAppListPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static DpadAppListModule_ProvideDpadAppListPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DpadAppListModule dpadAppListModule0, Provider provider0) {
    }

    public Presenter aSK() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.aSK();
    }
}

