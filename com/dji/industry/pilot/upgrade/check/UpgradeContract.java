package com.dji.industry.pilot.upgrade.check;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import dji.dbox.upgrade.p4.constants.DJIUpDeviceType;
import dji.dbox.upgrade.p4.model.DJIUpStatus;
import dji.dbox.upgrade.p4.statemachine.DJIUpgradeP4Manager;
import dji.midware.data.config.Dpad.DpadProductType;
import io.reactivex.Observable;

public interface UpgradeContract {
    public interface Presenter extends BasePresenter {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType arg1);

        boolean acr();

        Observable agX();

        Observable bD(boolean arg1);

        Observable bGc();

        DJIUpDeviceType bGd();

        boolean bGe();

        void bGf();

        void bGg();

        DJIUpStatus bGh();

        Observable bGi();

        Observable bGj();

        DJIUpgradeP4Manager bGk();

        boolean bGl();

        String bGm();

        DpadProductType bGn();

        boolean bGo();

        boolean bGp();

        boolean bGq();

        boolean bGr();

        Observable bGs();

        boolean bGt();

        boolean bGu();

        boolean bGv();

        void bGw();

        boolean isConnected();

        Observable kD(boolean arg1);

        Observable kE(boolean arg1);

        void kF(boolean arg1);

        void saveLog(String arg1, String arg2);
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, long arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIUpDeviceType arg1, DpadProductType arg2);

        void bFA();

        void bFB();

        void bFD();

        void bFE();

        void bFH();

        void bFI();

        void bFJ();

        void bFK();

        void bFS();

        void bFT();

        void bFU();

        void bFy();

        void bFz();

        void kA(boolean arg1);

        void kP(String arg1);

        void kQ(String arg1);

        void kR(String arg1);

        void kT(String arg1);

        void kU(String arg1);

        void kV(String arg1);

        void kz(boolean arg1);

        void vZ(int arg1);

        void wa(int arg1);

        void wb(int arg1);

        void wd(int arg1);
    }

}

