package com.dji.industry.pilot.flighthub.center;

import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.repository.FlightHubRepository;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;

public class FlightHubCenterPresenter implements Presenter {
    FlightControllerInteractor csN;
    View exF;
    FlightHubRepository exG;

    @Override  // com.dji.industry.pilot.flighthub.center.FlightHubCenterContract$Presenter
    public Observable aOE() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.FlightHubCenterContract$Presenter
    public String aOF() {
        return this.exG.afe();
    }

    private ObservableSource is(String s) throws Exception {
        return this.exG.eS(s).ehB();
    }

    public static ObservableSource lambda$_6uAHEr3V8idbYGmt4jZ-Vx8204(FlightHubCenterPresenter flightHubCenterPresenter0, String s) {
        return flightHubCenterPresenter0.is(s);
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

