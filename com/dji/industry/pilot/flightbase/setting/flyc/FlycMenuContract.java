package com.dji.industry.pilot.flightbase.setting.flyc;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.AircraftModel;
import com.dji.industry.pilot.domain.model.FeatureState;
import com.dji.industry.pilot.domain.model.Location2D;
import io.reactivex.Observable;
import java.util.List;

public interface FlycMenuContract {
    public interface Presenter extends BasePresenter {
        Observable Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location2D arg1);

        Observable aDm();

        Observable aDn();

        Observable aDo();

        boolean aDp();

        boolean aDq();

        boolean aDr();

        Observable aDs();

        boolean aDt();

        List aDu();

        AircraftModel acj();

        boolean acq();

        boolean acs();

        Observable adi();

        Observable adj();

        Observable adk();

        Observable adl();

        Observable adn();

        Observable adr();

        Observable aee();

        Observable aeh();

        Observable aei();

        Observable agw();

        boolean aot();

        boolean aou();

        boolean aov();

        Observable bb(boolean arg1);

        Observable bc(boolean arg1);

        Observable bd(boolean arg1);

        Observable bf(boolean arg1);

        Observable bj(boolean arg1);

        boolean isRTKSupported();

        Observable kG(int arg1);

        Observable kH(int arg1);

        Observable kI(int arg1);

        Observable kJ(int arg1);

        Observable nP(int arg1);

        Observable nQ(int arg1);

        Observable nR(int arg1);
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureState arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureState arg1);

        void en(boolean arg1);

        void eo(boolean arg1);

        void ep(boolean arg1);

        void mP(int arg1);

        void nS(int arg1);

        void nT(int arg1);

        void nU(int arg1);

        void nV(int arg1);

        void nW(int arg1);

        void nX(int arg1);

        void nY(int arg1);
    }

}

