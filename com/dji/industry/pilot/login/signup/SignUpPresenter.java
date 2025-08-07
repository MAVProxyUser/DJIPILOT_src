package com.dji.industry.pilot.login.signup;

import com.dji.industry.pandora.logger.LogUtil;
import com.dji.industry.pilot.common.BaseSingleObserver;
import com.dji.industry.pilot.domain.repository.UserRepository;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;

public class SignUpPresenter implements Presenter {
    private CompositeDisposable csJ;
    UserRepository csM;
    View ePW;

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$Presenter
    public void Wwwwwww(String s, String s1, String s2) {
        this.csM.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(s, s1, s2, false).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new BaseSingleObserver() {
            final SignUpPresenter ePX;

            @Override  // com.dji.industry.pilot.common.BaseSingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            public void onSuccess(Boolean boolean0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$Presenter
    public void Wwwwwwww(String s, String s1, String s2) {

        class com.dji.industry.pilot.login.signup.SignUpPresenter.3 extends BaseSingleObserver {
            final SignUpPresenter ePX;

            com.dji.industry.pilot.login.signup.SignUpPresenter.3(SignUpPresenter signUpPresenter0) {
            }

            @Override  // com.dji.industry.pilot.common.BaseSingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            public void onSuccess(Boolean boolean0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$Presenter
    public void Wwwwwwwww(String s, String s1, String s2) {

        class com.dji.industry.pilot.login.signup.SignUpPresenter.1 extends BaseSingleObserver {
            final SignUpPresenter ePX;

            com.dji.industry.pilot.login.signup.SignUpPresenter.1() {
                SignUpPresenter.this = signUpPresenter0;
            }

            @Override  // com.dji.industry.pilot.common.BaseSingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            public void onSuccess(Boolean boolean0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

    }

    private void Wwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
        this.csM.registerByMobile(s, s1, s2, s3).Wwwwwwwwwwwwwwwwwwww(AndroidSchedulers.eiu()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new BaseSingleObserver() {
            final SignUpPresenter ePX;

            @Override  // com.dji.industry.pilot.common.BaseSingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            public void onSuccess(Boolean boolean0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        });
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$Presenter
    public void Wwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$Presenter
    public void Wwwwwwwwwwwwwwwwwwww(String s, String s1, String s2, String s3) {

        class com.dji.industry.pilot.login.signup.SignUpPresenter.2 extends BaseSingleObserver {
            final String csR;
            final String csS;
            final SignUpPresenter ePX;
            final String ePY;
            final String ePZ;

            com.dji.industry.pilot.login.signup.SignUpPresenter.2(SignUpPresenter signUpPresenter0, String s, String s1, String s2, String s3) {
            }

            @Override  // com.dji.industry.pilot.common.BaseSingleObserver
            public void onError(Throwable throwable0) {
            }

            @Override  // io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable0) {
            }

            public void onSuccess(Boolean boolean0) {
                LogUtil.d(("aBoolean1=" + boolean0), new Object[0]);
                SignUpPresenter.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.ePX, this.csR, this.csS, this.ePY, this.ePZ);
            }

            @Override  // io.reactivex.SingleObserver
            public void onSuccess(Object object0) {
            }
        }

    }

    static CompositeDisposable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpPresenter signUpPresenter0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SignUpPresenter signUpPresenter0, String s, String s1, String s2, String s3) {
    }

    @Override  // com.dji.industry.pilot.login.signup.SignUpContract$Presenter
    public String ahJ() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStart() {
    }

    @Override  // com.dji.industry.pandora.uikit.mvp.BasePresenter
    public void onStop() {
        if(this.csJ != null && !this.csJ.isDisposed()) {
            this.csJ = null;
        }
    }
}

