package com.dji.industry.pilot.diagnostic.log.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadedRecordContract.Presenter;
import com.dji.industry.pilot.diagnostic.log.contract.LogUploadedRecordContract.View;
import com.hwangjr.rxbus.RxBus;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class LogUploadedRecordPresenter implements Presenter {
    private CompositeDisposable cCd;
    DiagnosticRepository dbj;
    View diH;

    private void Ssss(List list0) throws Exception {
        this.diH.Ssssssssss(list0);
    }

    @Override  // com.dji.industry.pilot.diagnostic.log.contract.LogUploadedRecordContract$Presenter
    public void amP() {
    }

    public static void lambda$HsfhbFuP1PSM2CNEDs9owpYJDro(LogUploadedRecordPresenter logUploadedRecordPresenter0, List list0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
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
    }
}

