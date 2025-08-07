package com.dji.industry.pilot.domain.repository;

import com.dji.industry.pilot.domain.model.AircraftModel;
import io.reactivex.Observable;

public interface AircraftRepository {
    boolean acg();

    Observable ach();

    String aci();

    AircraftModel acj();

    Observable ack();

    Observable acl();

    Observable acm();

    void acn();

    Observable aco();

    boolean acp();

    boolean act();
}

