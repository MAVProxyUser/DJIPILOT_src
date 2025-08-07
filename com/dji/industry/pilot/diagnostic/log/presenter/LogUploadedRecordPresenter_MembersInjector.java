package com.dji.industry.pilot.diagnostic.log.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadedRecordContract.View;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LogUploadedRecordPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider dbk;

    public LogUploadedRecordPresenter_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordPresenter logUploadedRecordPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new LogUploadedRecordPresenter_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordPresenter logUploadedRecordPresenter0, DiagnosticRepository diagnosticRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordPresenter logUploadedRecordPresenter0, View logUploadedRecordContract$View0) {
        logUploadedRecordPresenter0.diH = logUploadedRecordContract$View0;
    }
}

