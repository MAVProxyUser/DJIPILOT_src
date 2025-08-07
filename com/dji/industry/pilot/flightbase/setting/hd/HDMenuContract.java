package com.dji.industry.pilot.flightbase.setting.hd;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.CameraIndex;
import com.dji.industry.pilot.domain.model.CommonPosition;
import com.dji.industry.pilot.domain.model.SecondaryVideoOutputPort;
import io.reactivex.Observable;
import java.util.List;

public interface HDMenuContract {
    public interface Presenter extends BasePresenter {
        String Ccccccc(CameraIndex arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwww(CameraIndex arg1, boolean arg2);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(CameraIndex arg1, int arg2);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, int arg2);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition arg1);

        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CommonPosition arg1, int arg2);

        Observable aFS();

        List aFT();

        Observable aFU();

        boolean aFV();

        boolean aFW();

        Observable aX(boolean arg1);

        Observable abH();

        Observable abI();

        Observable ahc();

        Observable ahd();

        Observable ahe();

        Observable bE(boolean arg1);

        Observable bH(boolean arg1);

        Observable bI(boolean arg1);

        void eA(boolean arg1);

        boolean isLteUsing();

        Observable kq(int arg1);

        Observable kr(int arg1);

        Observable oA(int arg1);

        Observable oB(int arg1);

        void oC(int arg1);

        Observable oz(int arg1);
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SecondaryVideoOutputPort[] arg1, SecondaryVideoOutputPort arg2);

        void aFX();

        void aFY();

        void eB(boolean arg1);

        void eC(boolean arg1);

        void eD(boolean arg1);

        void eE(boolean arg1);

        void eF(boolean arg1);

        void eG(boolean arg1);

        void eH(boolean arg1);

        void eI(boolean arg1);

        void hB(String arg1);

        void oD(int arg1);

        void oE(int arg1);
    }

}

