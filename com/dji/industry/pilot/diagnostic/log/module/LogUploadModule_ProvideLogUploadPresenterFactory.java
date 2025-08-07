package com.dji.industry.pilot.diagnostic.log.module;

import com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.presenter.LogUploadPresenter;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LogUploadModule_ProvideLogUploadPresenterFactory implements Factory {
    private final Provider csI;
    private final LogUploadModule diE;

    public LogUploadModule_ProvideLogUploadPresenterFactory(LogUploadModule logUploadModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadModule logUploadModule0, LogUploadPresenter logUploadPresenter0) {
    }

    public static LogUploadModule_ProvideLogUploadPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadModule logUploadModule0, Provider provider0) {
    }

    public Presenter anh() {
        LogUploadPresenter logUploadPresenter0 = (LogUploadPresenter)this.csI.get();
        return LogUploadModule_ProvideLogUploadPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.diE, logUploadPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

