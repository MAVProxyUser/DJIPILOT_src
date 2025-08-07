package com.dji.industry.pilot.homepage.setting;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import io.reactivex.Single;

public interface HomeSettingContract {
    public interface Presenter extends BasePresenter {
        Single aTM();

        void aTN();

        boolean acg();

        boolean aeM();
    }

    public interface View extends BaseView {
        void aRG();

        void iD(String arg1);
    }

}

