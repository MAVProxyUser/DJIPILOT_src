package com.dji.industry.pilot.flightbase.setting.rc.masterslaver;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.RcMasterSlaverState;
import io.reactivex.Observable;

public interface RCDetailsContract {
    public interface Presenter extends BasePresenter {
        Observable Zs();
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcMasterSlaverState arg1);
    }

}

