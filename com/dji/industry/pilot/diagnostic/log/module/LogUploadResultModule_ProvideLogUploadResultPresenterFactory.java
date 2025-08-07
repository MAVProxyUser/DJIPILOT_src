package com.dji.industry.pilot.diagnostic.log.module;

import com.dji.industry.pilot.diagnostic.log.contract.LogUploadResultContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.presenter.LogUploadResultPresenter;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LogUploadResultModule_ProvideLogUploadResultPresenterFactory implements Factory {
    private final Provider csI;
    private final LogUploadResultModule diG;

    public LogUploadResultModule_ProvideLogUploadResultPresenterFactory(LogUploadResultModule logUploadResultModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultModule logUploadResultModule0, LogUploadResultPresenter logUploadResultPresenter0) {
    }

    public static LogUploadResultModule_ProvideLogUploadResultPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultModule logUploadResultModule0, Provider provider0) {
    }

    public Presenter ank() {
        LogUploadResultPresenter logUploadResultPresenter0 = (LogUploadResultPresenter)this.csI.get();
        return LogUploadResultModule_ProvideLogUploadResultPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.diG, logUploadResultPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.ank();
    }
}

