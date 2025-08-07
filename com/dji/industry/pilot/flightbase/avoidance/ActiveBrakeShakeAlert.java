package com.dji.industry.pilot.flightbase.avoidance;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.dji.industry.pilot.domain.model.AircraftModel;
import dji.log.DJILog;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;

public class ActiveBrakeShakeAlert {
    private static final String TAG;
    private Disposable csu;
    private final FlightControllerInteractor drO;
    private final RemoteControllerInteractor drP;
    private final AircraftInteractor drQ;

    public ActiveBrakeShakeAlert(RemoteControllerInteractor remoteControllerInteractor0, FlightControllerInteractor flightControllerInteractor0, AircraftInteractor aircraftInteractor0) {
    }

    private ObservableSource Illlllllllllllllllllllllllll(Boolean boolean0) throws Exception {
    }

    private ObservableSource Illllllllllllllllllllllllllll(Boolean boolean0) throws Exception {
        DJILog.logWriteD("ActiveBrakeShakeAlert", "observeActiveBrakeEngaged: " + boolean0, "ActiveBrakeShakeAlert");
        return boolean0.booleanValue() ? this.drP.ahh() : Observable.just(Boolean.valueOf(true));
    }

    private static void Kk(Boolean boolean0) throws Exception {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftModel aircraftModel0) {
    }

    private Boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Boolean boolean0, AircraftModel aircraftModel0) throws Exception {
    }

    public static ObservableSource lambda$2X-tSftHPopuBk4x-0M9y-6iifo(ActiveBrakeShakeAlert activeBrakeShakeAlert0, Boolean boolean0) {
    }

    public static void lambda$6-oTb4DdcLDTED00hgdZl0iO0Xc(Boolean boolean0) {
        ActiveBrakeShakeAlert.Kk(boolean0);
    }

    public static Boolean lambda$aYe_4Oln5vvH66-T0Mrl-bzXiRs(ActiveBrakeShakeAlert activeBrakeShakeAlert0, Boolean boolean0, AircraftModel aircraftModel0) {
    }

    public static ObservableSource lambda$rzLX8_IC4aJM6uCA7_VhlZRfpOA(ActiveBrakeShakeAlert activeBrakeShakeAlert0, Boolean boolean0) {
    }

    public void start() {
    }

    public void stop() {
    }
}

