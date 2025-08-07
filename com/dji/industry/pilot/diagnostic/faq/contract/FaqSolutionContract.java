package com.dji.industry.pilot.diagnostic.faq.contract;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;

public interface FaqSolutionContract {
    public interface Presenter extends BasePresenter {
        void akn();

        void ako();
    }

    public interface View extends BaseView {
        void akp();

        void akq();

        void akr();
    }

}

