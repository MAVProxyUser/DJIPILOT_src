package com.dji.industry.pilot.view;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class VisionStateWidget_MembersInjector implements MembersInjector {
    private final Provider csY;
    private final Provider edT;

    public VisionStateWidget_MembersInjector(Provider provider0, Provider provider1) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((VisionStateWidget)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionStateWidget visionStateWidget0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1) {
        return new VisionStateWidget_MembersInjector(provider0, provider1);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionStateWidget visionStateWidget0, KeyManagerDataRepository keyManagerDataRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VisionStateWidget visionStateWidget0, FlightControllerInteractor flightControllerInteractor0) {
    }
}

