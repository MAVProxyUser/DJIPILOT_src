package com.dji.industry.pilot.homepage.setting.clearcache;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class ClearCacheModule_ProvideClearCachePresenterFactory implements Factory {
    private final Provider csI;
    private final ClearCacheModule eLx;

    public ClearCacheModule_ProvideClearCachePresenterFactory(ClearCacheModule clearCacheModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheModule clearCacheModule0, ClearCachePresenter clearCachePresenter0) {
        return (Presenter)Preconditions.checkNotNull(clearCacheModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(clearCachePresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static ClearCacheModule_ProvideClearCachePresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheModule clearCacheModule0, Provider provider0) {
    }

    public Presenter aUi() {
        ClearCachePresenter clearCachePresenter0 = (ClearCachePresenter)this.csI.get();
        return ClearCacheModule_ProvideClearCachePresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eLx, clearCachePresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

