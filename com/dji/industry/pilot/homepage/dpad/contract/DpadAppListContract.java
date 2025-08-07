package com.dji.industry.pilot.homepage.dpad.contract;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import io.reactivex.Observable;

public interface DpadAppListContract {
    public interface Presenter extends BasePresenter {
        Observable aSE();
    }

    public interface View extends BaseView {
    }

}

