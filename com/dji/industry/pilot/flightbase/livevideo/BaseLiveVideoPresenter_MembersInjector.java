package com.dji.industry.pilot.flightbase.livevideo;

import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class BaseLiveVideoPresenter_MembersInjector implements MembersInjector {
    private final Provider dEc;
    private final Provider dEd;
    private final Provider dEe;

    public BaseLiveVideoPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((BaseLiveVideoPresenter)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0) {
        BaseLiveVideoPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseLiveVideoPresenter0, ((GimbalInteractor)this.dEc.get()));
        BaseLiveVideoPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseLiveVideoPresenter0, ((AirLinkInteractor)this.dEd.get()));
        BaseLiveVideoPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(baseLiveVideoPresenter0, ((PayloadRepository)this.dEe.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0, PayloadRepository payloadRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0, AirLinkInteractor airLinkInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BaseLiveVideoPresenter baseLiveVideoPresenter0, GimbalInteractor gimbalInteractor0) {
    }
}

