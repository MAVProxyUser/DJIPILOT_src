package com.dji.industry.pilot.login;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import io.reactivex.Observable;

public interface LoginContract {
    public interface Presenter extends BasePresenter {
        Observable aXh();

        String getCountryCode();

        boolean je(String arg1);
    }

    public interface View extends BaseView {
    }

}

