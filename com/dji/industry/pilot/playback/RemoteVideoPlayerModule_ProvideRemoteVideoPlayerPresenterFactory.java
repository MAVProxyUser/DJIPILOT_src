package com.dji.industry.pilot.playback;

import dagger.internal.Factory;
import javax.inject.Provider;

public final class RemoteVideoPlayerModule_ProvideRemoteVideoPlayerPresenterFactory implements Factory {
    private final Provider csI;
    private final RemoteVideoPlayerModule gcZ;

    public RemoteVideoPlayerModule_ProvideRemoteVideoPlayerPresenterFactory(RemoteVideoPlayerModule remoteVideoPlayerModule0, Provider provider0) {
        this.gcZ = remoteVideoPlayerModule0;
        this.csI = provider0;
    }

    public static Presenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerModule remoteVideoPlayerModule0, RemoteVideoPlayerPresenter remoteVideoPlayerPresenter0) {
    }

    public static RemoteVideoPlayerModule_ProvideRemoteVideoPlayerPresenterFactory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerModule remoteVideoPlayerModule0, Provider provider0) {
        return new RemoteVideoPlayerModule_ProvideRemoteVideoPlayerPresenterFactory(remoteVideoPlayerModule0, provider0);
    }

    public Presenter bzb() {
        RemoteVideoPlayerPresenter remoteVideoPlayerPresenter0 = (RemoteVideoPlayerPresenter)this.csI.get();
        return RemoteVideoPlayerModule_ProvideRemoteVideoPlayerPresenterFactory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.gcZ, remoteVideoPlayerPresenter0);
    }

    @Override  // javax.inject.Provider
    public Object get() {
    }
}

