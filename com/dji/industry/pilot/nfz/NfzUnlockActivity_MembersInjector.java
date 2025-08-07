package com.dji.industry.pilot.nfz;

import dagger.MembersInjector;
import javax.inject.Provider;

public final class NfzUnlockActivity_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csx;
    private final Provider csy;
    private final Provider csz;

    public NfzUnlockActivity_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
        return new NfzUnlockActivity_MembersInjector(provider0, provider1, provider2, provider3);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NfzUnlockActivity nfzUnlockActivity0, Presenter nfzContract$Presenter0) {
        nfzUnlockActivity0.fZF = nfzContract$Presenter0;
    }
}

