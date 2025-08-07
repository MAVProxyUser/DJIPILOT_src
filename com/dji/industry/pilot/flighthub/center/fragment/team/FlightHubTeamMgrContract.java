package com.dji.industry.pilot.flighthub.center.fragment.team;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.flighthub.center.fragment.team.model.JsTeamModel;
import io.reactivex.Observable;

public interface FlightHubTeamMgrContract {
    public interface Presenter extends BasePresenter {
        boolean aOR();

        Observable aOS();

        Observable pI(int arg1);
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(JsTeamModel arg1, String arg2);

        void aPf();

        void hideLoadingDialog();

        void showLoadingDialog();
    }

}

