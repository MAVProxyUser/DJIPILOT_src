package com.dji.industry.pilot.diagnostic.hms.widget;

import com.dji.industry.pilot.data.repository.PayloadRepository;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class HmsGimbalModuleStatusView_MembersInjector implements MembersInjector {
    private final Provider deA;
    private final Provider dft;
    private final Provider dfu;

    public HmsGimbalModuleStatusView_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, PayloadRepository payloadRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, AircraftRepository aircraftRepository0) {
        hmsGimbalModuleStatusView0.dev = aircraftRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0, CameraRepository cameraRepository0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HmsGimbalModuleStatusView hmsGimbalModuleStatusView0) {
    }
}

