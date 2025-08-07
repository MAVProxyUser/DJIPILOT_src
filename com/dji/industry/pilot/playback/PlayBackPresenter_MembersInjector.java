package com.dji.industry.pilot.playback;

import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.domain.interactor.AirLinkInteractor;
import com.dji.industry.pilot.domain.interactor.CameraInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.repository.MediaRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class PlayBackPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider csY;
    private final Provider dMQ;
    private final Provider dQN;
    private final Provider dYM;
    private final Provider dzy;
    private final Provider eUO;

    public PlayBackPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0, AccessoryRepository accessoryRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0, AirLinkInteractor airLinkInteractor0) {
        playBackPresenter0.dYJ = airLinkInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0, CameraInteractor cameraInteractor0) {
        playBackPresenter0.dzs = cameraInteractor0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0, FlightControllerInteractor flightControllerInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0, FlightHubInteractor flightHubInteractor0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0, MediaRepository mediaRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlayBackPresenter playBackPresenter0, View playBackContract$View0) {
    }
}

