package com.dji.industry.pilot.flightrecord;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.data.mock.UserLevelModel;
import com.dji.industry.pilot.data.model.AircraftRecord;
import com.dji.industry.pilot.data.repository.FlightRecordRepository.CacheTime;
import com.dji.mapkit.core.places.DJIPlacesClient;
import dji.fr.parse.logic.FlightRecordInfoModel.SortByKey;
import dji.fr.parse.logic.FlightRecordInfoModel;
import java.util.List;

public interface FlightRecordContract {
    public interface Presenter extends BasePresenter {
        void Illll(List arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AircraftRecord arg1, FlightRecordInfoModel arg2, boolean arg3);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CacheTime arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlacesClient arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, SortByKey arg2, boolean arg3, boolean arg4);

        List aPA();

        void aPB();

        boolean aPC();

        void aPD();

        void aPE();

        boolean aPF();

        boolean aPG();

        void aPH();

        CacheTime afh();

        void fZ(boolean arg1);

        void ga(boolean arg1);
    }

    public interface View extends BaseView {
        void Cccccc(List arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(boolean arg1, String arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(UserLevelModel arg1);

        void i(int arg1, int arg2);

        void iw(String arg1);

        void j(int arg1, int arg2);

        void k(int arg1, int arg2);
    }

}

