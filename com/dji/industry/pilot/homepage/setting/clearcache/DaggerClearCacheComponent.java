package com.dji.industry.pilot.homepage.setting.clearcache;

import com.dji.industry.pilot.data.repository.ClearCacheRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;

final class DaggerClearCacheComponent implements ClearCacheComponent {
    static final class Builder {
        private AppComponent csZ;
        private ClearCacheModule eLT;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.homepage.setting.clearcache.DaggerClearCacheComponent.1 daggerClearCacheComponent$10) {
        }

        public Builder Kkkkkk(AppComponent appComponent0) {
            this.csZ = (AppComponent)Preconditions.checkNotNull(appComponent0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheModule clearCacheModule0) {
        }

        public ClearCacheComponent aUu() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_clearCacheRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_clearCacheRepository(AppComponent appComponent0) {
        }

        public ClearCacheRepository aUv() {
            return (ClearCacheRepository)Preconditions.checkNotNull(this.csZ.aVs(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private Provider eLP;
    private Provider eLQ;
    private Provider eLR;
    private Provider eLS;

    private DaggerClearCacheComponent(ClearCacheModule clearCacheModule0, AppComponent appComponent0) {
    }

    DaggerClearCacheComponent(ClearCacheModule clearCacheModule0, AppComponent appComponent0, com.dji.industry.pilot.homepage.setting.clearcache.DaggerClearCacheComponent.1 daggerClearCacheComponent$10) {
    }

    private ClearCacheFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheFragment clearCacheFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheModule clearCacheModule0, AppComponent appComponent0) {
        this.eLP = DoubleCheck.Wwwwwwwwwwwwww(ClearCacheModule_ProvideClearCacheViewFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(clearCacheModule0));
        this.eLQ = new com_dji_industry_pilot_injection_components_AppComponent_clearCacheRepository(appComponent0);
        this.eLR = ClearCachePresenter_Factory.Wwwwwwwwwwwwwwwwwwww(this.eLP, this.eLQ);
        this.eLS = DoubleCheck.Wwwwwwwwwwwwww(ClearCacheModule_ProvideClearCachePresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(clearCacheModule0, this.eLR));
    }

    @Override  // com.dji.industry.pilot.homepage.setting.clearcache.ClearCacheComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ClearCacheFragment clearCacheFragment0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(clearCacheFragment0);
    }

    public static Builder aUt() {
    }

    class com.dji.industry.pilot.homepage.setting.clearcache.DaggerClearCacheComponent.1 {
    }

}

