package com.mapbox.mapboxsdk.annotations;

import android.graphics.PointF;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapView;
import com.mapbox.mapboxsdk.maps.MapboxMap.OnInfoWindowLongClickListener;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import java.lang.ref.WeakReference;

public class InfoWindow {
    protected WeakReference hYA;
    private float hYB;
    private float hYC;
    private float hYD;
    private float hYE;
    private PointF hYF;
    private int hYG;
    private final ViewTreeObserver.OnGlobalLayoutListener hYH;
    private WeakReference hYy;
    private WeakReference hYz;
    private boolean isVisible;

    InfoWindow(View view0, MapboxMap mapboxMap0) {
        this.hYH = new ViewTreeObserver.OnGlobalLayoutListener() {
            final InfoWindow hYI;

            @Override  // android.view.ViewTreeObserver$OnGlobalLayoutListener
            public void onGlobalLayout() {
            }
        };
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(view0, mapboxMap0);
    }

    InfoWindow(MapView mapView0, int v, MapboxMap mapboxMap0) {
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindow infoWindow0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindow infoWindow0) {
        infoWindow0.cpm();
    }

    static float Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindow infoWindow0, float f) {
    }

    static WeakReference Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindow infoWindow0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(View view0, MapboxMap mapboxMap0) {

        class com.mapbox.mapboxsdk.annotations.InfoWindow.1 implements View.OnClickListener {
            final InfoWindow hYI;

            com.mapbox.mapboxsdk.annotations.InfoWindow.1(InfoWindow infoWindow0) {
            }

            @Override  // android.view.View$OnClickListener
            public void onClick(View view0) {
            }
        }


        class com.mapbox.mapboxsdk.annotations.InfoWindow.2 implements View.OnLongClickListener {
            final InfoWindow hYI;

            com.mapbox.mapboxsdk.annotations.InfoWindow.2() {
                InfoWindow.this = infoWindow0;
                super();
            }

            @Override  // android.view.View$OnLongClickListener
            public boolean onLongClick(View view0) {
                MapboxMap mapboxMap0 = (MapboxMap)InfoWindow.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindow.this).get();
                if(mapboxMap0 != null) {
                    OnInfoWindowLongClickListener mapboxMap$OnInfoWindowLongClickListener0 = mapboxMap0.ctL();
                    if(mapboxMap$OnInfoWindowLongClickListener0 != null) {
                        mapboxMap$OnInfoWindowLongClickListener0.Wwwwwwwwwwwwwwwwwwwww(InfoWindow.this.cpo());
                    }
                }
                return true;
            }
        }

    }

    InfoWindow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
        this.hYy = new WeakReference(marker0);
        return this;
    }

    InfoWindow Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MapView mapView0, Marker marker0, LatLng latLng0, int v, int v1) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0, MapboxMap mapboxMap0, MapView mapView0) {
    }

    private void cpm() {
    }

    InfoWindow cpn() {
    }

    Marker cpo() {
    }

    void cpp() {
    }

    public View getView() {
    }

    boolean isVisible() {
    }

    public void update() {
    }
}

