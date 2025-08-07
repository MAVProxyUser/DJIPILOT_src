package com.dji.industry.pilot.diagnostic.hms.activity;

import com.dji.industry.pilot.diagnostic.hms.contract.HmsExceptionRecordContract.Presenter;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HmsExceptionRecordActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;

    public HmsExceptionRecordActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        return new HmsExceptionRecordActivity_MembersInjector(provider0, provider1, provider2, provider3);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordActivity hmsExceptionRecordActivity0, Presenter hmsExceptionRecordContract$Presenter0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsExceptionRecordActivity hmsExceptionRecordActivity0) {
    }
}

