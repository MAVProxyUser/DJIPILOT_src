package com.dji.industry.pilot.diagnostic.log.module;

import com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.presenter.LogManagementPresenter;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LogManagementModule_ProvideLogManagementPresenterFactory implements Factory {
    private final Provider csI;
    private final LogManagementModule diA;

    public LogManagementModule_ProvideLogManagementPresenterFactory(LogManagementModule logManagementModule0, Provider provider0) {
        this.diA = logManagementModule0;
        this.csI = provider0;
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementModule logManagementModule0, LogManagementPresenter logManagementPresenter0) {
    }

    public static LogManagementModule_ProvideLogManagementPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementModule logManagementModule0, Provider provider0) {
    }

    public Presenter anc() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.anc();
    }
}

