package com.dji.industry.pilot.active;

import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.repository.BindingRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class ActivePresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csU;
    private final Provider csV;
    private final Provider csW;
    private final Provider csX;
    private final Provider csY;
    private final Provider csx;

    public ActivePresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivePresenter activePresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
        return new ActivePresenter_MembersInjector(provider0, provider1, provider2, provider3, provider4, provider5, provider6);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivePresenter activePresenter0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivePresenter activePresenter0, View activeContract$View0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivePresenter activePresenter0, ActivationInteractor activationInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivePresenter activePresenter0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivePresenter activePresenter0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivePresenter activePresenter0, BindingRepository bindingRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivePresenter activePresenter0, UserRepository userRepository0) {
    }
}

