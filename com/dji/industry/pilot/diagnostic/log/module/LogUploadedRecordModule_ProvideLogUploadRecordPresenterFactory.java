package com.dji.industry.pilot.diagnostic.log.module;

import com.dji.industry.pilot.diagnostic.log.contract.LogUploadedRecordContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.presenter.LogUploadedRecordPresenter;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

public final class LogUploadedRecordModule_ProvideLogUploadRecordPresenterFactory implements Factory {
    private final Provider csI;
    private final LogUploadedRecordModule diI;

    public LogUploadedRecordModule_ProvideLogUploadRecordPresenterFactory(LogUploadedRecordModule logUploadedRecordModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordModule logUploadedRecordModule0, LogUploadedRecordPresenter logUploadedRecordPresenter0) {
        return (Presenter)Preconditions.checkNotNull(logUploadedRecordModule0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadedRecordPresenter0), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static LogUploadedRecordModule_ProvideLogUploadRecordPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordModule logUploadedRecordModule0, Provider provider0) {
        return new LogUploadedRecordModule_ProvideLogUploadRecordPresenterFactory(logUploadedRecordModule0, provider0);
    }

    public Presenter ann() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.ann();
    }
}

