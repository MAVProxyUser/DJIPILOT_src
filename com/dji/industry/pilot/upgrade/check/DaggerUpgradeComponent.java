package com.dji.industry.pilot.upgrade.check;

import android.content.Context;
import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerUpgradeComponent implements UpgradeComponent {
    public static final class Builder {
        private AppComponent csZ;
        private UpgradeModule grZ;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.upgrade.check.DaggerUpgradeComponent.1 daggerUpgradeComponent$10) {
        }

        public Builder Illlllllllllll(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeModule upgradeModule0) {
            this.grZ = (UpgradeModule)Preconditions.checkNotNull(upgradeModule0);
            return this;
        }

        public UpgradeComponent bFt() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(AppComponent appComponent0) {
        }

        public AircraftRepository UB() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_context implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_context(AppComponent appComponent0) {
        }

        public Context arB() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public FlightControllerRepository UD() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public RemoteControllerRepository aki() {
            return (RemoteControllerRepository)Preconditions.checkNotNull(this.csZ.aUQ(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private Provider contextProvider;
    private final AppComponent csZ;
    private Provider ctd;
    private Provider cte;
    private Provider ctf;
    private Provider dam;
    private Provider grW;
    private Provider grX;
    private Provider grY;

    private DaggerUpgradeComponent(UpgradeModule upgradeModule0, AppComponent appComponent0) {
        this.csZ = appComponent0;
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeModule0, appComponent0);
    }

    DaggerUpgradeComponent(UpgradeModule upgradeModule0, AppComponent appComponent0, com.dji.industry.pilot.upgrade.check.DaggerUpgradeComponent.1 daggerUpgradeComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private AircraftInteractor Uy() {
    }

    private UpgradeActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeActivity upgradeActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeActivity0, this.Ux());
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeActivity0, this.Uy());
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        UpgradeActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(upgradeActivity0, ((Presenter)this.grY.get()));
        return upgradeActivity0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeModule upgradeModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.check.UpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeActivity upgradeActivity0) {
    }

    public static Builder bFs() {
    }

    class com.dji.industry.pilot.upgrade.check.DaggerUpgradeComponent.1 {
    }

}

