package com.dji.industry.pilot.diagnostic.hms.component;

import com.dji.industry.pilot.data.repository.FirmwareUpgradeRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.diagnostic.hms.activity.HmsHomeActivity;
import com.dji.industry.pilot.diagnostic.hms.module.HmsHomeModule;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import com.dji.industry.pilot.upgrade2.batterybox.BatteryBoxVersionHelper;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerHmsHomeComponent implements HmsHomeComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private HmsHomeModule ddD;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.hms.component.DaggerHmsHomeComponent.1 daggerHmsHomeComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomeModule hmsHomeModule0) {
        }

        public HmsHomeComponent ala() {
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ddD, HmsHomeModule.class);
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dav, ActivityModule.class);
            Preconditions.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csZ, AppComponent.class);
            return new DaggerHmsHomeComponent(this.ddD, this.dav, this.csZ, null);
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

    static class com_dji_industry_pilot_injection_components_AppComponent_batteryBoxVersionHelper implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_batteryBoxVersionHelper(AppComponent appComponent0) {
        }

        public BatteryBoxVersionHelper alb() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_firmwareUpgradeRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_firmwareUpgradeRepository(AppComponent appComponent0) {
        }

        public FirmwareUpgradeRepository alc() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository(AppComponent appComponent0) {
        }

        public KeyManagerDataRepository ald() {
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
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.aki();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_upgradeSelfRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_upgradeSelfRepository(AppComponent appComponent0) {
        }

        public UpgradeSelfRepository ale() {
            return (UpgradeSelfRepository)Preconditions.checkNotNull(this.csZ.aUG(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private final AppComponent csZ;
    private Provider ctd;
    private Provider dam;
    private Provider dan;
    private Provider dap;
    private Provider ddA;
    private Provider ddB;
    private Provider ddC;
    private Provider ddu;
    private Provider ddv;
    private Provider ddw;
    private Provider ddx;
    private Provider ddy;
    private Provider ddz;

    private DaggerHmsHomeComponent(HmsHomeModule hmsHomeModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    DaggerHmsHomeComponent(HmsHomeModule hmsHomeModule0, ActivityModule activityModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.hms.component.DaggerHmsHomeComponent.1 daggerHmsHomeComponent$10) {
    }

    private HmsHomeActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomeActivity hmsHomeActivity0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.hms.component.HmsHomeComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomeActivity hmsHomeActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomeModule hmsHomeModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    public static Builder akZ() {
    }

    class com.dji.industry.pilot.diagnostic.hms.component.DaggerHmsHomeComponent.1 {
    }

}

