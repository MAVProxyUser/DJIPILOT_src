package com.dji.industry.pilot.flightbase.setting.rc.buttons;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import dji.common.remotecontroller.ProfessionalRC.ButtonConfiguration;
import io.reactivex.Observable;
import java.util.List;

public class RCButtonsContract {
    interface Presenter extends BasePresenter {
        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, short arg2);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short arg1, short arg2);

        void aJX();

        Observable aJY();

        Observable aJZ();

        Observable agV();

        Observable fd(String arg1);
    }

    interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ButtonConfiguration arg1);

        void Zzzzzzz(List arg1);

        void fA(boolean arg1);

        void hW(String arg1);
    }

}

