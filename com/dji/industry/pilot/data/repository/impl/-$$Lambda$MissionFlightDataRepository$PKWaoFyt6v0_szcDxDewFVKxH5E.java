package com.dji.industry.pilot.data.repository.impl;

import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

public final class -..Lambda.MissionFlightDataRepository.PKWaoFyt6v0_szcDxDewFVKxH5E implements SingleOnSubscribe {
    private final MissionFlightDataRepository f$0;
    private final long f$1;

    public -..Lambda.MissionFlightDataRepository.PKWaoFyt6v0_szcDxDewFVKxH5E(MissionFlightDataRepository missionFlightDataRepository0, long v) {
        this.f$0 = missionFlightDataRepository0;
        this.f$1 = v;
    }

    @Override  // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter singleEmitter0) {
        MissionFlightDataRepository.lambda$PKWaoFyt6v0_szcDxDewFVKxH5E(this.f$0, this.f$1, singleEmitter0);
    }
}

