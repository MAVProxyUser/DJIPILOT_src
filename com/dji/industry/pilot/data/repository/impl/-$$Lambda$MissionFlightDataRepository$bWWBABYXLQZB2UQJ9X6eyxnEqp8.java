package com.dji.industry.pilot.data.repository.impl;

import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

public final class -..Lambda.MissionFlightDataRepository.bWWBABYXLQZB2UQJ9X6eyxnEqp8 implements SingleOnSubscribe {
    private final MissionFlightDataRepository f$0;
    private final long f$1;
    private final long f$2;

    public -..Lambda.MissionFlightDataRepository.bWWBABYXLQZB2UQJ9X6eyxnEqp8(MissionFlightDataRepository missionFlightDataRepository0, long v, long v1) {
        this.f$0 = missionFlightDataRepository0;
        this.f$1 = v;
        this.f$2 = v1;
    }

    @Override  // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter singleEmitter0) {
        this.f$0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.f$1, this.f$2, singleEmitter0);
    }
}

