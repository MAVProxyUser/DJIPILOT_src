package com.dji.industry.pilot.diagnostic.log.module;

import com.dji.industry.pilot.diagnostic.log.contract.LogContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.presenter.LogPresenter;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LogModule_ProvideLogPresenterFactory implements Factory {
    private final Provider csI;
    private final LogModule diC;

    public LogModule_ProvideLogPresenterFactory(LogModule logModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogModule logModule0, LogPresenter logPresenter0) {
    }

    public static LogModule_ProvideLogPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogModule logModule0, Provider provider0) {
    }

    public Presenter ane() {
        LogPresenter logPresenter0 = (LogPresenter)this.csI.get();
        return LogModule_ProvideLogPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.diC, logPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

