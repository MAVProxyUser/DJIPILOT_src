package com.dji.industry.pilot.missionflight.waypoint.setting;

import com.dji.industry.pilot.domain.repository.RemoteControllerRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class NormalPointRecorder_MembersInjector implements MembersInjector {
    private final Provider eoF;

    public NormalPointRecorder_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NormalPointRecorder normalPointRecorder0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NormalPointRecorder normalPointRecorder0, RemoteControllerRepository remoteControllerRepository0) {
        normalPointRecorder0.cNd = remoteControllerRepository0;
    }
}

