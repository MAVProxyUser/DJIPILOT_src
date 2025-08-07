package com.dji.industry.pilot.active;

import com.dji.industry.pandora.uikit.widget.ToastBox;
import com.dji.industry.pilot.common.BaseSingleObserver;
import com.dji.industry.pilot.data.exception.ErrorCode.BindError;
import com.dji.industry.pilot.data.exception.ErrorCode.VerifyError;
import com.dji.industry.pilot.data.exception.ServiceException;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.AircraftInteractor;
import com.dji.industry.pilot.domain.interactor.FlightControllerInteractor;
import com.dji.industry.pilot.domain.model.AircraftBindingStatus;
import com.dji.industry.pilot.domain.model.User;
import com.dji.industry.pilot.domain.repository.BindingRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class ActivePresenter implements Presenter {
    private CompositeDisposable csJ;
    View csK;
    BindingRepository csL;
    UserRepository csM;
    FlightControllerInteractor csN;
    ActivationInteractor csO;
    FlightControllerInteractor csP;
    AircraftInteractor mAircraftInteractor;

    @Override  // com.dji.industry.pilot.active.ActiveContract$Presenter
    public void O000000(String s, String s1) {

        class com.dji.industry.pilot.active.ActivePresenter.1 extends BaseSingleObserver {
            final ActivePresenter csQ;

            com.dji.industry.pilot.active.ActivePresenter.1() {
                ActivePresenter.this = activePresenter0;
            }

            @Override  // com.dji.industry.pilot.common.BaseSingleObserver
            public void onError(Throwable throwable0) {
                if(!(throwable0 instanceof ServiceException)) {
                    super.onError(throwable0);
                }
                else if(((ServiceException)throwable0).getCode() == BindError.FAIL.getCode()) {
                    ToastBox.iT(0x7F110FFA);  // string:home_account_phone_number_not_chinese "The phone number is not of Mainland 
                                              // China."
                }
                else {
                    ToastBox.showToast(((ServiceException)throwable0).getMessage());
                }
                ActivePresenter.this.csK.aA(false);
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
                ActivePresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivePresenter.this).Wwwwwwwwwwwwwwwwwwwwwwww(disposable0);
            }

            public void onSuccess(Boolean boolean0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.active.ActiveContract$Presenter
    public void Um() {
        this.csJ.Wwwwwwwwwwwwwwwwwwwwwwww(this.csM.ahw().Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).subscribe(new -..Lambda.ActivePresenter.RKrZZqxYRTfUbWq-PWkk0GT9qrs(this)));
    }

    @Override  // com.dji.industry.pilot.active.ActiveContract$Presenter
    public Single Un() {
        return this.csM.Un().Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu());
    }

    private void Wwwwwwwwwwwwwwwwwwwww(Throwable throwable0) throws Exception {
    }

    @Override  // com.dji.industry.pilot.active.ActiveContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) throws Exception {

        class com.dji.industry.pilot.active.ActivePresenter.2 extends BaseSingleObserver {
            final ActivePresenter csQ;
            final String csR;
            final String csS;

            com.dji.industry.pilot.active.ActivePresenter.2(ActivePresenter activePresenter0, String s, String s1) {
            }

            @Override  // com.dji.industry.pilot.common.BaseSingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            public void onSuccess(Boolean boolean0) {
                int v = 0;
                ActivePresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csQ).Wwwwwwwwwwwwwwwwwwwwwwww(this.csQ.csP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.csR + this.csS, AircraftBindingStatus.BOUND).onErrorReturnItem(Boolean.valueOf(false)).subscribe());
                if(!boolean0.booleanValue()) {
                    v = VerifyError.INVALID_CODE.getCode();
                }
                this.csQ.csK.Wwwwwwwwwwwwww(v, (boolean0.booleanValue() ? null : VerifyError.INVALID_CODE.getMessage()));
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ActivePresenter activePresenter0) {
        return activePresenter0.csJ;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(User user0) throws Exception {
    }

    public static void lambda$AriL6CnhHKVZCr1wLw1BTthZ0q8(ActivePresenter activePresenter0, String s, String s1, String s2, String s3) {
    }

    public static void lambda$KQUKpnKcBjf_u1ne8lLFpn_7Si4(ActivePresenter activePresenter0, Throwable throwable0) {
    }

    public static void lambda$RKrZZqxYRTfUbWq-PWkk0GT9qrs(ActivePresenter activePresenter0, User user0) {
        activePresenter0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(user0);
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }
}

