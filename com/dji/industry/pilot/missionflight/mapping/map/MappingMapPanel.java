package com.dji.industry.pilot.missionflight.mapping.map;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.dji.industry.pilot.flightbase.map.MapOptions.Builder;
import com.dji.industry.pilot.flightbase.map.adsb.AdsbInfoPanel;
import com.dji.industry.pilot.manualflight.map.ManualMapPanel;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.mapping.MappingActivity;
import com.dji.industry.pilot.missionflight.mapping.panel.MappingEditPanel;
import com.dji.industry.pilot.missionflight.mapping.setting.MappingSettingManager;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;

public class MappingMapPanel extends ManualMapPanel {
    private ViewState dDf;
    private MappingMapLayer dGD;
    private MissionWorkMode dro;
    MappingSettingManager fFU;
    AdsbInfoPanel mAdsbInfoPanel;
    MappingEditPanel mMappingEditPanel;

    public MappingMapPanel(Context context0) {
    }

    public MappingMapPanel(Context context0, AttributeSet attributeSet0) {
    }

    public MappingMapPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public MappingMapPanel(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    public void Wwwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public Builder bkf() {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void bki() {
    }

    private void bpX() {
    }

    private void bpY() {
    }

    private void bpZ() {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public int getLayoutResId() {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void initialize() {
        ((MappingActivity)this.getContext()).bnC().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
        super.initialize();
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void onDetachedFromWindow() {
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

