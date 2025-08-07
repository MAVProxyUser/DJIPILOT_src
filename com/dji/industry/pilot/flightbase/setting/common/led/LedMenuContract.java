package com.dji.industry.pilot.flightbase.setting.common.led;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import io.reactivex.Observable;

public interface LedMenuContract {
    public interface Presenter extends BasePresenter {
        Observable aBW();

        Observable aBX();

        Observable aBY();

        Observable aeW();

        Observable bn(boolean arg1);

        Observable ec(boolean arg1);

        Observable ed(boolean arg1);

        Observable ee(boolean arg1);

        Observable kO(int arg1);

        Observable kP(int arg1);
    }

    public interface View extends BaseView {
    }

}

