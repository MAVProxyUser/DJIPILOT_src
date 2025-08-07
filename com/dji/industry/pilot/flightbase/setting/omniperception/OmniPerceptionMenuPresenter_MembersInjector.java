package com.dji.industry.pilot.flightbase.setting.omniperception;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class OmniPerceptionMenuPresenter_MembersInjector implements MembersInjector {
    private final Provider csx;
    private final Provider dzy;
    private final Provider edS;
    private final Provider edT;

    public OmniPerceptionMenuPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        this.dzy = provider0;
        this.edS = provider1;
        this.csx = provider2;
        this.edT = provider3;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OmniPerceptionMenuPresenter omniPerceptionMenuPresenter0) {
        OmniPerceptionMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(omniPerceptionMenuPresenter0, ((CameraInteractor)this.dzy.get()));
        OmniPerceptionMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(omniPerceptionMenuPresenter0, ((PerceptionInteractor)this.edS.get()));
        OmniPerceptionMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(omniPerceptionMenuPresenter0, ((AircraftInteractor)this.csx.get()));
        OmniPerceptionMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(omniPerceptionMenuPresenter0, ((KeyManagerDataRepository)this.edT.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OmniPerceptionMenuPresenter omniPerceptionMenuPresenter0, KeyManagerDataRepository keyManagerDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OmniPerceptionMenuPresenter omniPerceptionMenuPresenter0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OmniPerceptionMenuPresenter omniPerceptionMenuPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OmniPerceptionMenuPresenter omniPerceptionMenuPresenter0, PerceptionInteractor perceptionInteractor0) {
    }
}

