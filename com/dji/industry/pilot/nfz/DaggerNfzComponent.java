package com.dji.industry.pilot.nfz;

import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideAircraftInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideFlightControllerInteractorFactory;
import com.dji.industry.pilot.injection.modules.ActivityModule_ProvideRemoteControllerInteractorFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerNfzComponent implements NfzComponent {
    public static final class Builder {
        private AppComponent csZ;
        private ActivityModule dav;
        private NfzModule fZE;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.nfz.DaggerNfzComponent.1 daggerNfzComponent$10) {
        }

        public Builder Illlllllllllllllll(AppComponent appComponent0) {
        }

        public Builder Illllllllllllllllllllllllll(ActivityModule activityModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzModule nfzModule0) {
            this.fZE = (NfzModule)Preconditions.checkNotNull(nfzModule0);
            return this;
        }

        public NfzComponent bwY() {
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

    static class com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository(AppComponent appComponent0) {
        }

        public FlightControllerRepository UD() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.UD();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_flyZoneRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_flyZoneRepository(AppComponent appComponent0) {
        }

        public FlyZoneRepository aBN() {
            return (FlyZoneRepository)Preconditions.checkNotNull(this.csZ.aUY(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.aBN();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository(AppComponent appComponent0) {
        }

        public RemoteControllerRepository aki() {
            return (RemoteControllerRepository)Preconditions.checkNotNull(this.csZ.aUQ(), "Cannot return null from a non-@Nullable component method");
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private final AppComponent csZ;
    private Provider ctd;
    private Provider ctf;
    private Provider dQR;
    private Provider dam;
    private Provider dan;
    private Provider dap;
    private Provider dte;
    private Provider eEJ;
    private Provider fZD;

    private DaggerNfzComponent(NfzModule nfzModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    DaggerNfzComponent(NfzModule nfzModule0, ActivityModule activityModule0, AppComponent appComponent0, com.dji.industry.pilot.nfz.DaggerNfzComponent.1 daggerNfzComponent$10) {
    }

    private NfzImportLicenseActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzImportLicenseActivity nfzImportLicenseActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nfzImportLicenseActivity0, ((RemoteControllerInteractor)this.dan.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nfzImportLicenseActivity0, ((AircraftInteractor)this.dap.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nfzImportLicenseActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        NfzImportLicenseActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nfzImportLicenseActivity0, ((Presenter)this.eEJ.get()));
        return nfzImportLicenseActivity0;
    }

    private NfzOtherLicenseActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzOtherLicenseActivity nfzOtherLicenseActivity0) {
    }

    private NfzUnlockActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0) {
    }

    private NfzUnlockDetailActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockDetailActivity nfzUnlockDetailActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzModule nfzModule0, ActivityModule activityModule0, AppComponent appComponent0) {
        this.dam = new com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository(appComponent0);
        this.dan = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideRemoteControllerInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.dam));
        this.ctd = new com_dji_industry_pilot_injection_components_AppComponent_aircraftRepository(appComponent0);
        this.dap = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideAircraftInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.ctd));
        this.dQR = new com_dji_industry_pilot_injection_components_AppComponent_flyZoneRepository(appComponent0);
        this.ctf = new com_dji_industry_pilot_injection_components_AppComponent_flightControllerRepository(appComponent0);
        this.dte = DoubleCheck.Wwwwwwwwwwwwww(ActivityModule_ProvideFlightControllerInteractorFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activityModule0, this.ctf));
        this.fZD = DoubleCheck.Wwwwwwwwwwwwww(NfzUnlockPresenter_Factory.Wwwwwwwwwwwwww(this.dQR, this.dte));
        this.eEJ = DoubleCheck.Wwwwwwwwwwwwww(NfzModule_ProvideHomePresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(nfzModule0, this.fZD));
    }

    @Override  // com.dji.industry.pilot.nfz.NfzComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzImportLicenseActivity nfzImportLicenseActivity0) {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzOtherLicenseActivity nfzOtherLicenseActivity0) {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0) {
    }

    @Override  // com.dji.industry.pilot.nfz.NfzComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockDetailActivity nfzUnlockDetailActivity0) {
    }

    public static Builder bwX() {
    }

    class com.dji.industry.pilot.nfz.DaggerNfzComponent.1 {
    }

}

