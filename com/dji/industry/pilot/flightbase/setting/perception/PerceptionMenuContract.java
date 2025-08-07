package com.dji.industry.pilot.flightbase.setting.perception;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.FeatureState;
import io.reactivex.Observable;

public interface PerceptionMenuContract {
    public interface Presenter extends BasePresenter {
        Observable aHj();

        Observable aIN();

        Observable aIO();

        Observable afU();

        Observable afW();

        Observable afX();

        Observable afY();

        Observable aga();

        Observable agc();

        Observable bA(boolean arg1);

        Observable bB(boolean arg1);

        Observable bw(boolean arg1);

        Observable bx(boolean arg1);

        Observable by(boolean arg1);

        Observable bz(boolean arg1);

        Observable eR(boolean arg1);

        Observable fq(boolean arg1);

        Observable fr(boolean arg1);
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FeatureState arg1);

        void eY(boolean arg1);

        void eZ(boolean arg1);

        void fa(boolean arg1);

        void fs(boolean arg1);

        void ft(boolean arg1);

        void fu(boolean arg1);
    }

}

