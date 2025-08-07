package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import butterknife.ButterKnife;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;
import com.dji.mapkit.core.maps.DJIMap.MapType;

public class MapTypePopup extends BasePopupWindow {
    public interface OnMapTypeChangeListener {
        void onTypeChange(MapType arg1);
    }

    private final OnMapTypeChangeListener fVL;

    public MapTypePopup(Context context0, OnMapTypeChangeListener mapTypePopup$OnMapTypeChangeListener0) {
        super(context0);
        this.fVL = mapTypePopup$OnMapTypeChangeListener0;
        View view0 = LayoutInflater.from(context0).inflate(0x7F0D01FC, null);  // layout:mission_map_type_popup_layout
        ButterKnife.bind(this, view0);
        this.setContentView(view0);
    }

    void onNormalTypeSelected() {
    }

    void onSatelliteTypeSelected() {
    }
}

