package com.dji.industry.pilot.manualflight.map;

import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.OnTouchListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import butterknife.OnClick;
import com.dji.industry.pilot.flightbase.flightinfo.FlightInfoDisplay;
import com.dji.industry.pilot.flightbase.map.MapLifeCycle;
import com.dji.industry.pilot.flightbase.map.MapOptions.Builder;
import com.dji.industry.pilot.flightbase.map.PilotMapView.OnInterceptTouchListener;
import com.dji.industry.pilot.flightbase.map.PilotMapView.OnMapClickListener;
import com.dji.industry.pilot.flightbase.map.PilotMapView;
import com.dji.industry.pilot.flightbase.map.actionbar.PilotMapActionBar;
import com.dji.industry.pilot.flightbase.map.adsb.AdsbInfoPanel;
import com.dji.industry.pilot.tracking.TrackingMapLayer;
import com.dji.industry.pilot.tracking.pinpoint.view.PinPointMapBtn;
import com.dji.industry.pilot.view.SwappableLayout.SwapListener;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerClickListener;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.hwangjr.rxbus.RxBus;

public class ManualMapPanel extends RelativeLayout implements View.OnTouchListener, MapLifeCycle, OnInterceptTouchListener, OnMapClickListener, View, SwapListener, OnMarkerClickListener {
    private ViewState dDf;
    private TrackingMapLayer dGG;
    private Object eRI;
    public static final String fvi;
    public static final String fvj;
    protected PilotMapView fvk;
    private PinPointMapBtn fvl;
    private boolean fvm;
    AdsbInfoPanel mAdsbInfoPanel;
    PilotMapActionBar mMapActionBar;
    ImageView mMinimizeToCompassIv;

    public ManualMapPanel(Context context0) {
    }

    public ManualMapPanel(Context context0, AttributeSet attributeSet0) {
    }

    public ManualMapPanel(Context context0, AttributeSet attributeSet0, int v) {
    }

    public ManualMapPanel(Context context0, AttributeSet attributeSet0, int v, int v1) {
    }

    private void Wwwwww(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.view.SwappableLayout$SwapListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    @Override  // com.dji.industry.pilot.view.SwappableLayout$SwapListener
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.PilotMapView$OnMapClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        if(ViewState.Medium == this.dDf) {
            this.bkg();
            return true;
        }
        return false;
    }

    public boolean aYa() {
    }

    private void aZl() {
        this.eRI = new Object() {
            final ManualMapPanel fvn;

            public void onMapProviderSwitch(Integer integer0) {
            }
        };
    }

    private void bh(android.view.View view0) {
    }

    protected Builder bkf() {
    }

    public void bkg() {
    }

    private void bkh() {
        if(!FlightInfoDisplay.atv() && this.dDf == ViewState.Medium) {
            this.mMinimizeToCompassIv.setVisibility(0);
            return;
        }
        this.mMinimizeToCompassIv.setVisibility(4);
    }

    protected void bki() {
    }

    protected DJILatLng getCenterCoordinates() {
        return this.fvk == null ? null : this.fvk.getCenterLocationOnScreen();
    }

    protected int getLayoutResId() {
        return 0x7F0D01A6;  // layout:manual_map_panel
    }

    protected void initialize() {
    }

    private void iu(boolean z) {
    }

    public static void lambda$NHt4RoRqGX0q4YdqFBO3NomBOH0(ManualMapPanel manualMapPanel0, android.view.View view0) {
    }

    public static void lambda$ONP5yphwhowqL5jUO9UwB2BIDRA(ManualMapPanel manualMapPanel0, boolean z) {
    }

    @Override  // android.view.ViewGroup
    protected void onAttachedToWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapLifeCycle
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapLifeCycle
    public void onDestroy() {
    }

    @Override  // android.view.ViewGroup
    protected void onDetachedFromWindow() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.PilotMapView$OnInterceptTouchListener
    public boolean onInterceptTouch(MotionEvent motionEvent0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapLifeCycle
    public void onLowMemory() {
    }

    protected void onMapProviderSwitch(Integer integer0) {
        if(this.fvk != null) {
            Bundle bundle0 = new Bundle();
            bundle0.putInt("map_type", this.fvk.getMapType());
            bundle0.putString("map_center_lock", this.fvk.getMapCenterLock().name());
            this.fvk.Wwwwwwwwwwwww(bundle0);
            this.fvk.onPause();
            this.fvk.onStop();
            this.fvk.onDestroy();
            this.removeView(this.fvk);
            this.Wwwwww(bundle0);
            this.fvk.onCreate(null);
            this.fvk.onStart();
            this.fvk.onResume();
        }
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapLifeCycle
    public void onPause() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapLifeCycle
    public void onResume() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapLifeCycle
    public void onSaveInstanceState(Bundle bundle0) {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapLifeCycle
    public void onStart() {
    }

    @Override  // com.dji.industry.pilot.flightbase.map.MapLifeCycle
    public void onStop() {
    }

    @Override  // android.view.View$OnTouchListener
    public boolean onTouch(android.view.View view0, MotionEvent motionEvent0) {
    }

    @OnClick({0x7F0A0867})  // id:minimize_to_compass
    public void onViewClick(android.view.View view0) {
        if(this.isEnabled()) {
            RxBus.aWN().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("view_state_request_compass", this);
        }
    }
}

