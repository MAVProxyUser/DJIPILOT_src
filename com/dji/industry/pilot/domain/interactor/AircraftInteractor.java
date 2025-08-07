package com.dji.industry.pilot.domain.interactor;

import com.dji.industry.pilot.domain.model.AircraftModel;
import com.dji.industry.pilot.domain.repository.AircraftRepository;
import io.reactivex.Observable;
import javax.inject.Inject;

public class AircraftInteractor extends UseCase {
    private AircraftRepository dkg;

    @Inject
    public AircraftInteractor(AircraftRepository aircraftRepository0) {
        this.dkg = aircraftRepository0;
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    public boolean acg() {
    }

    public String aci() {
    }

    public AircraftModel acj() {
    }

    public Observable ack() {
    }

    public Observable acl() {
    }

    public Observable acm() {
    }

    public void acn() {
    }

    public Observable aco() {
    }

    public boolean acq() {
    }

    public boolean acr() {
    }

    public boolean acs() {
    }

    public boolean act() {
    }

    public boolean aok() {
    }

    public boolean aol() {
    }

    public boolean aom() {
    }

    public boolean aon() {
        AircraftModel aircraftModel0 = this.dkg.acj();
        return aircraftModel0 != AircraftModel.UNKNOWN_AIRCRAFT && aircraftModel0 != AircraftModel.UNKNOWN_HANDHELD && aircraftModel0 == AircraftModel.INSPIRE_2;
    }

    public boolean aoo() {
        AircraftModel aircraftModel0 = this.dkg.acj();
        return aircraftModel0 != AircraftModel.UNKNOWN_AIRCRAFT && aircraftModel0 != AircraftModel.UNKNOWN_HANDHELD && (aircraftModel0 == AircraftModel.Phantom_3_4K || aircraftModel0 == AircraftModel.PHANTOM_3_ADVANCED || aircraftModel0 == AircraftModel.PHANTOM_3_PROFESSIONAL || aircraftModel0 == AircraftModel.PHANTOM_3_STANDARD || aircraftModel0 == AircraftModel.PHANTOM_4);
    }

    public boolean aop() {
    }

    public boolean aoq() {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dkg.acj());
    }

    public boolean aor() {
    }

    public boolean aos() {
    }

    public boolean aot() {
    }

    public boolean aou() {
        AircraftModel aircraftModel0 = this.dkg.acj();
        return aircraftModel0 == AircraftModel.PHANTOM_4 || aircraftModel0 == AircraftModel.PHANTOM_4_PRO || aircraftModel0 == AircraftModel.PHANTOM_4_PRO_V2 || aircraftModel0 == AircraftModel.INSPIRE_2 || aircraftModel0 == AircraftModel.MAVIC_PRO || (this.acq()) || aircraftModel0 == AircraftModel.A3 || aircraftModel0 == AircraftModel.N3;
    }

    public boolean aov() {
    }

    public boolean aow() {
    }

    public boolean aox() {
    }

    public boolean aoy() {
    }
}

