package com.dji.industry.pilot.flightbase.setting.hd.sdr;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.HDInterference;
import io.reactivex.Observable;
import java.util.List;

public class SdrChannelContract {
    interface Presenter extends BasePresenter {
        boolean aFW();

        Observable aGW();

        Observable aX(boolean arg1);

        Observable abH();

        Observable abI();

        Observable abL();

        Observable abZ();

        Observable kq(int arg1);

        Observable kr(int arg1);
    }

    interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HDInterference[] arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer[] arg1, int arg2);

        void Xxxxxx(List arg1);

        void aFX();

        void eB(boolean arg1);

        void eF(boolean arg1);

        void eQ(boolean arg1);

        void oN(int arg1);
    }

}

