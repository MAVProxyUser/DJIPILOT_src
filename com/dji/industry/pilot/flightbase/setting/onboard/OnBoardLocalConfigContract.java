package com.dji.industry.pilot.flightbase.setting.onboard;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.data.model.IOConfigOnBoard;
import com.dji.industry.pilot.data.model.IOStatesOnBoard;
import io.reactivex.Observable;
import java.util.List;

public interface OnBoardLocalConfigContract {
    public interface Presenter extends BasePresenter {
        Observable Kkk(Long arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOConfigOnBoard arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IOStatesOnBoard arg1);
    }

    public interface View extends BaseView {
        void Xxx(List arg1);
    }

}

