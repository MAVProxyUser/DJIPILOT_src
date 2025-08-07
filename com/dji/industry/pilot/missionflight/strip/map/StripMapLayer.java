package com.dji.industry.pilot.missionflight.strip.map;

import com.dji.industry.pilot.flightbase.map.layer.MapViewLayer;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.map.TouchEvent;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import com.dji.mapkit.core.models.DJILatLng;
import java.util.List;

public interface StripMapLayer extends MapViewLayer, TouchEvent, MissionChangeObserver {
    public interface MapEventListener {
        void O(int arg1, int arg2);

        void Wwwwwwwww(DJILatLng arg1);

        void Wwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void ax(List arg1);

        void brF();

        void sI(int arg1);

        void se(int arg1);
    }

    void Wwwwwwwwwwww(String arg1, boolean arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapEventListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(StripSettingManager arg1);

    void jb(boolean arg1);

    void setWorkMode(MissionWorkMode arg1);
}

