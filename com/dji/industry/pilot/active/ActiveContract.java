package com.dji.industry.pilot.active;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import io.reactivex.Single;

public interface ActiveContract {
    public interface Presenter extends BasePresenter {
        void O000000(String arg1, String arg2);

        void Um();

        Single Un();

        void Wwwwwwwwwwwwwwwwwwwwwwww(String arg1, String arg2, String arg3);
    }

    public interface View extends BaseView {
        void O0000000(String arg1, String arg2);

        void Wwwwwwwwwwwwww(int arg1, String arg2);

        void aA(boolean arg1);
    }

}

