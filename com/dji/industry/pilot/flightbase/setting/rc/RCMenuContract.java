package com.dji.industry.pilot.flightbase.setting.rc;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.MasterSlaverVersion;
import com.dji.industry.pilot.domain.model.RcMasterSlaverState;
import com.dji.industry.pilot.domain.model.RemoteControllerMode;
import io.reactivex.Observable;

public interface RCMenuContract {
    public interface Presenter extends BasePresenter {
        Observable Wwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short arg1, short arg2);

        boolean aDt();

        Observable aIY();

        Observable aIZ();

        Observable aJa();

        Observable aJb();

        Observable aJc();

        Observable aJd();

        Observable aJe();

        boolean aJf();

        boolean aJg();

        boolean aJh();

        boolean aJi();

        boolean aJj();

        void aJk();

        String aJl();

        boolean acg();

        Observable agD();

        Observable agF();

        Observable agL();

        Observable agO();

        Observable agm();

        Observable agn();

        Observable ago();

        Observable agp();

        Observable agq();

        Observable ahb();

        boolean aow();

        Observable asi();

        Observable fa(String arg1);

        String getDisplayName();

        Observable hE(String arg1);

        Observable hF(String arg1);

        Observable mL(int arg1);
    }

    public interface View extends BaseView {
        public static final int eig;
        public static final int eih;
        public static final int eii;

        void Wwwwwwwwwwwwwwwwww(boolean arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwwwwwwww(RemoteControllerMode arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(short arg1, short arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RcMasterSlaverState arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, MasterSlaverVersion arg2);

        void aJm();

        void aJn();

        void aJo();

        void aJp();

        void aJq();

        void aJr();

        void fx(boolean arg1);

        void fy(boolean arg1);

        void fz(boolean arg1);

        void hG(String arg1);

        void hH(String arg1);

        void n(CameraIndex arg1);

        void oX(int arg1);

        void oY(int arg1);

        void oZ(int arg1);
    }

}

