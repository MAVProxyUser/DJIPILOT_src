package com.dji.industry.pilot.diagnostic.log.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract.View;
import com.dji.industry.pilot.domain.repository.UserRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LogLocalRecordPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider dbk;
    private final Provider diN;

    public LogLocalRecordPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LogLocalRecordPresenter)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter logLocalRecordPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
        return new LogLocalRecordPresenter_MembersInjector(provider0, provider1, provider2);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter logLocalRecordPresenter0, DiagnosticRepository diagnosticRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter logLocalRecordPresenter0, View logLocalRecordContract$View0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter logLocalRecordPresenter0, UserRepository userRepository0) {
    }
}

