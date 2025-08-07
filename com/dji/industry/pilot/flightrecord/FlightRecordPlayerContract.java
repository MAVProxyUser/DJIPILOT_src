package com.dji.industry.pilot.flightrecord;

import com.dji.industry.pandora.uikit.mvp.BasePresenter;
import com.dji.industry.pandora.uikit.mvp.BaseView;
import com.dji.industry.pilot.flightbase.map.mapdelegate.MapDelegate;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.places.DJIPlacesClient;
import dji.fr.parse.logic.FlightRecordInfoModel;
import dji.fr.parse.model.FlightRecordDetailModel;
import dji.midware.data.config.P3.ProductType;
import java.util.ArrayList;
import java.util.List;

public interface FlightRecordPlayerContract {
    // PARTIAL FAILURE: ENUM SUGARING
    // The enumeration is rendered as-is instead of being sugared into a Java 5 enum.
    public static final class LOCK_TYPE extends Enum {
        public static final enum LOCK_TYPE LOCK;
        public static final enum LOCK_TYPE PLANE_CENTER;
        public static final enum LOCK_TYPE PLANE_YAW_CENTER;
        private static final LOCK_TYPE[] eAy;

        static {
        }

        private LOCK_TYPE(String s, int v) {
        }

        public static LOCK_TYPE valueOf(String s) {
        }

        public static LOCK_TYPE[] values() {
        }
    }

    public interface Presenter extends BasePresenter {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPlacesClient arg1);

        void aPX();

        void aPY();

        void aPZ();

        void aQa();

        void aQb();

        void axM();

        void m(int arg1, int arg2);

        void pO(int arg1);

        void setMap(MapDelegate arg1);

        void setSpeed(int arg1);

        void stopLoading();
    }

    public interface View extends BaseView {
        void Wwwwwwwwwwwwwwww(boolean arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwww(ArrayList arg1);

        void Wwwwwwwwwwwwwwwwww(ProductType arg1);

        void Wwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwww(DJILatLng arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwww(FlightRecordInfoModel arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(List arg1, List arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float arg1, boolean arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, FlightRecordInfoModel arg2, long arg3, float arg4);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(FlightRecordDetailModel arg1);

        void aPT();

        void aPU();

        void azm();

        void gd(boolean arg1);
    }

}

