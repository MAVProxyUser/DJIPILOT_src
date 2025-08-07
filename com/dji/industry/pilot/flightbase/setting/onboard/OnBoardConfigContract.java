package com.dji.industry.pilot.flightbase.setting.onboard;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.data.model.IOConfigOnBoard;
import io.reactivex.Observable;

public interface OnBoardConfigContract {
    public interface Presenter extends BasePresenter {
        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard arg1);

        Observable aHW();

        Observable aHX();

        Observable aHY();

        Observable aHZ();

        Observable fe(boolean arg1);

        Observable ff(boolean arg1);

        Observable fg(boolean arg1);
    }

    public interface View extends BaseView {
        void fh(boolean arg1);

        void fi(boolean arg1);

        void fj(boolean arg1);

        void fk(boolean arg1);
    }

}

