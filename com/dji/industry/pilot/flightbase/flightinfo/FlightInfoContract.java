package com.dji.industry.pilot.flightbase.flightinfo;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import io.reactivex.Observable;

public interface FlightInfoContract {
    public interface Presenter extends BasePresenter {
        Observable afL();
    }

    public interface View extends BaseView {
        void Ll(float arg1);

        void Lll(float arg1);

        void Llll(float arg1);

        void Uuuuuuuuuuuu(float arg1);
    }

}

