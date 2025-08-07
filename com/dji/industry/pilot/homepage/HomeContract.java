package com.dji.industry.pilot.homepage;

import android.content.Context;
import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.AppUpgrade;
import com.dji.industry.pilot.domain.model.UpgradeRequest;
import dji.common.mission.waypoint.WaypointMissionState;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.statemachine.DJICompatibilityUpgradeManager.RequestDevice;
import io.reactivex.Observable;
import java.util.List;

public interface HomeContract {
    public interface Presenter extends BasePresenter {
        void Lllllllll(Context arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UpgradeRequest arg1, boolean arg2);

        DJIUpDeviceType aRR();

        boolean aRS();

        boolean aRT();

        void aRU();

        boolean aRV();

        boolean aRW();

        void aRX();

        void aRY();

        void aRZ();

        void aSa();

        boolean aSb();

        boolean aSc();

        boolean aSd();

        int acB();

        Observable acR();

        boolean aeM();

        boolean aea();

        boolean aex();

        boolean gO(boolean arg1);

        void gP(boolean arg1);

        void signOut();
    }

    public interface View extends BaseView {
        void Mm(List arg1);

        void Ooo(String arg1, String arg2);

        void Oooo(String arg1, String arg2);

        void Oooooo(String arg1, String arg2);

        void Wwwwwwwwwwwwww(boolean arg1, boolean arg2);

        void Wwwwwwwwwwwwwww(boolean arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, String arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AppUpgrade arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMissionState arg1, String arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RequestDevice arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, String arg2, String arg3);

        void aRA();

        void aRB();

        void aRC();

        void aRD();

        void aRG();

        void aRH();

        void aRI();

        void aRN();

        void aRO();

        void gG(boolean arg1);

        void gH(boolean arg1);

        void gI(boolean arg1);

        void gJ(boolean arg1);

        void gL(boolean arg1);

        void gM(boolean arg1);

        void gN(boolean arg1);

        void iB(String arg1);

        void iD(String arg1);
    }

}

