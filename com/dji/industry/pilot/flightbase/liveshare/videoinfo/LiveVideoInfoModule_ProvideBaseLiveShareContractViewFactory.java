package com.dji.industry.pilot.flightbase.liveshare.videoinfo;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

public final class LiveVideoInfoModule_ProvideBaseLiveShareContractViewFactory implements Factory {
    private final LiveVideoInfoModule dCC;

    public LiveVideoInfoModule_ProvideBaseLiveShareContractViewFactory(LiveVideoInfoModule liveVideoInfoModule0) {
    }

    public static View Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoInfoModule liveVideoInfoModule0) {
        return (View)Preconditions.checkNotNull(liveVideoInfoModule0.avs(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static LiveVideoInfoModule_ProvideBaseLiveShareContractViewFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LiveVideoInfoModule liveVideoInfoModule0) {
        return new LiveVideoInfoModule_ProvideBaseLiveShareContractViewFactory(liveVideoInfoModule0);
    }

    public View avu() {
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

