package com.dji.industry.pilot.upgrade.rollback;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpListElement;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeP4Manager;
import io.reactivex.Observable;
import java.util.List;

public interface RollBackContract {
    public interface Presenter extends BasePresenter {
        boolean Gb();

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement arg1);

        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement arg1);

        String ajI();

        DJIUpDeviceType bGd();

        Observable bGj();

        DJIUpgradeP4Manager bGk();

        boolean bGl();

        String bGm();

        boolean bGo();

        boolean bIA();

        boolean bIB();

        boolean bIC();

        boolean bID();

        boolean bIE();

        Observable bIF();

        boolean bIG();

        DJIUpStatus bIx();

        boolean bIy();

        String bIz();

        boolean isConnected();

        boolean isUpgrading();

        void saveLog(String arg1, String arg2);
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwww(boolean arg1, String arg2);

        void Wwwwwwwwwwwwwwwwwwwwww(boolean arg1, String arg2);

        void Wwwwwwwwwwwwwwwwwwwwwww(boolean arg1, String arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpListElement arg1);

        void aWY();

        void bFA();

        void bFD();

        void bFE();

        void bFH();

        void bFK();

        void bFz();

        void bHv();

        void bIc();

        void cI(List arg1);

        void cJ(List arg1);

        void cL(List arg1);

        void kM(boolean arg1);

        void kN(boolean arg1);

        void kO(boolean arg1);

        void kP(boolean arg1);

        void kQ(String arg1);

        void kR(String arg1);

        void kT(String arg1);

        void kU(String arg1);

        void kV(String arg1);

        void li(String arg1);

        void lj(String arg1);

        void vZ(int arg1);

        void wd(int arg1);
    }

}

