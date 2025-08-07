package com.dji.industry.pilot.flighthub.center;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import io.reactivex.Observable;

public interface FlightHubCenterContract {
    public interface Presenter extends BasePresenter {
        Observable aOE();

        String aOF();
    }

    public interface View extends BaseView {
    }

}

