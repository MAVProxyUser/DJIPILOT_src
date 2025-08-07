package com.dji.industry.pilot.diagnostic.log.presenter;

import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.industry.pilot.data.model.LogDownloadingType;
import com.dji.industry.pilot.data.model.LogInfoProgressModel;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract.View;
import com.dji.industry.pilot.domain.repository.FlightControllerRepository;
import io.reactivex.CompletableObserver;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class LogManagementPresenter implements Presenter {
    private CompositeDisposable cCd;
    DiagnosticRepository dbj;
    private int dhx;
    FlightControllerRepository diO;
    View diz;

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementPresenter logManagementPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, FAQModel fAQModel0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogManagementPresenter logManagementPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, FAQModel fAQModel0, Boolean boolean0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, LogDownloadingType logDownloadingType0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, FAQModel fAQModel0) {
    }

    private void ant() {

        class com.dji.industry.pilot.diagnostic.log.presenter.LogManagementPresenter.2 implements Observer {
            final LogManagementPresenter diQ;

            com.dji.industry.pilot.diagnostic.log.presenter.LogManagementPresenter.2(LogManagementPresenter logManagementPresenter0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogInfoProgressModel logInfoProgressModel0) {
            }

            @Override  // io.reactivex.Observer
            public void onComplete() {
            }

            @Override  // io.reactivex.Observer
            public void onError(Throwable throwable0) {
                this.diQ.diz.amL();
            }

            @Override  // io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    private boolean anu() {
    }

    private boolean anv() {
    }

    private void cg(boolean z) {

        class com.dji.industry.pilot.diagnostic.log.presenter.LogManagementPresenter.1 implements CompletableObserver {
            final boolean diP;
            final LogManagementPresenter diQ;

            com.dji.industry.pilot.diagnostic.log.presenter.LogManagementPresenter.1(LogManagementPresenter logManagementPresenter0, boolean z) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onComplete() {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.CompletableObserver
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    public static void lambda$1c_SaPcGK1aiiyXp2oz-IIkZbbE(LogManagementPresenter logManagementPresenter0, boolean z, FAQModel fAQModel0, Boolean boolean0) {
    }

    public static void lambda$7Oj4G46Q2VFpO9yN3kTe4rMB2fM(LogManagementPresenter logManagementPresenter0, boolean z, LogDownloadingType logDownloadingType0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$Presenter
    public void retry() {
        this.cg(true);
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogManagementContract$Presenter
    public void setSource(int v) {
    }

    class com.dji.industry.pilot.diagnostic.log.presenter.LogManagementPresenter.3 {
        static final int[] diR;

        static {
        }
    }

}

