package com.dji.industry.pilot.data.repository;

import dji.sdk.flightcontroller.FlightController;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

public final class -..Lambda.FlightControllerDataRepository.cwtBdsJn8Tq-eXtaNtaqgq7dEGQ implements ObservableOnSubscribe {
    private final FlightControllerDataRepository f$0;
    private final FlightController f$1;

    public -..Lambda.FlightControllerDataRepository.cwtBdsJn8Tq-eXtaNtaqgq7dEGQ(FlightControllerDataRepository flightControllerDataRepository0, FlightController flightController0) {
        this.f$0 = flightControllerDataRepository0;
        this.f$1 = flightController0;
    }

    @Override  // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter0) {
        FlightControllerDataRepository.lambda$cwtBdsJn8Tq-eXtaNtaqgq7dEGQ(this.f$0, this.f$1, observableEmitter0);
    }
}

