package com.dji.industry.pilot.diagnostic.log.fragment;

import com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract.Presenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class LogManagementFragment_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csz;

    public LogManagementFragment_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((LogManagementFragment)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementFragment logManagementFragment0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementFragment logManagementFragment0, Presenter logManagementContract$Presenter0) {
        logManagementFragment0.dhr = logManagementContract$Presenter0;
    }
}

