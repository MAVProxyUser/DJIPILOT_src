package com.dji.industry.pilot.speaker;

import com.dji.industry.pilot.data.repository.AccessoryRepository;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import com.dji.industry.pilot.filepicker.FilePickerContract.View;
import com.dji.industry.pilot.filepicker.FilePickerPresenter_MembersInjector;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class VoiceImportPresenter_MembersInjector implements MembersInjector {
    private final Provider csT;
    private final Provider dMQ;
    private final Provider diS;
    private final Provider goc;

    public VoiceImportPresenter_MembersInjector(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((VoiceImportPresenter)object0));
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VoiceImportPresenter voiceImportPresenter0) {
        FilePickerPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(voiceImportPresenter0, ((View)this.csT.get()));
        VoiceImportPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(voiceImportPresenter0, ((AccessoryRepository)this.dMQ.get()));
        VoiceImportPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(voiceImportPresenter0, ((FlightControllerRepository)this.diS.get()));
        VoiceImportPresenter_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(voiceImportPresenter0, ((com.dji.industry.pilot.speaker.VoiceImportContract.View)this.goc.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0, Provider provider1, Provider provider2, Provider provider3) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VoiceImportPresenter voiceImportPresenter0, AccessoryRepository accessoryRepository0) {
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VoiceImportPresenter voiceImportPresenter0, FlightControllerRepository flightControllerRepository0) {
        voiceImportPresenter0.diO = flightControllerRepository0;
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(VoiceImportPresenter voiceImportPresenter0, com.dji.industry.pilot.speaker.VoiceImportContract.View voiceImportContract$View0) {
    }
}

