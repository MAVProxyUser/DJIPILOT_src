package com.dji.industry.pilot.flighthub;

import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import io.reactivex.Single;
import javax.inject.Inject;

public class MyTeamPresenter implements Presenter {
    private View exj;
    FlightHubInteractor exl;

    @Inject
    public MyTeamPresenter(View myTeamContract$View0) {
        this.exj = myTeamContract$View0;
    }

    @Override  // com.dji.industry.pilot.flighthub.MyTeamContract$Presenter
    public Single aOw() {
    }

    @Override  // com.dji.industry.pilot.flighthub.MyTeamContract$Presenter
    public Single kR(int v) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

