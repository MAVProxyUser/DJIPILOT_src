package com.dji.industry.pilot.diagnostic.log.presenter;

import com.dji.diagnostic.faq.model.FAQModel;
import com.dji.diagnostic.log.processor.LogProcessModel;
import com.dji.diagnostic.util.DiagnosticUtil;
import com.dji.industry.pilot.data.model.LogInfoModel;
import com.dji.industry.pilot.data.model.LogProgressModel;
import com.dji.industry.pilot.data.model.LogUploadResultModel;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract.View;
import com.dji.industry.pilot.domain.repository.UserRepository;
import io.reactivex.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;

public class LogUploadPresenter implements Presenter {
    private final String TAG;
    private CompositeDisposable cCd;
    DiagnosticRepository dbj;
    View diD;
    UserRepository diJ;

    @Inject
    LogUploadPresenter() {
        this.TAG = LogUploadPresenter.class.getName();
    }

    private void Kkkkkk(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkk(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract$Presenter
    public void Ow() {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadPresenter logUploadPresenter0) {
        return logUploadPresenter0.cCd;
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadPresenter logUploadPresenter0, boolean z, boolean z1, boolean z2, FAQModel fAQModel0, List list0, Map map0) {
        logUploadPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, z1, z2, fAQModel0, list0, map0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2, FAQModel fAQModel0, List list0, Map map0) {

        class com.dji.industry.pilot.diagnostic.log.presenter.LogUploadPresenter.2 implements Observer {
            String bZU;
            final LogProcessModel cQF;
            final boolean dhy;
            final FAQModel dhz;
            final LogUploadPresenter diX;

            com.dji.industry.pilot.diagnostic.log.presenter.LogUploadPresenter.2(LogUploadPresenter logUploadPresenter0, boolean z, FAQModel fAQModel0, LogProcessModel logProcessModel0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProgressModel logProgressModel0) {
            }

            @Override  // io.reactivex.Observer
            public void onComplete() {
                if(this.dhy) {
                    LogUploadResultModel logUploadResultModel0 = new LogUploadResultModel();
                    logUploadResultModel0.logName = DiagnosticUtil.ce(this.dhz.moduleModel.getModuleName());
                    logUploadResultModel0.trackNum = this.bZU;
                    logUploadResultModel0.uploadTime = System.currentTimeMillis();
                    logUploadResultModel0.moduleName = this.dhz.moduleModel.getModuleName();
                    logUploadResultModel0.logPath = this.cQF.Ol();
                    logUploadResultModel0.isControlFlight = this.cQF.Gz();
                    this.diX.diD.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadResultModel0);
                    return;
                }
                this.diX.diD.amO();
            }

            @Override  // io.reactivex.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, boolean z1, boolean z2, FAQModel fAQModel0, List list0) {

        class com.dji.industry.pilot.diagnostic.log.presenter.LogUploadPresenter.1 implements Observer {
            final List cQE;
            final boolean dhy;
            final FAQModel dhz;
            final boolean diV;
            final boolean diW;
            final LogUploadPresenter diX;

            com.dji.industry.pilot.diagnostic.log.presenter.LogUploadPresenter.1(LogUploadPresenter logUploadPresenter0, boolean z, boolean z1, boolean z2, FAQModel fAQModel0, List list0) {
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogInfoModel logInfoModel0) {
            }

            @Override  // io.reactivex.Observer
            public void onComplete() {
            }

            @Override  // io.reactivex.Observer
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.Observer
            public void onNext(Object object0) {
            }

            @Override  // io.reactivex.Observer
            public void onSubscribe(Disposable disposable0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadContract$Presenter
    public void amN() {
    }

    public static void lambda$F3Thiin59b71NxCFDsbnDpPlQ5w(LogUploadPresenter logUploadPresenter0, Boolean boolean0) {
    }

    public static void lambda$Yf7H_ut2sOJBYicK33hHeGFWDm4(LogUploadPresenter logUploadPresenter0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

