package com.dji.industry.pilot.active;

import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.repository.BindingRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActivePresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider csU;
    private final Provider csV;
    private final Provider csW;
    private final Provider csX;
    private final Provider csY;
    private final Provider csx;

    public ActivePresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    public ActivePresenter Ur() {
        ActivePresenter activePresenter0 = ActivePresenter_Factory.Us();
        ActivePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activePresenter0, ((View)this.csT.get()));
        ActivePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activePresenter0, ((BindingRepository)this.csU.get()));
        ActivePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activePresenter0, ((UserRepository)this.csV.get()));
        ActivePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activePresenter0, ((AircraftInteractor)this.csx.get()));
        ActivePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activePresenter0, ((FlightControllerInteractor)this.csW.get()));
        ActivePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activePresenter0, ((ActivationInteractor)this.csX.get()));
        ActivePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(activePresenter0, ((FlightControllerInteractor)this.csY.get()));
        return activePresenter0;
    }

    public static ActivePresenter Us() {
        return new ActivePresenter();
    }

    public static ActivePresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

