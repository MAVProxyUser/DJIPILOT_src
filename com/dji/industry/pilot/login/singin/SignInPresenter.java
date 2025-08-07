package com.dji.industry.pilot.login.singin;

import android.text.TextUtils;
import com.dji.industry.pandora.utils.AndUtil;
import com.dji.industry.pilot.common.BaseSingleObserver;
import com.dji.industry.pilot.data.exception.ErrorCode.AccountError;
import com.dji.industry.pilot.data.exception.ServiceException;
import com.dji.industry.pilot.domain.interactor.ActivationInteractor;
import com.dji.industry.pilot.domain.interactor.FlightHubInteractor;
import com.dji.industry.pilot.domain.model.User;
import com.dji.industry.pilot.domain.repository.BindingRepository;
import com.dji.industry.pilot.domain.repository.UserRepository;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class SignInPresenter implements Presenter {
    private static final String TAG;
    private CompositeDisposable csJ;
    BindingRepository csL;
    UserRepository csM;
    ActivationInteractor csO;
    FlightHubInteractor eHv;
    View eQt;
    private BaseSingleObserver eQu;

    @Override  // com.dji.industry.pilot.login.singin.SignInContract$Presenter
    public void Lllllll(String s, String s1) {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInContract$Presenter
    public void Wwwww(String s, String s1, String s2) {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInContract$Presenter
    public void Wwwwww(String s, String s1, String s2) {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInContract$Presenter
    public void Wwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
        this.csM.Wwwwwwwwwwwwwwwwwwwwwwww(s, s1, s2, s3).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.eQu);
    }

    private void Wwwwwwwwwwwwwwwwwwww(User user0) {
    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInPresenter signInPresenter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignInPresenter signInPresenter0, User user0) {
    }

    @Override  // com.dji.industry.pilot.login.singin.SignInContract$Presenter
    public String ahJ() {
    }

    public Single getCountryCode() {
    }

    private boolean ha(String s) {
        return !TextUtils.isEmpty(s) && (s.toLowerCase().equals("cn")) || (AndUtil.TA());
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
    }

    class com.dji.industry.pilot.login.singin.SignInPresenter.1 extends BaseSingleObserver {
        final SignInPresenter eQv;

        com.dji.industry.pilot.login.singin.SignInPresenter.1(SignInPresenter signInPresenter0) {
        }

        public void Wwwwwwwwwwwwwwwwwww(User user0) {
        }

        @Override  // com.dji.industry.pilot.common.BaseSingleObserver
        public void onError(Throwable throwable0) {
            if(((throwable0 instanceof ServiceException)) && ((ServiceException)throwable0).getCode() == AccountError.FORCE_USE_VERIFY_CODE.getCode()) {
                this.eQv.eQt.aXJ();
            }
            this.eQv.eQt.he(false);
            super.onError(throwable0);
        }

        @Override  // io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable0) {
        }

        @Override  // io.reactivex.SingleObserver
        public void onSuccess(Object object0) {
        }
    }

}

