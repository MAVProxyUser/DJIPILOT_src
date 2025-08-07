package com.dji.industry.pilot.diagnostic.faq.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract.Presenter;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract.View;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import io.reactivex.disposables.CompositeDisposable;

public class FaqSolutionPresenter implements Presenter {
    private CompositeDisposable cCd;
    DiagnosticRepository dbj;
    View dbm;
    AircraftInteractor mAircraftInteractor;

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract$Presenter
    public void akn() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqSolutionContract$Presenter
    public void ako() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

