package com.dji.industry.pilot.diagnostic.log.presenter;

import android.content.Context;
import com.dji.diagnostic.log.manager.model.LogRecord;
import com.dji.diagnostic.log.manager.model.UploadStatus;
import com.dji.industry.pandora.utils.NetworkUtil;
import com.dji.industry.pilot.data.model.LogProgressModel;
import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract.View;
import com.dji.industry.pilot.domain.repository.UserRepository;
import com.hwangjr.rxbus.RxBus;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;

public class LogLocalRecordPresenter implements Presenter {
    private CompositeDisposable cCd;
    DiagnosticRepository dbj;
    UserRepository diJ;
    private List diK;
    private volatile boolean diL;
    View dix;

    private static void Kkkkkkkk(Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$Presenter
    public void QQO(List list0) {
        Disposable disposable0 = this.dbj.Illllll(list0).observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.LogLocalRecordPresenter.iT2qj4_s6bHOMKYaPWlpD_wUogM(this));
        this.cCd.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void Sssss(List list0) throws Exception {
    }

    private void Ssssss(List list0) throws Exception {
        this.dix.Ssssssssss(list0);
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$Presenter
    public void Sssssssssss(List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0) {

        class com.dji.industry.pilot.diagnostic.log.presenter.LogLocalRecordPresenter.1 implements Observer {
            final LogRecord dhg;
            final LogLocalRecordPresenter diM;

            com.dji.industry.pilot.diagnostic.log.presenter.LogLocalRecordPresenter.1(LogRecord logRecord0) {
                LogLocalRecordPresenter.this = logLocalRecordPresenter0;
                this.dhg = logRecord0;
                super();
            }

            public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogProgressModel logProgressModel0) {
            }

            @Override  // io.reactivex.Observer
            public void onComplete() {
                LogLocalRecordPresenter.this.dix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dhg, 100, 0);
                LogLocalRecordPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter.this).remove(this.dhg);
                LogLocalRecordPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter.this, false);
                LogLocalRecordPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter.this);
                LogLocalRecordPresenter.this.dix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dhg, UploadStatus.UPLOAD_SUCCESS);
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

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context0, List list0) {
        if(!NetworkUtil.isNetworkAvailable(context0)) {
            this.dix.amJ();
            return;
        }
        if(NetworkUtil.QQOOOOOOO(context0)) {
            this.Sssssssssss(list0);
            this.dix.amI();
            return;
        }
        int v = 0;
        for(Object object0: list0) {
            v += ((LogRecord)object0).fileSize;
        }
        this.dix.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, list0);
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter logLocalRecordPresenter0) {
        logLocalRecordPresenter0.anp();
    }

    static List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter logLocalRecordPresenter0) {
        return logLocalRecordPresenter0.diK;
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter logLocalRecordPresenter0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0, Boolean boolean0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogRecord logRecord0, Boolean boolean0) throws Exception {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LogLocalRecordPresenter logLocalRecordPresenter0, boolean z) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$Presenter
    public void amF() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$Presenter
    public void amG() {
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogLocalRecordContract$Presenter
    public boolean amH() {
    }

    private void anp() {
    }

    private void anq() {
    }

    public static void lambda$LEousR2lqelkUB7yi6d6Iw977ew(LogLocalRecordPresenter logLocalRecordPresenter0, List list0) {
        logLocalRecordPresenter0.Sssss(list0);
    }

    public static void lambda$b3ZHvJzqdbBZr9VNJlCuECeAbz4(LogLocalRecordPresenter logLocalRecordPresenter0, LogRecord logRecord0, Boolean boolean0) {
    }

    public static void lambda$iT2qj4_s6bHOMKYaPWlpD_wUogM(LogLocalRecordPresenter logLocalRecordPresenter0, List list0) {
        logLocalRecordPresenter0.Ssssss(list0);
    }

    public static void lambda$kxY0nHKrCUF50Btxjke2V8KHwjQ(LogLocalRecordPresenter logLocalRecordPresenter0, LogRecord logRecord0, Boolean boolean0) {
        logLocalRecordPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(logRecord0, boolean0);
    }

    public static void lambda$nZ2j6OYnJgo5G9k3E04NkcxbO5I(Boolean boolean0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        this.anq();
        if(this.cCd != null && !this.cCd.isDisposed()) {
            this.cCd.dispose();
            this.cCd = null;
        }
        try {
            RxBus.aWN().unregister(this);
        }
        catch(Exception exception0) {
            exception0.printStackTrace();
        }
        this.diK.clear();
    }
}

