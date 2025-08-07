package com.dji.industry.pilot.manualflight.accessory;

import com.dji.industry.pilot.data.repository.AccessoryRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

public final class FpvSpeakerVoiceListWidget_MembersInjector implements MembersInjector {
    private final Provider dMQ;

    public FpvSpeakerVoiceListWidget_MembersInjector(Provider provider0) {
    }

    @Override  // dagger.MembersInjector
    public void O00000000(Object object0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0) {
        FpvSpeakerVoiceListWidget_MembersInjector.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(fpvSpeakerVoiceListWidget0, ((AccessoryRepository)this.dMQ.get()));
    }

    public static MembersInjector Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Provider provider0) {
        return new FpvSpeakerVoiceListWidget_MembersInjector(provider0);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FpvSpeakerVoiceListWidget fpvSpeakerVoiceListWidget0, AccessoryRepository accessoryRepository0) {
    }
}

