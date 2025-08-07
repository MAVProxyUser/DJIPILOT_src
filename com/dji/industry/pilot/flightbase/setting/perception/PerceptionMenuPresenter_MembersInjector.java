package com.dji.industry.pilot.flightbase.setting.perception;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.PerceptionInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class PerceptionMenuPresenter_MembersInjector implements MembersInjector {
    private final Provider csx;
    private final Provider dzy;
    private final Provider edS;
    private final Provider edT;

    public PerceptionMenuPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuPresenter perceptionMenuPresenter0) {
        PerceptionMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(perceptionMenuPresenter0, ((CameraInteractor)this.dzy.get()));
        PerceptionMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(perceptionMenuPresenter0, ((PerceptionInteractor)this.edS.get()));
        PerceptionMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(perceptionMenuPresenter0, ((AircraftInteractor)this.csx.get()));
        PerceptionMenuPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(perceptionMenuPresenter0, ((KeyManagerDataRepository)this.edT.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuPresenter perceptionMenuPresenter0, KeyManagerDataRepository keyManagerDataRepository0) {
        perceptionMenuPresenter0.edR = keyManagerDataRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuPresenter perceptionMenuPresenter0, AircraftInteractor aircraftInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuPresenter perceptionMenuPresenter0, CameraInteractor cameraInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PerceptionMenuPresenter perceptionMenuPresenter0, PerceptionInteractor perceptionInteractor0) {
    }
}

