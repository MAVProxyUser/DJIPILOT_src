package com.dji.industry.pilot.flightbase.map.actionbar;

import android.content.Context;
import com.dji.industry.pandora.uikit.dialog.BasePopupWindow;

public class MapTypePopup extends BasePopupWindow {
    public interface OnMapTypeChangeListener {
        void onTypeChange(int arg1);
    }

    private final OnMapTypeChangeListener dGR;

    public MapTypePopup(Context context0, OnMapTypeChangeListener mapTypePopup$OnMapTypeChangeListener0) {
    }

    void onNormalTypeSelected() {
    }

    void onSatelliteTypeSelected() {
    }
}

