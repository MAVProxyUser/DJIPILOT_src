package com.dji.industry.pilot.flightbase.map;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.domain.model.Location2D;
import com.dji.industry.pilot.domain.model.Location3D;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate;
import dji.common.flightcontroller.adsb.AirSenseAirplaneState;
import io.reactivex.Observable;

public interface MapPanelContrast {
    public interface Presenter extends BasePresenter {
        Observable adG();

        Observable aeo();

        MapDelegate axL();

        void axM();

        boolean axN();

        void axO();

        boolean axP();

        boolean axQ();

        void dL(boolean arg1);
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwwwwwwwwww(Location2D arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AirSenseAirplaneState[] arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Location3D arg1, float arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapDelegate arg1);

        MapDelegate axL();

        void axR();

        void dL(boolean arg1);

        void dM(boolean arg1);
    }

}

