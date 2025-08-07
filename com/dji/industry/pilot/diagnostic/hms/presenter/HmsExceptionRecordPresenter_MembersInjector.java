package com.dji.industry.pilot.diagnostic.hms.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract.View;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HmsExceptionRecordPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider dcF;

    public HmsExceptionRecordPresenter_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new HmsExceptionRecordPresenter_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0, DiagnosticRepository diagnosticRepository0) {
        hmsExceptionRecordPresenter0.dct = diagnosticRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordPresenter hmsExceptionRecordPresenter0, View hmsExceptionRecordContract$View0) {
    }
}

