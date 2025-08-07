package com.dji.industry.pilot.diagnostic.faq.component;

import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.faq.activity.FaqDocumentActivity;
import com.dji.industry.pilot.diagnostic.faq.activity.FaqDocumentActivity_MembersInjector;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract.Presenter;
import com.dji.industry.pilot.diagnostic.faq.module.FaqDocModule;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import com.dji.industry.pilot.injection.modules.ActivityModule;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerFaqDocComponent implements FaqDocComponent {
    public static final class Builder {
        private AppComponent csZ;
        private FaqDocModule dau;
        private ActivityModule dav;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.diagnostic.faq.component.DaggerFaqDocComponent.1 daggerFaqDocComponent$10) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocModule faqDocModule0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivityModule activityModule0) {
        }

        public FaqDocComponent akg() {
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

    static class com_dji_industry_pilot_injection_components_AppComponent_diagnosticRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_diagnosticRepository(AppComponent appComponent0) {
        }

        public DiagnosticRepository akh() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
            return this.akh();
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_remoteControllerRepository(AppComponent appComponent0) {
        }

        public RemoteControllerRepository aki() {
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
    private Provider daq;
    private Provider dar;
    private Provider das;
    private Provider dat;

    private DaggerFaqDocComponent(FaqDocModule faqDocModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    DaggerFaqDocComponent(FaqDocModule faqDocModule0, ActivityModule activityModule0, AppComponent appComponent0, com.dji.industry.pilot.diagnostic.faq.component.DaggerFaqDocComponent.1 daggerFaqDocComponent$10) {
    }

    private FaqDocumentActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocumentActivity faqDocumentActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocumentActivity0, ((RemoteControllerInteractor)this.dan.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocumentActivity0, ((AircraftInteractor)this.dap.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocumentActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        FaqDocumentActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(faqDocumentActivity0, ((Presenter)this.dat.get()));
        return faqDocumentActivity0;
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.component.FaqDocComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocumentActivity faqDocumentActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FaqDocModule faqDocModule0, ActivityModule activityModule0, AppComponent appComponent0) {
    }

    public static Builder akf() {
    }

    class com.dji.industry.pilot.diagnostic.faq.component.DaggerFaqDocComponent.1 {
    }

}

