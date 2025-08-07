package com.dji.industry.pilot.flightbase.setting.payload;

import android.content.Context;
import com.dji.industry.pilot.data.repository.impl.PayloadDataRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class PayloadPresenter_Factory implements Factory {
    private final Provider contextProvider;
    private final Provider dsW;
    private final Provider egZ;

    public PayloadPresenter_Factory(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static PayloadPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static PayloadPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, View payloadContract$View0) {
        return new PayloadPresenter(context0, payloadContract$View0);
    }

    public PayloadPresenter aIJ() {
        PayloadPresenter payloadPresenter0 = PayloadPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Context)this.contextProvider.get()), ((View)this.dsW.get()));
        PayloadPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(payloadPresenter0, ((PayloadDataRepository)this.egZ.get()));
        return payloadPresenter0;
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

