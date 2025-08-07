package com.dji.industry.pilot.flightbase.liveshare.videoinfo;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;

public interface LiveVideoInfoContract {
    public interface Presenter extends BasePresenter {
    }

    public interface View extends BaseView {
        void ds(boolean arg1);

        void gQ(String arg1);

        void gR(String arg1);

        void gS(String arg1);

        void gT(String arg1);

        void gU(String arg1);
    }

}

