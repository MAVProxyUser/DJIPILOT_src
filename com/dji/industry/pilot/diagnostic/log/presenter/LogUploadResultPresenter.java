package com.dji.industry.pilot.diagnostic.log.presenter;

import android.graphics.Bitmap;
import com.dji.industry.pilot.data.model.LogUploadResultModel;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadResultContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadResultContract.View;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

public class LogUploadResultPresenter implements Presenter {
    private CompositeDisposable cCd;
    DiagnosticRepository dbj;
    View diF;

    private void Kkkkk(Boolean boolean0) throws Exception {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkkkk(Bitmap bitmap0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadResultContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwww(String s, int v, int v1) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadResultContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogUploadResultModel logUploadResultModel0, android.view.View view0) {
        Disposable disposable0 = this.dbj.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logUploadResultModel0, view0).Wwwwwwwwwwwwwwwwwww(Schedulers.ekL()).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.LogUploadResultPresenter.E2t_GmFavOOYOtUrMLj7jaQ85V0(this));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    public static void lambda$8HPFf2Jq0-sD7LHoQR1S3yLYP5U(LogUploadResultPresenter logUploadResultPresenter0, Bitmap bitmap0) {
    }

    public static void lambda$E2t_GmFavOOYOtUrMLj7jaQ85V0(LogUploadResultPresenter logUploadResultPresenter0, Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

