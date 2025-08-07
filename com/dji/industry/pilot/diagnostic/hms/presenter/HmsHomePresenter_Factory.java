package com.dji.industry.pilot.diagnostic.hms.presenter;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract.View;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class HmsHomePresenter_Factory implements Factory {
    private final Provider csT;
    private final Provider deA;
    private final Provider deB;
    private final Provider deC;
    private final Provider deD;

    public HmsHomePresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
        this.csT = provider0;
        this.deA = provider1;
        this.deB = provider2;
        this.deC = provider3;
        this.deD = provider4;
    }

    public static HmsHomePresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public HmsHomePresenter alP() {
        HmsHomePresenter hmsHomePresenter0 = HmsHomePresenter_Factory.alQ();
        HmsHomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hmsHomePresenter0, ((View)this.csT.get()));
        HmsHomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hmsHomePresenter0, ((AircraftRepository)this.deA.get()));
        HmsHomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hmsHomePresenter0, ((KeyManagerDataRepository)this.deB.get()));
        HmsHomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hmsHomePresenter0, ((UpgradeCheckStateController)this.deC.get()));
        HmsHomePresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(hmsHomePresenter0, ((UpgradeSelfRepository)this.deD.get()));
        return hmsHomePresenter0;
    }

    public static HmsHomePresenter alQ() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.alP();
    }
}

