package com.dji.industry.pilot.manualflight.livevideo.widgets.payload;

import com.dji.industry.pandora.media.MediaFetcher;
import com.dji.industry.pilot.data.repository.PayloadRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class PayloadActionBar_MembersInjector implements MembersInjector {
    private final Provider dEe;
    private final Provider fmk;

    public PayloadActionBar_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadActionBar payloadActionBar0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadActionBar payloadActionBar0, MediaFetcher mediaFetcher0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PayloadActionBar payloadActionBar0, PayloadRepository payloadRepository0) {
        payloadActionBar0.dDW = payloadRepository0;
    }
}

