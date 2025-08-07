package com.dji.industry.pilot.homepage.setting.clearcache;

import com.dji.industry.pilot.data.repository.ClearCacheRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ClearCachePresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider eLC;

    public ClearCachePresenter_MembersInjector(Provider provider0, Provider provider1) {
        this.csT = provider0;
        this.eLC = provider1;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCachePresenter clearCachePresenter0) {
        ClearCachePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(clearCachePresenter0, this.csT.get());
        ClearCachePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(clearCachePresenter0, ((ClearCacheRepository)this.eLC.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCachePresenter clearCachePresenter0, ClearCacheRepository clearCacheRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCachePresenter clearCachePresenter0, Object object0) {
    }
}

