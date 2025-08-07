package com.dji.industry.pilot.manualflight.livevideo;

import com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoContract.Presenter;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class LiveVideoModule_ProvideBaseLiveVideoContractPresenterFactory implements Factory {
    private final Provider csI;
    private final LiveVideoModule faq;

    public LiveVideoModule_ProvideBaseLiveVideoContractPresenterFactory(LiveVideoModule liveVideoModule0, Provider provider0) {
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoModule liveVideoModule0, LiveVideoPresenter liveVideoPresenter0) {
    }

    public static LiveVideoModule_ProvideBaseLiveVideoContractPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoModule liveVideoModule0, Provider provider0) {
    }

    public Presenter avW() {
        LiveVideoPresenter liveVideoPresenter0 = (LiveVideoPresenter)this.csI.get();
        return LiveVideoModule_ProvideBaseLiveVideoContractPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.faq, liveVideoPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

