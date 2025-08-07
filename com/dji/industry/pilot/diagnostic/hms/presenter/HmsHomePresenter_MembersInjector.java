package com.dji.industry.pilot.diagnostic.hms.presenter;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.UpgradeSelfRepository;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsHomeContract.View;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.upgrade2.controller.UpgradeCheckStateController;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HmsHomePresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider deA;
    private final Provider deB;
    private final Provider deC;
    private final Provider deD;

    public HmsHomePresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((HmsHomePresenter)object0));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomePresenter hmsHomePresenter0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomePresenter hmsHomePresenter0, KeyManagerDataRepository keyManagerDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomePresenter hmsHomePresenter0, UpgradeSelfRepository upgradeSelfRepository0) {
        hmsHomePresenter0.dey = upgradeSelfRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomePresenter hmsHomePresenter0, View hmsHomeContract$View0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomePresenter hmsHomePresenter0, AircraftRepository aircraftRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsHomePresenter hmsHomePresenter0, UpgradeCheckStateController upgradeCheckStateController0) {
    }
}

