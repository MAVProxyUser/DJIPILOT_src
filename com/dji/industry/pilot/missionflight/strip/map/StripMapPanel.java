package com.dji.industry.pilot.missionflight.strip.map;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.dji.industry.pilot.flightbase.map.MapOptions.Builder;
import com.dji.industry.pilot.flightbase.map.adsb.AdsbInfoPanel;
import com.dji.industry.pilot.manualflight.map.ManualMapPanel;
import com.dji.industry.pilot.missionflight.common.MissionWorkMode;
import com.dji.industry.pilot.missionflight.strip.StripActivity;
import com.dji.industry.pilot.missionflight.strip.panel.StripEditPanel;
import com.dji.industry.pilot.missionflight.strip.setting.StripSettingManager;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;

public class StripMapPanel extends ManualMapPanel {
    private ViewState dDf;
    private StripMapLayer dGE;
    private MissionWorkMode dro;
    StripSettingManager fJX;
    AdsbInfoPanel mAdsbInfoPanel;
    StripEditPanel mStripEditPanel;

    public StripMapPanel(Context context0) {
    }

    public StripMapPanel(Context context0, AttributeSet attributeSet0) {
    }

    public StripMapPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public StripMapPanel(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
    }

    public void Wwwwwwwwwwww(String s, boolean z) {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
        super.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(swappableLayout$ViewState0);
        this.dDf = swappableLayout$ViewState0;
        int v = 0;
        boolean z = swappableLayout$ViewState0 == ViewState.Maximal;
        StripEditPanel stripEditPanel0 = this.mStripEditPanel;
        if(!z) {
            v = 8;
        }
        stripEditPanel0.setVisibility(v);
        StripMapLayer stripMapLayer0 = this.dGE;
        if(stripMapLayer0 != null) {
            stripMapLayer0.jb(z);
        }
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public Builder bkf() {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void bki() {
    }

    private void bpY() {
    }

    private void bpZ() {
    }

    private void brH() {
        if(this.fvk == null) {
            return;
        }
        this.dGE = this.fvk.getStripMapLayer();
        MapEventListener stripMapLayer$MapEventListener0 = this.fJX.brM();
        this.dGE.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(stripMapLayer$MapEventListener0);
        MissionWorkMode missionWorkMode0 = this.dro;
        if(missionWorkMode0 != null) {
            this.dGE.setWorkMode(missionWorkMode0);
        }
        this.fvk.setOnInterceptListener(this);
        this.fvk.setOnTouchListener(this);
        this.fvk.getDroneFlyLayer().ayu();
        this.bpY();
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public int getLayoutResId() {
    }

    @Override  // com.dji.industry.pilot.manualflight.map.ManualMapPanel
    public void initialize() {
        ((StripActivity)this.getContext()).brg().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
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

