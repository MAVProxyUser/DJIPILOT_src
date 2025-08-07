package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import dagger.MembersInjector;
import javax.inject.Provider;

public final class LiveMenuFragment_MembersInjector implements MembersInjector {
    private final Provider csw;
    private final Provider csz;

    public LiveMenuFragment_MembersInjector(Provider provider0, Provider provider1) {
        this.csw = provider0;
        this.csz = provider1;
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuFragment liveMenuFragment0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new LiveMenuFragment_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveMenuFragment liveMenuFragment0, Presenter liveMenuContract$Presenter0) {
        liveMenuFragment0.dRR = liveMenuContract$Presenter0;
    }
}

