package com.dji.industry.pilot.flightbase.setting.payload;

import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class PayloadPresenter_MembersInjector implements MembersInjector {
    private final Provider egZ;

    public PayloadPresenter_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadPresenter payloadPresenter0) {
        PayloadPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadPresenter0, ((PayloadDataRepository)this.egZ.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadPresenter payloadPresenter0, PayloadDataRepository payloadDataRepository0) {
    }
}

