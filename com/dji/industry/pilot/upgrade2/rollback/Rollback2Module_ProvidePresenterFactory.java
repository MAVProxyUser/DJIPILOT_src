package com.dji.industry.pilot.upgrade2.rollback;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class Rollback2Module_ProvidePresenterFactory implements Factory {
    private final Provider csI;
    private final Rollback2Module gCo;

    public Rollback2Module_ProvidePresenterFactory(Rollback2Module rollback2Module0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rollback2Module rollback2Module0, Rollback2Presenter rollback2Presenter0) {
    }

    public static Rollback2Module_ProvidePresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Rollback2Module rollback2Module0, Provider provider0) {
    }

    public Presenter bMJ() {
        Rollback2Presenter rollback2Presenter0 = (Rollback2Presenter)this.csI.get();
        return Rollback2Module_ProvidePresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gCo, rollback2Presenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

