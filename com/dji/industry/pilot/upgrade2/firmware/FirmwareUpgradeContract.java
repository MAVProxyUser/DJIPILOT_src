package com.dji.industry.pilot.upgrade2.firmware;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;
import dji.upgrade.component.firmware.model.ComponentType;
import io.reactivex.Single;
import java.util.List;

public class FirmwareUpgradeContract {
    public interface Presenter extends BasePresenter {
        void Ow();

        void bGg();

        boolean bLT();

        boolean isUpgrading();

        void kS(boolean arg1);
    }

    public interface View extends BaseView {
        Single Kkkkkkkkkkkkkkkkkkkkkkkkk(String arg1, String arg2, String arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ComponentType arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel arg1);

        void bFA();

        void bJm();

        void bJn();

        void cX(List arg1);

        void cY(List arg1);

        void lH(String arg1);

        void lI(String arg1);

        void lJ(String arg1);

        void lc(String arg1);

        void lu(String arg1);

        void lv(String arg1);
    }

}

