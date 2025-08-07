package com.dji.industry.pilot.flightbase.map;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.dji.industry.pandora.function.Consumer;
import com.dji.industry.pandora.utils.CollectionUtil;
import com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer.MapCenterLock;
import com.dji.industry.pilot.flightbase.map.layer.DroneFlyLayer;
import com.dji.industry.pilot.flightbase.map.layer.FlyZoneLayer;
import com.dji.industry.pilot.flightbase.map.layer.MapTileLayer;
import com.dji.industry.pilot.flightbase.map.layer.MapViewLayer;
import com.dji.industry.pilot.flightbase.map.layer.MyLocationLayer;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager.PrivacyRequestType;
import com.dji.industry.pilot.gdpr.PrivacyAuthManager;
import com.dji.industry.pilot.missionflight.map.WaypointMapLayer;
import com.dji.industry.pilot.missionflight.mapping.map.MappingMapLayer;
import com.dji.industry.pilot.missionflight.strip.map.StripMapLayer;
import com.dji.industry.pilot.tracking.TrackingMapLayer;
import com.dji.industry.pilot.view.SwappableLayout.ViewState;
import com.dji.mapkit.core.maps.DJIMap.OnMapClickListener;
import com.dji.mapkit.core.maps.DJIMap.OnMarkerClickListener;
import com.dji.mapkit.core.maps.DJIMap;
import com.dji.mapkit.core.maps.DJIMapView.OnDJIMapReadyCallback;
import com.dji.mapkit.core.maps.DJIMapView;
import com.dji.mapkit.core.maps.DJIUiSettings;
import com.dji.mapkit.core.models.DJICameraPosition;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import com.tbruyelle.rxpermissions2.RxPermissions;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;

public class PilotMapView extends DJIMapView implements MapLifeCycle, OnMapClickListener, OnMarkerClickListener {
    public interface OnInterceptTouchListener {
        boolean onInterceptTouch(MotionEvent arg1);
    }

