package com.dji.industry.pilot.flightbase.setting.rtk.purchase;

import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.RtkRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.injection.components.AppComponent;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class DaggerRtkPurchaseComponent implements RtkPurchaseComponent {
    public static final class Builder {
        private AppComponent csZ;
        private RtkPurchaseModule ewy;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.flightbase.setting.rtk.purchase.DaggerRtkPurchaseComponent.1 daggerRtkPurchaseComponent$10) {
        }

        public Builder Kkkkkkkkkkkkkkkkkk(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPurchaseModule rtkPurchaseModule0) {
            this.ewy = (RtkPurchaseModule)Preconditions.checkNotNull(rtkPurchaseModule0);
            return this;
        }

        public RtkPurchaseComponent aNU() {
        }
    }

    static class com_dji_industry_pilot_injection_components_AppComponent_RtkRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_RtkRepository(AppComponent appComponent0) {
        }

        public RtkRepository aNV() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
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

    static class com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository implements Provider {
        private final AppComponent csZ;

        com_dji_industry_pilot_injection_components_AppComponent_keyManagerRepository(AppComponent appComponent0) {
            this.csZ = appComponent0;
        }

        public KeyManagerDataRepository ald() {
        }

        @Override  // javax.inject.Provider
        public Object get() {
        }
    }

    private final AppComponent csZ;
    private Provider cta;
    private Provider ctd;
    private Provider cte;
    private Provider ctk;
    private Provider ddv;
    private Provider eww;
    private Provider ewx;

    private DaggerRtkPurchaseComponent(RtkPurchaseModule rtkPurchaseModule0, AppComponent appComponent0) {
    }

    DaggerRtkPurchaseComponent(RtkPurchaseModule rtkPurchaseModule0, AppComponent appComponent0, com.dji.industry.pilot.flightbase.setting.rtk.purchase.DaggerRtkPurchaseComponent.1 daggerRtkPurchaseComponent$10) {
        this(rtkPurchaseModule0, appComponent0);
    }

    private RemoteControllerInteractor Ux() {
    }

    private AircraftInteractor Uy() {
        return new AircraftInteractor(((AircraftRepository)Preconditions.checkNotNull(this.csZ.aUL(), "Cannot return null from a non-@Nullable component method")));
    }

    private RtkPurchaseActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPurchaseActivity rtkPurchaseActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkPurchaseActivity0, this.Ux());
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkPurchaseActivity0, this.Uy());
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkPurchaseActivity0, ((DataLockerRepository)Preconditions.checkNotNull(this.csZ.aVe(), "Cannot return null from a non-@Nullable component method")));
        RtkPurchaseActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkPurchaseActivity0, ((Presenter)this.ctk.get()));
        return rtkPurchaseActivity0;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPurchaseModule rtkPurchaseModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPurchaseActivity rtkPurchaseActivity0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkPurchaseActivity0);
    }

    public static Builder aNT() {
    }

    class com.dji.industry.pilot.flightbase.setting.rtk.purchase.DaggerRtkPurchaseComponent.1 {
    }

}

