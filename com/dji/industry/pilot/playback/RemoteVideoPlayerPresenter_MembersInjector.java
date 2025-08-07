package com.dji.industry.pilot.playback;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class RemoteVideoPlayerPresenter_MembersInjector implements MembersInjector {
    private final Provider dEc;
    private final Provider dEd;
    private final Provider dEe;
    private final Provider deB;
    private final Provider eUO;

    public RemoteVideoPlayerPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4) {
        return new RemoteVideoPlayerPresenter_MembersInjector(provider0, provider1, provider2, provider3, provider4);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerPresenter remoteVideoPlayerPresenter0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerPresenter remoteVideoPlayerPresenter0, KeyManagerDataRepository keyManagerDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RemoteVideoPlayerPresenter remoteVideoPlayerPresenter0, MediaRepository mediaRepository0) {
        remoteVideoPlayerPresenter0.eTY = mediaRepository0;
    }
}

