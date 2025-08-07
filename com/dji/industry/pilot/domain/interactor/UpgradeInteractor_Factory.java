package com.dji.industry.pilot.domain.interactor;

import com.dji.industry.pilot.domain.repository.UpgradeRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class UpgradeInteractor_Factory implements Factory {
    private final Provider dkd;

    public UpgradeInteractor_Factory(Provider provider0) {
        this.dkd = provider0;
    }

    public static UpgradeInteractor_Factory Wwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static UpgradeInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeRepository upgradeRepository0) {
        return new UpgradeInteractor(upgradeRepository0);
    }

    public UpgradeInteractor aoQ() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

