package com.dji.industry.pilot.nfz;

import com.dji.industry.pilot.data.repository.FlyZoneRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class NfzUnlockPresenter_MembersInjector implements MembersInjector {
    private final Provider csY;
    private final Provider dtI;

    public NfzUnlockPresenter_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockPresenter nfzUnlockPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new NfzUnlockPresenter_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockPresenter nfzUnlockPresenter0, FlyZoneRepository flyZoneRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockPresenter nfzUnlockPresenter0, FlightControllerInteractor flightControllerInteractor0) {
    }
}