    public interface com.dji.industry.pilot.flightbase.map.PilotMapView.OnMapClickListener {
        boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJILatLng arg1);
    }

    private static final String TAG;
    private Disposable csu;
    protected DJIMap dAa;
    private ViewState dDf;
    protected MyLocationLayer dGA;
    protected MapViewLayer dGB;
    protected WaypointMapLayer dGC;
    protected MappingMapLayer dGD;
    protected StripMapLayer dGE;
    protected MapTileLayer dGF;
    protected TrackingMapLayer dGG;
    protected final List dGH;
    protected final List dGI;
    protected com.dji.industry.pilot.flightbase.map.PilotMapView.OnMapClickListener dGJ;
    protected OnMarkerClickListener dGK;
    protected OnInterceptTouchListener dGL;
    private DJIUiSettings dGM;
    private boolean dGN;
    private int dGa;
    private static final String dGw;
    protected MapOptions dGx;
    protected DroneFlyLayer dGy;
    protected FlyZoneLayer dGz;

    public PilotMapView(Activity activity0, MapOptions mapOptions0, Bundle bundle0) {
    }

    public PilotMapView(Context context0) {
    }

    public PilotMapView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.dGH = new ArrayList();
        this.dGI = new ArrayList();
        this.dDf = ViewState.Medium;
    }

    public PilotMapView(Context context0, AttributeSet attributeSet0, int v) {
    }

    private static boolean Illl(Boolean boolean0) throws Exception {
    }

    private void Illll(Boolean boolean0) throws Exception {
    }

    public void Wwwwwwwwwwwww(Bundle bundle0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ViewState swappableLayout$ViewState0) {
        this.dDf = swappableLayout$ViewState0;
        if(swappableLayout$ViewState0 == ViewState.Maximal) {
            DroneFlyLayer droneFlyLayer0 = this.dGy;
            if(droneFlyLayer0 != null) {
                droneFlyLayer0.setMapCenterLock(MapCenterLock.NONE);
                return;
            }
        }
        else if(swappableLayout$ViewState0 == ViewState.Medium) {
            DroneFlyLayer droneFlyLayer1 = this.dGy;
            if(droneFlyLayer1 != null) {
                droneFlyLayer1.setMapCenterLock(MapCenterLock.AIRCRAFT);
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, MapViewLayer mapViewLayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Consumer consumer0) {
        CollectionUtil.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.dGH, consumer0);
    }

    private ObservableSource Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(RxPermissions rxPermissions0, String[] arr_s, Boolean boolean0) throws Exception {
        return rxPermissions0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Activity)this.getContext()), arr_s);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Bundle bundle0, MapViewLayer mapViewLayer0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMap dJIMap0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMap dJIMap0, MapViewLayer mapViewLayer0) {
        mapViewLayer0.onDJIMapReady(dJIMap0);
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMap dJIMap0, OnDJIMapReadyCallback dJIMapView$OnDJIMapReadyCallback0) {
        dJIMapView$OnDJIMapReadyCallback0.onDJIMapReady(dJIMap0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition dJICameraPosition0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Activity activity0, MapOptions mapOptions0, Bundle bundle0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapViewLayer mapViewLayer0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMapView
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnDJIMapReadyCallback dJIMapView$OnDJIMapReadyCallback0) {
        DJIMap dJIMap0 = this.dAa;
        if(dJIMap0 != null) {
            dJIMapView$OnDJIMapReadyCallback0.onDJIMapReady(dJIMap0);
            return;
        }
        this.dGI.add(dJIMapView$OnDJIMapReadyCallback0);
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap$OnMarkerClickListener
    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    private void ab(View view0) {
    }

    private void ayb() {
    }

    private void ayc() {
    }

    private void ayd() {
        PrivacyAuthManager.getInstance().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.getContext(), PrivacyRequestType.ManualFlight);
    }

    private void aye() {
    }

    private void ayf() {
    }

    public DJILatLng getCenterLocationOnScreen() {
    }

    public DroneFlyLayer getDroneFlyLayer() {
        return this.dGy;
    }

    public MapCenterLock getMapCenterLock() {
        return this.dGy == null ? MapCenterLock.NONE : this.dGy.getMapCenterLock();
    }

    public int getMapType() {
    }

    public MappingMapLayer getMappingMapLayer() {
    }

    public int getProvider() {
        return this.dGx == null ? 3 : this.dGx.axF().getProvider();
    }

    public StripMapLayer getStripMapLayer() {
    }

    public TrackingMapLayer getTrackingMapLayer() {
    }

    public WaypointMapLayer getWaypointMapLayer() {
    }

    public static void lambda$--Zma9rzcawZ3dtrUyGIZlyvbIM(DJIMap dJIMap0, MapViewLayer mapViewLayer0) {
    }

    public static void lambda$OlHf25XL7tVQpmyU0Kv57R-VUBo(PilotMapView pilotMapView0, DJIMap dJIMap0) {
        pilotMapView0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMap0);
    }

    public static ObservableSource lambda$VDoA8Ga3E4L0sil7IFy2SxKuVY8(PilotMapView pilotMapView0, RxPermissions rxPermissions0, String[] arr_s, Boolean boolean0) {
    }

    public static void lambda$ZWKx39wTueDHRWH8A_3lwan-CqQ(Bundle bundle0, MapViewLayer mapViewLayer0) {
    }

    public static void lambda$dmJmXzQxg8XKSe0mDXrdFUyh5eg(PilotMapView pilotMapView0, Bundle bundle0, MapViewLayer mapViewLayer0) {
    }

    public static void lambda$geZHqk2pbRFKPiHn71gP9zl0LNU(PilotMapView pilotMapView0, Boolean boolean0) {
        pilotMapView0.Illll(boolean0);
    }

    public static void lambda$kj5zVv-8mLKmu8VFHEpWFaFhW2w(PilotMapView pilotMapView0) {
    }

    public static void lambda$myKFQugiVoo4RsAyozDe-Sc_Yr0(PilotMapView pilotMapView0, DJICameraPosition dJICameraPosition0) {
    }

    public static boolean lambda$tEAuxvaNrPboRPdy5SG5-7rUpdM(Boolean boolean0) {
    }

    public static void lambda$wkaQT33-dj-TwJBGHeEeAwD3eow(PilotMapView pilotMapView0, View view0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMapView, com.dji.industry.pilot.flightbase.map.MapLifeCycle
    public void onCreate(Bundle bundle0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMapView, com.dji.industry.pilot.flightbase.map.MapLifeCycle
    public void onDestroy() {
    }

    @Override  // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        OnInterceptTouchListener pilotMapView$OnInterceptTouchListener0 = this.dGL;
        return pilotMapView$OnInterceptTouchListener0 == null ? super.onInterceptTouchEvent(motionEvent0) : pilotMapView$OnInterceptTouchListener0.onInterceptTouch(motionEvent0);
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap$OnMapClickListener
    public void onMapClick(DJILatLng dJILatLng0) {
    }

    public void onShowFlyZoneLayer(Boolean boolean0) {
    }

    public void onShowRouteChanged(Boolean boolean0) {
    }

    @Subscribe(tags = {@Tag("tag_pilot_map_hd_enable")}, thread = EventThread.MAIN_THREAD)
    public void onSwitchHdMapEnable(Boolean boolean0) {
        MapTileLayer mapTileLayer0 = this.dGF;
        if(mapTileLayer0 != null) {
            mapTileLayer0.dQ(boolean0.booleanValue());
        }
    }

    @Subscribe(tags = {@Tag("tag_pilot_map_switch_type")}, thread = EventThread.MAIN_THREAD)
    public void onSwitchMapType(Integer integer0) {
        if(this.dAa != null && this.dGa != ((int)integer0)) {
            this.dAa.setMapType(integer0.intValue());
            this.dGa = (int)integer0;
            MapTileLayer mapTileLayer0 = this.dGF;
            if(mapTileLayer0 != null) {
                mapTileLayer0.setMapType(this.dGa);
            }
        }
    }

    public void onSwitchRotation(Boolean boolean0) {
    }

    public void setMapCenterLock(MapCenterLock droneFlyLayer$MapCenterLock0) {
    }

    public void setOnInterceptListener(OnInterceptTouchListener pilotMapView$OnInterceptTouchListener0) {
        this.dGL = pilotMapView$OnInterceptTouchListener0;
    }

    public void setOnMapClickListener(com.dji.industry.pilot.flightbase.map.PilotMapView.OnMapClickListener pilotMapView$OnMapClickListener0) {
    }

    public void setOnMarkerClickListener(OnMarkerClickListener dJIMap$OnMarkerClickListener0) {
    }

    private void setRotateGesturesEnabled(boolean z) {
    }
}

