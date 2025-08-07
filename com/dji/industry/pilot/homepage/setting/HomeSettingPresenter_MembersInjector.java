package com.dji.industry.pilot.homepage.setting;

import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HomeSettingPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csV;
    private final Provider eKI;

    public HomeSettingPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingPresenter homeSettingPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingPresenter homeSettingPresenter0, FlightControllerInteractor flightControllerInteractor0) {
        homeSettingPresenter0.eKG = flightControllerInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingPresenter homeSettingPresenter0, UserRepository userRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HomeSettingPresenter homeSettingPresenter0, View homeSettingContract$View0) {
        homeSettingPresenter0.eKH = homeSettingContract$View0;
    }
}

