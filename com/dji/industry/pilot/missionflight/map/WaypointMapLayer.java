package com.dji.industry.pilot.missionflight.map;

import com.dji.industry.pilot.flightbase.map.layer.MapViewLayer;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.HeadingModeChangeEvent;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Poi;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Point;
import com.dji.mapkit.core.models.DJILatLng;
import java.util.List;

public interface WaypointMapLayer extends MapViewLayer, TouchEvent {
    public interface MapEventListener {
        void Wwwwwwwwwwwwwww(DJILatLng arg1);

        void Wwwwwwwwwwwwwwww(DJILatLng arg1);

        void Wwwwwwwwwwwwwwwww(DJILatLng arg1);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(WaypointMapLayer arg1);

        void bnd();

        void bne();

        void bnk();

        void se(int arg1);

        void sg(int arg1);

        void sl(int arg1);

        void sm(int arg1);
    }

    public interface MapLocationCallback {
        DJILatLng getCenterLocationOnScreen();
    }

    void V(List arg1);

    void Wwwwwwwwwwwww(DJILatLng arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(String arg1, boolean arg2, boolean arg3);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapEventListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapLocationCallback arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(HeadingModeChangeEvent arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Poi arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point arg1);

    void bnb();

    void bnc();

    void bnh();

    void bnj();

    void iN(boolean arg1);

    void iP(boolean arg1);

    void setWorkMode(MissionWorkMode arg1);

    void si(int arg1);

    void sj(int arg1);

    void sk(int arg1);
}

