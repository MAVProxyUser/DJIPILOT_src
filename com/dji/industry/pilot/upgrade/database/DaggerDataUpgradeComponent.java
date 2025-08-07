package com.dji.industry.pilot.upgrade.database;

import android.content.Context;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.upgrade.database.manager.DatabaseUpgradeManager;
import com.dji.industry.pilot.upgrade2.autotest.manager.FirmwareAutoTestManager;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerDataUpgradeComponent implements DataUpgradeComponent {
    public static final class Builder {
        private AppComponent csZ;
        private DataUpgradeModule guf;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.upgrade.database.DaggerDataUpgradeComponent.1 daggerDataUpgradeComponent$10) {
        }

        public Builder Illllllllllll(AppComponent appComponent0) {
            this.csZ = (AppComponent)Preconditions.checkNotNull(appComponent0);
            return this;
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradeModule dataUpgradeModule0) {
        }

        public DataUpgradeComponent bHp() {
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.guf, DataUpgradeModule.class);
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csZ, AppComponent.class);
            return new DaggerDataUpgradeComponent(this.guf, this.csZ, null);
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
            return (Context)Preconditions.checkNotNull(this.csZ.aUD(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_databaseUpgradeManager implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_databaseUpgradeManager(AppComponent appComponent0) {
        }

        public DatabaseUpgradeManager aRs() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_firmwareAutoTestManager implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_firmwareAutoTestManager(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public FirmwareAutoTestManager aWH() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private Provider contextProvider;
    private final AppComponent csZ;
    private Provider ctd;
    private Provider eEH;
    private Provider gud;
    private Provider gue;

    private DaggerDataUpgradeComponent(DataUpgradeModule dataUpgradeModule0, AppComponent appComponent0) {
    }

    DaggerDataUpgradeComponent(DataUpgradeModule dataUpgradeModule0, AppComponent appComponent0, com.dji.industry.pilot.upgrade.database.DaggerDataUpgradeComponent.1 daggerDataUpgradeComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private AircraftInteractor Uy() {
    }

    private DataUpgradeActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradeActivity dataUpgradeActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradeModule dataUpgradeModule0, AppComponent appComponent0) {
        this.contextProvider = new com_dji_industry_pilot_injection_components_AppComponent_context(appComponent0);
        this.eEH = new com_dji_industry_pilot_injection_components_AppComponent_databaseUpgradeManager(appComponent0);
        this.ctd = new com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(appComponent0);
        this.gud = new com_dji_industry_pilot_injection_components_AppComponent_firmwareAutoTestManager(appComponent0);
        this.gue = DoubleCheck.Wwwwwwwwwwwwww(DataUpgradeModule_ProvideDataUpgradePresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dataUpgradeModule0, this.contextProvider, this.eEH, this.ctd, this.gud));
    }

    @Override  // com.dji.industry.pilot.upgrade.database.DataUpgradeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DataUpgradeActivity dataUpgradeActivity0) {
    }

    public static Builder bHo() {
    }

    class com.dji.industry.pilot.upgrade.database.DaggerDataUpgradeComponent.1 {
    }

}

