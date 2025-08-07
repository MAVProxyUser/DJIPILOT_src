package com.dji.industry.pilot.diagnostic.faq.presenter;

import com.dji.industry.pilot.data.repository.DiagnosticRepository;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract.Presenter;
import com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract.View;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.hwangjr.rxbus.RxBus;
import dji.common.product.Model;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;

public class FaqDocPresenter implements Presenter {
    private CompositeDisposable cCd;
    View dbd;
    DiagnosticRepository dbj;
    AircraftInteractor mAircraftInteractor;

    private void O00000000(List list0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean z, List list0) throws Exception {
        this.dbd.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, list0);
    }

    private void akC() {
    }

    public String akD() {
    }

    private void bS(boolean z) {
    }

    @Override  // com.dji.industry.pilot.diagnostic.faq.contract.FaqDocContract$Presenter
    public void gi(String s) {
    }

    private Model gk(String s) {
        Model[] arr_model = Model.values();
        for(int v = 0; v < arr_model.length; ++v) {
            Model model0 = arr_model[v];
            if(model0.getDisplayName().equals(s)) {
                return model0;
            }
        }
        return Model.UNKNOWN_AIRCRAFT;
    }

    public static void lambda$EiUM2XPR1Tfr56DZVjIxmzJVD_8(FaqDocPresenter faqDocPresenter0, boolean z, List list0) {
        faqDocPresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(z, list0);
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

