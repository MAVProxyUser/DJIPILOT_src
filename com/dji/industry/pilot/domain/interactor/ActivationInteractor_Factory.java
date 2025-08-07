package com.dji.industry.pilot.domain.interactor;

import com.dji.industry.pilot.domain.repository.ActivationRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class ActivationInteractor_Factory implements Factory {
    private final Provider dkd;

    public ActivationInteractor_Factory(Provider provider0) {
    }

    public static ActivationInteractor_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new ActivationInteractor_Factory(provider0);
    }

    public static ActivationInteractor Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivationRepository activationRepository0) {
        return new ActivationInteractor(activationRepository0);
    }

    public ActivationInteractor aog() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

