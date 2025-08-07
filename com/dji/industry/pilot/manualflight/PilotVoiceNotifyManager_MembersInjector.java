package com.dji.industry.pilot.manualflight;

import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.domain.repository.CameraRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class PilotVoiceNotifyManager_MembersInjector implements MembersInjector {
    private final Provider dFo;
    private final Provider dzY;
    private final Provider eHF;

    public PilotVoiceNotifyManager_MembersInjector(Provider provider0, Provider provider1, Provider provider2) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyManager pilotVoiceNotifyManager0) {
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyManager pilotVoiceNotifyManager0, KeyManagerDataRepository keyManagerDataRepository0) {
        pilotVoiceNotifyManager0.dzC = keyManagerDataRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyManager pilotVoiceNotifyManager0, CameraRepository cameraRepository0) {
        pilotVoiceNotifyManager0.cNe = cameraRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PilotVoiceNotifyManager pilotVoiceNotifyManager0, FlightControllerRepository flightControllerRepository0) {
    }
}

