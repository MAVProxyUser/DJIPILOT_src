package com.dji.industry.pilot.upgrade2.batterybox;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.upgrade2.model.UpElement;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;
import io.reactivex.Observable;
import java.util.List;

public class BatteryBoxUpgradeContract {
    public interface Presenter extends BasePresenter {
        void Ow();

        void bGg();

        Observable bJo();

        boolean isUpgrading();

        void kS(boolean arg1);
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpElement arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel arg1);

        void bFA();

        void bFz();

        void bJm();

        void bJn();

        void cQ(List arg1);

        void ls(String arg1);

        void lt(String arg1);

        void lu(String arg1);

        void lv(String arg1);

        void lw(String arg1);
    }

}

