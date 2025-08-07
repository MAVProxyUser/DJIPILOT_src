package com.dji.industry.pilot.playback;

import android.content.Context;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.GimbalInteractor;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import com.dji.industry.pilot.flightbase.livevideo.BaseLiveVideoPresenter_MembersInjector;
import dagger.internal.Factory;
import javax.inject.Provider;

public final class RemoteVideoPlayerPresenter_Factory implements Factory {
    private final Provider contextProvider;
    private final Provider cte;
    private final Provider dEb;
    private final Provider dEc;
    private final Provider dEd;
    private final Provider dEe;
    private final Provider deB;
    private final Provider dsW;
    private final Provider eSh;
    private final Provider eUO;

    public RemoteVideoPlayerPresenter_Factory(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
        this.contextProvider = provider0;
        this.dsW = provider1;
        this.dEb = provider2;
        this.eSh = provider3;
        this.cte = provider4;
        this.dEc = provider5;
        this.dEd = provider6;
        this.dEe = provider7;
        this.eUO = provider8;
        this.deB = provider9;
    }

    public static RemoteVideoPlayerPresenter Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, View remoteVideoPlayerContract$View0, CameraInteractor cameraInteractor0, MediaRepository mediaRepository0, AircraftInteractor aircraftInteractor0) {
    }

    public static RemoteVideoPlayerPresenter_Factory Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, Provider provider7, Provider provider8, Provider provider9) {
    }

    public RemoteVideoPlayerPresenter bzd() {
        RemoteVideoPlayerPresenter remoteVideoPlayerPresenter0 = RemoteVideoPlayerPresenter_Factory.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Context)this.contextProvider.get()), ((View)this.dsW.get()), ((CameraInteractor)this.dEb.get()), ((MediaRepository)this.eSh.get()), ((AircraftInteractor)this.cte.get()));
        BaseLiveVideoPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteVideoPlayerPresenter0, ((GimbalInteractor)this.dEc.get()));
        BaseLiveVideoPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteVideoPlayerPresenter0, ((AirLinkInteractor)this.dEd.get()));
        BaseLiveVideoPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteVideoPlayerPresenter0, ((PayloadRepository)this.dEe.get()));
        RemoteVideoPlayerPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteVideoPlayerPresenter0, ((MediaRepository)this.eUO.get()));
        RemoteVideoPlayerPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(remoteVideoPlayerPresenter0, ((KeyManagerDataRepository)this.deB.get()));
        return remoteVideoPlayerPresenter0;
    }

    @Override  // javax.inject.Provider
    public Object get() {
        return this.bzd();
    }
}

