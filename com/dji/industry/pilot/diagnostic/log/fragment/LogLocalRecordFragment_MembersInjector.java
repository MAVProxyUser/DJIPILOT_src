package com.dji.industry.pilot.diagnostic.log.fragment;

import com.dji.industry.pilot.common.AppFragment_MembersInjector;
import com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract.Presenter;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LogLocalRecordFragment_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csz;

    public LogLocalRecordFragment_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LogLocalRecordFragment)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordFragment logLocalRecordFragment0) {
        AppFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logLocalRecordFragment0, ((RemoteControllerInteractor)this.csw.get()));
        LogLocalRecordFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logLocalRecordFragment0, ((Presenter)this.csz.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new LogLocalRecordFragment_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordFragment logLocalRecordFragment0, Presenter logLocalRecordContract$Presenter0) {
    }
}

