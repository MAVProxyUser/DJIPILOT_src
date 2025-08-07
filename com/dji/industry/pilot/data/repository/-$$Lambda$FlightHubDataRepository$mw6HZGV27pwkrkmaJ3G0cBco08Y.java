package com.dji.industry.pilot.data.repository;

import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;

public final class -..Lambda.FlightHubDataRepository.mw6HZGV27pwkrkmaJ3G0cBco08Y implements SingleOnSubscribe {
    private final FlightHubDataRepository f$0;
    private final String f$1;

    public -..Lambda.FlightHubDataRepository.mw6HZGV27pwkrkmaJ3G0cBco08Y(FlightHubDataRepository flightHubDataRepository0, String s) {
        this.f$0 = flightHubDataRepository0;
        this.f$1 = s;
    }

    @Override  // io.reactivex.SingleOnSubscribe
    public final void subscribe(SingleEmitter singleEmitter0) {
        FlightHubDataRepository.lambda$mw6HZGV27pwkrkmaJ3G0cBco08Y(this.f$0, this.f$1, singleEmitter0);
    }
}

