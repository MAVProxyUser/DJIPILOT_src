package com.dji.industry.pilot.homepage.setting.about.fragment;

import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.domain.repository.UpgradeRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerAboutComponent implements AboutComponent {
    public static final class Builder {
        private AppComponent csZ;
        private AboutModule eLk;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.homepage.setting.about.fragment.DaggerAboutComponent.1 daggerAboutComponent$10) {
        }

        public Builder Kkkkkkk(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AboutModule aboutModule0) {
        }

        public AboutComponent aUf() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_upgradeRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_upgradeRepository(AppComponent appComponent0) {
        }

        public UpgradeRepository arH() {
            return (UpgradeRepository)Preconditions.checkNotNull(this.csZ.aUF(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_userRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_userRepository(AppComponent appComponent0) {
        }

        public UserRepository UE() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private final AppComponent csZ;
    private Provider ctc;
    private Provider dpS;
    private Provider eLg;
    private Provider eLh;
    private Provider eLi;
    private Provider eLj;

    private DaggerAboutComponent(AboutModule aboutModule0, AppComponent appComponent0) {
    }

    DaggerAboutComponent(AboutModule aboutModule0, AppComponent appComponent0, com.dji.industry.pilot.homepage.setting.about.fragment.DaggerAboutComponent.1 daggerAboutComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
        return new RemoteControllerInteractor(((RemoteControllerRepository)Preconditions.checkNotNull(this.csZ.aUQ(), "Cannot return null from a non-@Nullable component method")));
    }

    private AboutFragment Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AboutFragment aboutFragment0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AboutModule aboutModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.homepage.setting.about.fragment.AboutComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AboutFragment aboutFragment0) {
    }

    public static Builder aUe() {
    }

    class com.dji.industry.pilot.homepage.setting.about.fragment.DaggerAboutComponent.1 {
    }

}

