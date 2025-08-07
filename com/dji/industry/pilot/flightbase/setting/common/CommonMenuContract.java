package com.dji.industry.pilot.flightbase.setting.common;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import dji.common.flightcontroller.flyzone.CustomUnlockZone;
import dji.common.flightcontroller.flyzone.FlyZoneInformation;
import io.reactivex.Observable;
import java.util.List;

public interface CommonMenuContract {
    public interface Presenter extends BasePresenter {
        Observable Illllllllllllllllll(CameraIndex arg1);

        Observable Illlllllllllllllllll(CameraIndex arg1);

        Observable Illllllllllllllllllll(CameraIndex arg1);

        boolean Kkkkkkkkkkkkkk(CameraIndex arg1);

        String Wwwwwwwwwwwwwwwwwwwww(CameraIndex arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CustomUnlockZone arg1, boolean arg2);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlyZoneInformation arg1, boolean arg2);

        boolean Zi();

        boolean aBA();

        boolean aBB();

        List aBC();

        Observable aBp();

        Observable aBq();

        Observable aBr();

        Observable aBs();

        int aBt();

        boolean aBu();

        boolean aBv();

        int aBw();

        int aBx();

        int aBy();

        Observable aBz();

        Observable aco();

        Observable aen();

        Observable aew();

        Observable afx();

        Observable afy();

        boolean axN();

        Observable bm(boolean arg1);

        void dY(boolean arg1);

        void dZ(boolean arg1);

        void ea(boolean arg1);

        Observable f(CameraIndex arg1);

        Observable g(CameraIndex arg1);

        int getUnit();

        Observable h(CameraIndex arg1);

        void nF(int arg1);

        void nG(int arg1);

        void nH(int arg1);

        void nI(int arg1);

        void nJ(int arg1);

        Observable nK(int arg1);
    }

    public interface View extends BaseView {
        void eb(boolean arg1);
    }

}

