package com.dji.industry.pilot.diagnostic.log.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogContract.View;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LogPresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider csx;
    private final Provider dbk;
    private final Provider diU;

    public LogPresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static LogPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public LogPresenter any() {
        LogPresenter logPresenter0 = LogPresenter_Factory.anz();
        LogPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logPresenter0, ((View)this.csT.get()));
        LogPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logPresenter0, ((AircraftInteractor)this.csx.get()));
        LogPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logPresenter0, ((RemoteControllerInteractor)this.diU.get()));
        LogPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logPresenter0, ((DiagnosticRepository)this.dbk.get()));
        return logPresenter0;
    }

    public static LogPresenter anz() {
        return new LogPresenter();
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

