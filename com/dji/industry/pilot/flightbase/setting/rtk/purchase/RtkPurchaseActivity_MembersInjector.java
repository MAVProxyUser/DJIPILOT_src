package com.dji.industry.pilot.flightbase.setting.rtk.purchase;

import com.dji.industry.pilot.common.AppActivity_MembersInjector;
import com.dji.industry.pilot.data.repository.DataLockerRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class RtkPurchaseActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;

    public RtkPurchaseActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((RtkPurchaseActivity)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPurchaseActivity rtkPurchaseActivity0) {
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkPurchaseActivity0, ((RemoteControllerInteractor)this.csw.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkPurchaseActivity0, ((AircraftInteractor)this.csx.get()));
        AppActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkPurchaseActivity0, ((DataLockerRepository)this.csy.get()));
        RtkPurchaseActivity_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkPurchaseActivity0, ((Presenter)this.csz.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkPurchaseActivity rtkPurchaseActivity0, Presenter rtkPurchaseContract$Presenter0) {
    }
}

