package com.dji.industry.pilot.flighthub;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import io.reactivex.Single;

public interface MyTeamContract {
    public interface Presenter extends BasePresenter {
        Single aOw();

        Single kR(int arg1);
    }

    public interface View extends BaseView {
    }

}

