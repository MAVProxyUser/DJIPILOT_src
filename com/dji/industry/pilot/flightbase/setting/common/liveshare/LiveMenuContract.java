package com.dji.industry.pilot.flightbase.setting.common.liveshare;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.data.entity.GBLiveConfig;
import com.dji.industry.pilot.domain.model.CameraIndex;
import io.reactivex.Single;

public class LiveMenuContract {
    public interface Presenter extends BasePresenter {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GBLiveConfig arg1, CameraIndex arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, CameraIndex arg2);

        void aCv();

        Single aCw();

        boolean aoI();

        void i(CameraIndex arg1);

        boolean j(CameraIndex arg1);
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, LiveShareType arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, LiveShareType arg2);

        void aCx();

        void eg(boolean arg1);

        void eh(boolean arg1);

        void ei(boolean arg1);
    }

}

