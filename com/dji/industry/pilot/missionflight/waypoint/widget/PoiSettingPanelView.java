package com.dji.industry.pilot.missionflight.waypoint.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.dji.industry.pandora.uikit.widget.CustomizedLayout;
import com.dji.industry.pilot.missionflight.waypoint.setting.model.Poi;
import com.dji.mapkit.core.utils.DJIGpsUtils;

public class PoiSettingPanelView extends CustomizedLayout {
    public interface OnPoiLocationChangeListener {
        void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Poi arg1);
    }

    private final Poi fTU;
    private OnPoiLocationChangeListener fYP;
    MissionEditCoordinateView mPoiLocationView;

    public PoiSettingPanelView(Context context0) {
    }

    public PoiSettingPanelView(Context context0, AttributeSet attributeSet0) {
    }

    public PoiSettingPanelView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private void Wwww(double f, double f1) {
        this.fTU.setLatitude(f);
        this.fTU.setLongitude(f1);
        if(this.fYP != null && (DJIGpsUtils.Wwwwwwwwwwwwwwwwww(f, f1))) {
            this.fYP.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.fTU);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Poi poi0) {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CustomizedLayout
    public int getLayoutId() {
    }

    private void initListeners() {
    }

    @Override  // com.dji.industry.pandora.uikit.widget.CustomizedLayout
    public void initialize() {
    }

    public static void lambda$gyulQI192QxcmMfDQn1OuWcD1R0(PoiSettingPanelView poiSettingPanelView0, double f, double f1) {
        poiSettingPanelView0.Wwww(f, f1);
    }

    public void setOnPoiLocationChangeListener(OnPoiLocationChangeListener poiSettingPanelView$OnPoiLocationChangeListener0) {
    }
}

