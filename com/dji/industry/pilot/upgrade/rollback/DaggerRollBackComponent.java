package com.dji.industry.pilot.upgrade.rollback;

import android.content.Context;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.injection.components.AppComponent;
import javax.inject.Provider;

public final class DaggerRollBackComponent implements RollBackComponent {
    public static final class Builder {
        private AppComponent csZ;
        private RollBackModule gvt;

        private Builder() {
        }

        Builder(com.dji.industry.pilot.upgrade.rollback.DaggerRollBackComponent.1 daggerRollBackComponent$10) {
        }

        public Builder Illlllllllll(AppComponent appComponent0) {
        }

        public Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackModule rollBackModule0) {
        }

        public RollBackComponent bHW() {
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

    private Provider contextProvider;
    private final AppComponent csZ;
    private Provider gvq;
    private Provider gvr;
    private Provider gvs;

    private DaggerRollBackComponent(RollBackModule rollBackModule0, AppComponent appComponent0) {
    }

    DaggerRollBackComponent(RollBackModule rollBackModule0, AppComponent appComponent0, com.dji.industry.pilot.upgrade.rollback.DaggerRollBackComponent.1 daggerRollBackComponent$10) {
    }

    private RemoteControllerInteractor Ux() {
    }

    private AircraftInteractor Uy() {
    }

    private RollBackActivity Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackActivity rollBackActivity0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackModule rollBackModule0, AppComponent appComponent0) {
    }

    @Override  // com.dji.industry.pilot.upgrade.rollback.RollBackComponent
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RollBackActivity rollBackActivity0) {
    }

    public static Builder bHV() {
    }

    class com.dji.industry.pilot.upgrade.rollback.DaggerRollBackComponent.1 {
    }

}

