package com.dji.industry.pilot.diagnostic.log.fragment;

import com.dji.industry.pilot.common.AppFragment_MembersInjector;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadedRecordContract.Presenter;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LogUploadedRecordFragment_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csz;

    public LogUploadedRecordFragment_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordFragment logUploadedRecordFragment0) {
        AppFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadedRecordFragment0, ((RemoteControllerInteractor)this.csw.get()));
        LogUploadedRecordFragment_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadedRecordFragment0, ((Presenter)this.csz.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadedRecordFragment logUploadedRecordFragment0, Presenter logUploadedRecordContract$Presenter0) {
    }
}

