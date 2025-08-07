package com.dji.industry.pilot.missionflight.map;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.dji.industry.pilot.flightbase.map.MapOptions.Builder;
import com.dji.industry.pilot.flightbase.map.adsb.AdsbInfoPanel;
import com.dji.industry.pilot.manualflight.map.ManualMapPanel;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.waypoint.WaypointActivity;
import com.dji.industry.pilot.missionflight.waypoint.setting.WaypointSettingsManager;
import com.dji.industry.pilot.missionflight.waypoint.widget.WaypointEditPanel;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import com.dji.mapkit.core.models.DJILatLng;

public class WaypointMapPanel extends ManualMapPanel {
    private ViewState dDf;
    private WaypointMapLayer dGC;
    WaypointSettingsManager fCn;
    AdsbInfoPanel mAdsbInfoPanel;
    WaypointEditPanel mMissionEditPanel;

    public WaypointMapPanel(Context context0) {
        super(context0);
    }

    public WaypointMapPanel(Context context0, AttributeSet attributeSet0) {
    }

    public WaypointMapPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public WaypointMapPanel(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void Wwwwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public Builder bkf() {
    }

    private void bny() {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public int getLayoutResId() {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void initialize() {
        super.initialize();
        ((WaypointActivity)this.getContext()).bso().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        if(this.fvk != null) {
            this.bny();
        }
    }

    public static DJILatLng lambda$vnKqmcjPLwuGhFGCWo1z2_RfRs0(WaypointMapPanel waypointMapPanel0) {
        return waypointMapPanel0.getCenterCoordinates();
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public boolean onInterceptTouch(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void onMapProviderSwitch(Integer integer0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public boolean onTouch(View view0, MotionEvent motionEvent0) {
    }

    public void setWorkMode(MissionWorkMode missionWorkMode0) {
    }
}

