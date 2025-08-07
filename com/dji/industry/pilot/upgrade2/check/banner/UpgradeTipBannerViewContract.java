package com.dji.industry.pilot.upgrade2.check.banner;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.upgrade2.model.UpgradeViewModel;
import dji.upgrade.component.firmware.model.ComponentType;
import java.util.List;

public interface UpgradeTipBannerViewContract {
    public interface Presenter extends BasePresenter {
        List bJQ();

        ComponentType bJT();
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeViewModel arg1);
    }

}

