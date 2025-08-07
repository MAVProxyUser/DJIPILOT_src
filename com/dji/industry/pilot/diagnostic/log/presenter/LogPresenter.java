package com.dji.industry.pilot.diagnostic.log.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogContract.View;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.RemoteControllerInteractor;
import com.hwangjr.rxbus.RxBus;
import io.reactivex.disposables.CompositeDisposable;

public class LogPresenter implements Presenter {
    private CompositeDisposable cCd;
    DiagnosticRepository dbj;
    View diB;
    RemoteControllerInteractor diT;
    AircraftInteractor mAircraftInteractor;

    private void akC() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
        this.cCd = new CompositeDisposable();
        try {
            RxBus.aWN().register(this);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        this.akC();
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

