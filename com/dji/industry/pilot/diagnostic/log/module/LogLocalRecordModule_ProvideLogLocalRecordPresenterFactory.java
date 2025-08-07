package com.dji.industry.pilot.diagnostic.log.module;

import com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.presenter.LogLocalRecordPresenter;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LogLocalRecordModule_ProvideLogLocalRecordPresenterFactory implements Factory {
    private final Provider csI;
    private final LogLocalRecordModule diy;

    public LogLocalRecordModule_ProvideLogLocalRecordPresenterFactory(LogLocalRecordModule logLocalRecordModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordModule logLocalRecordModule0, LogLocalRecordPresenter logLocalRecordPresenter0) {
    }

    public static LogLocalRecordModule_ProvideLogLocalRecordPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordModule logLocalRecordModule0, Provider provider0) {
    }

    public Presenter amY() {
        LogLocalRecordPresenter logLocalRecordPresenter0 = (LogLocalRecordPresenter)this.csI.get();
        return LogLocalRecordModule_ProvideLogLocalRecordPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.diy, logLocalRecordPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

