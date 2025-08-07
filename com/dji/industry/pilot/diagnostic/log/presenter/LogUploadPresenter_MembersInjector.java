package com.dji.industry.pilot.diagnostic.log.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract.View;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LogUploadPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider dbk;
    private final Provider diN;

    public LogUploadPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LogUploadPresenter)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadPresenter logUploadPresenter0) {
        LogUploadPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadPresenter0, ((View)this.csT.get()));
        LogUploadPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadPresenter0, ((DiagnosticRepository)this.dbk.get()));
        LogUploadPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadPresenter0, ((UserRepository)this.diN.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new LogUploadPresenter_MembersInjector(provider0, provider1, provider2);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadPresenter logUploadPresenter0, DiagnosticRepository diagnosticRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadPresenter logUploadPresenter0, View logUploadContract$View0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadPresenter logUploadPresenter0, UserRepository userRepository0) {
    }
}

