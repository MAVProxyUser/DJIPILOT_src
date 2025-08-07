package com.dji.industry.pilot.diagnostic.hms.contract;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.diagnostic.hms.model.HmsModuleStatusViewObject;
import io.reactivex.Observable;

public interface HmsHomeContract {
    public interface Presenter extends BasePresenter {
        Observable ach();

        HmsModuleStatusViewObject[] alk();

        Observable all();

        Observable alm();

        Observable aln();

        Observable alo();
    }

    public interface View extends BaseView {
    }

}

