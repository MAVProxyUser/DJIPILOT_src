package com.dji.industry.pilot.flightbase.setting.rtk.purchase;

import com.dji.industry.pilot.data.exception.DjiSdkErrorException;
import com.dji.industry.pilot.data.repository.KeyManagerDataRepository;
import com.dji.industry.pilot.data.repository.RtkRepository;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.model.RtkResponse;
import com.dji.industry.pilot.flightbase.setting.rtk.item.RtkPlanViewModel;
import dji.common.error.DJIError;
import dji.common.flightcontroller.rtk.NetworkServiceAccountState;
import dji.common.flightcontroller.rtk.NetworkServicePlan;
import dji.common.flightcontroller.rtk.NetworkServicePlanType;
import dji.common.flightcontroller.rtk.NetworkServicePlansState;
import dji.common.util.CommonCallbacks.CompletionCallbackWith;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class RtkPurchasePresenter implements Presenter {
    private static final String TAG;
    KeyManagerDataRepository edR;
    RtkRepository euE;
    private View ewN;
    private RtkPlanViewModel ewO;
    private NetworkServicePlansState ewP;
    private NetworkServicePlanType ewQ;
    private String ewR;
    AircraftInteractor mAircraftInteractor;
    private CompositeDisposable mCompositeDisposable;

    static {
    }

    RtkPurchasePresenter(View rtkPurchaseContract$View0) {
    }

    private void OO00(Throwable throwable0) throws Exception {
    }

    private void OO000(Throwable throwable0) throws Exception {
    }

    private static RtkResponse OO0000(Throwable throwable0) throws Exception {
    }

    private void Wwwwwwwwww(SingleEmitter singleEmitter0) throws Exception {

        class com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchasePresenter.1 implements CompletionCallbackWith {
            final SingleEmitter ewS;
            final RtkPurchasePresenter ewT;

            com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchasePresenter.1(RtkPurchasePresenter rtkPurchasePresenter0, SingleEmitter singleEmitter0) {
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onFailure(DJIError dJIError0) {
                if(this.ewS != null && !this.ewS.isDisposed()) {
                    DjiSdkErrorException djiSdkErrorException0 = new DjiSdkErrorException(dJIError0);
                    this.ewS.onError(djiSdkErrorException0);
                }
            }

            @Override  // dji.common.util.CommonCallbacks$CompletionCallbackWith
            public void onSuccess(Object object0) {
            }

            public void onSuccess(String s) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkResponse rtkResponse0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlanType networkServicePlanType0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkResponse rtkResponse0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlanType networkServicePlanType0) {
        this.ewQ = networkServicePlanType0;
        Disposable disposable0 = this.euE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ewQ).observeOn(AndroidSchedulers.eiu()).onErrorReturnItem(new RtkResponse(1000000, "unknown error")).subscribe(new -..Lambda.RtkPurchasePresenter.uwQSmqkycEk91osXBMoyCfe2W-E(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkResponse rtkResponse0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlan networkServicePlan0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlansState networkServicePlansState0) throws Exception {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RtkResponse rtkResponse0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServicePlansState networkServicePlansState0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$Presenter
    public void aOc() {
        View rtkPurchaseContract$View0 = this.ewN;
        if(rtkPurchaseContract$View0 != null) {
            rtkPurchaseContract$View0.SY();
        }
        Disposable disposable0 = this.euE.ahk().observeOn(AndroidSchedulers.eiu()).subscribe(new -..Lambda.RtkPurchasePresenter.OlLX95r3kwg9fvTXJRkn_1Kw8cU(this), new -..Lambda.RtkPurchasePresenter.eDcurwBisDiTPlXoyQcsqCSVBH8(this));
        this.mCompositeDisposable.Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$Presenter
    public void aOd() {
        if(this.ewN != null) {
            this.ewO.evF.fR(true);
            this.ewO.evG.fR(true);
            this.ewO.evF.Sssssss(0L);
            this.ewO.evG.Sssssss(0L);
            if(this.ewO.evF.aNn()) {
                this.ewO.evG.fQ(false);
            }
            this.ewO.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(NetworkServiceAccountState.BOUND);
            this.ewN.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ewO);
            this.ewN.aNY();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$Presenter
    public void aOe() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$Presenter
    public String aOf() {
    }

    private void aOj() {
    }

    public void aOk() {
    }

    public void aOl() {
    }

    private Single aOm() {
    }

    @Override  // com.dji.industry.pilot.flightbase.setting.rtk.purchase.RtkPurchaseContract$Presenter
    public boolean acg() {
    }

    private void ik(String s) throws Exception {
    }

    public void init() {
    }

    public static void lambda$9A5QFYHMGu95YOsJ4ndnJab5nqM(RtkPurchasePresenter rtkPurchasePresenter0, SingleEmitter singleEmitter0) {
    }

    public static RtkResponse lambda$E7xBj7j2OrmLchKzjq5LBsOyOio(Throwable throwable0) {
    }

    public static void lambda$LRXSgrlOP_Eq7LtNYI0oX08cJqI(RtkPurchasePresenter rtkPurchasePresenter0, RtkResponse rtkResponse0) {
    }

    public static void lambda$OlLX95r3kwg9fvTXJRkn_1Kw8cU(RtkPurchasePresenter rtkPurchasePresenter0, NetworkServicePlansState networkServicePlansState0) {
    }

    public static void lambda$Ur-W3nkzScvRzCC2wn4u-CTOsfI(RtkPurchasePresenter rtkPurchasePresenter0, String s) {
    }

    public static void lambda$eDcurwBisDiTPlXoyQcsqCSVBH8(RtkPurchasePresenter rtkPurchasePresenter0, Throwable throwable0) {
    }

    public static void lambda$kdEhjHGFsRhOqaxd3bhW3ufDnGw(RtkPurchasePresenter rtkPurchasePresenter0, Throwable throwable0) {
    }

    public static void lambda$uwQSmqkycEk91osXBMoyCfe2W-E(RtkPurchasePresenter rtkPurchasePresenter0, RtkResponse rtkResponse0) {
        rtkPurchasePresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(rtkResponse0);
    }

    public static void lambda$vOnduZ1N-PVgJmYIVWWjWWNDlZM(RtkPurchasePresenter rtkPurchasePresenter0, RtkResponse rtkResponse0) {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

