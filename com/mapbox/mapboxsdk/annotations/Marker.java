package com.mapbox.mapboxsdk.annotations;

import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap;

public class Marker extends Annotation {
    private InfoWindow hYJ;
    private boolean hYK;
    private int hYL;
    private int hYM;
    private Icon hYl;
    private String iconId;
    private LatLng position;
    private String snippet;
    private String title;

    Marker() {
    }

    public Marker(BaseMarkerOptions baseMarkerOptions0) {
        this(baseMarkerOptions0.position, baseMarkerOptions0.hYl, baseMarkerOptions0.title, baseMarkerOptions0.snippet);
    }

    Marker(LatLng latLng0, Icon icon0, String s, String s1) {
    }

    public void AF(int v) {
    }

    public void AG(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Icon icon0) {
    }

    private InfoWindow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapView mapView0) {
    }

    private InfoWindow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindow infoWindow0, MapView mapView0) {
    }

    public InfoWindow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapboxMap mapboxMap0, MapView mapView0) {
    }

    public LatLng cpq() {
    }

    public Icon cpr() {
    }

    public InfoWindow cps() {
    }

    private void cpt() {
        if((this.isInfoWindowShown()) && this.hYk != null && this.gZy != null && this.gZy.ctI() == null) {
            InfoWindow infoWindow0 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.hYk);
            if(this.hYk.getContext() != null) {
                infoWindow0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this, this.gZy, this.hYk);
            }
            MapboxMap mapboxMap0 = this.getMapboxMap();
            if(mapboxMap0 != null) {
                mapboxMap0.Wwwwwwwwwwwwwwwwwwwwwwwwww(this);
            }
            infoWindow0.cpp();
        }
    }

    public String getSnippet() {
        return this.snippet;
    }

    public String getTitle() {
    }

    public void hideInfoWindow() {
    }

    public boolean isInfoWindowShown() {
    }

    public void setSnippet(String s) {
    }

    public void setTitle(String s) {
    }

    @Override
    public String toString() {
    }
}

