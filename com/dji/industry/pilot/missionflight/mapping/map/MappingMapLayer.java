package com.dji.industry.pilot.missionflight.mapping.map;

import com.dji.industry.pilot.flightbase.map.layer.MapViewLayer;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.map.TouchEvent;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager.MissionChangeObserver;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import com.dji.mapkit.core.models.DJILatLng;

public interface MappingMapLayer extends MapViewLayer, TouchEvent, MissionChangeObserver {
    public interface MapEventListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(int arg1, DJILatLng arg2);

        void bpV();

        void sI(int arg1);
    }

    void Wwwwwwwwwwww(String arg1, boolean arg2);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapEventListener arg1);

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MappingSettingManager arg1);

    void jb(boolean arg1);

    void setWorkMode(MissionWorkMode arg1);
}

