package com.dji.industry.pilot.flighthub.center.fragment.setting;

import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.model.Team;
import com.dji.industry.pilot.domain.model.User;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;

public class FlightHubSettingPresenter implements Presenter {
    FlightHubInteractor exl;
    View eym;
    FlightControllerInteractor eyn;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;

    private void Wwwwwwwwwwwwwwwwwwwwwww(User user0) throws Exception {
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Team team0, String s) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.setting.FlightHubSettingContract$Presenter
    public Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Team team0) {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.setting.FlightHubSettingContract$Presenter
    public boolean aOR() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.setting.FlightHubSettingContract$Presenter
    public Observable aOS() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.setting.FlightHubSettingContract$Presenter
    public Observable aOT() {
    }

    @Override  // com.dji.industry.pilot.flighthub.center.fragment.setting.FlightHubSettingContract$Presenter
    public void fU(boolean z) {
    }

    public static ObservableSource lambda$QIVSATMKbqFonxL39yTxw-3h2Ak(FlightHubSettingPresenter flightHubSettingPresenter0, Team team0, String s) {
    }

    public static void lambda$fpxvUQK8kZ9jfRTe2mjmS4fcb-c(FlightHubSettingPresenter flightHubSettingPresenter0, User user0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.mCompositeDisposable = new CompositeDisposable();
        this.eym.fU(this.aOR());
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(this.aOT().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.FlightHubSettingPresenter.fpxvUQK8kZ9jfRTe2mjmS4fcb-c(this)));
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        if(this.mCompositeDisposable != null && !this.mCompositeDisposable.isDisposed()) {
            this.mCompositeDisposable.dispose();
        }
    }
}

