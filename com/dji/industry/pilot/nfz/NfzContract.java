package com.dji.industry.pilot.nfz;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import io.reactivex.Observable;

public class NfzContract {
    public interface Presenter extends BasePresenter {
        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone arg1, boolean arg2);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation arg1, boolean arg2);

        Observable aBz();

        Observable afD();

        Observable afw();

        Observable afx();

        Observable afy();

        Observable bwZ();

        Observable bxa();

        Observable bxb();

        Observable bxc();

        Observable bxd();

        String cf(Object arg1);

        boolean isConnected();

        boolean isFlying();
    }

    public interface View extends BaseView {
    }

}

