package com.mapbox.mapboxsdk.location;

import com.mapbox.mapboxsdk.geometry.LatLng;
import com.mapbox.mapboxsdk.maps.MapboxMap;
import com.mapbox.mapboxsdk.maps.Style;
import java.util.Set;

final class LocationLayerController {
    private static final String TAG;
    private final MapboxMap gZy;
    private LocationComponentOptions ibF;
    private final AnimationsValueChangeListener ibL;
    private final AnimationsValueChangeListener ibM;
    private final AnimationsValueChangeListener ibN;
    private final boolean icj;
    private int ieZ;
    private final LayerBitmapProvider ifa;
    private final OnRenderModeChangedListener ifb;
    private boolean ifc;
    private boolean ifd;
    private LocationComponentPositionManager ife;
    private LocationLayerRenderer iff;
    private final AnimationsValueChangeListener ifg;
    private final AnimationsValueChangeListener ifh;

    LocationLayerController(MapboxMap mapboxMap0, Style style0, LayerSourceProvider layerSourceProvider0, LayerFeatureProvider layerFeatureProvider0, LayerBitmapProvider layerBitmapProvider0, LocationComponentOptions locationComponentOptions0, OnRenderModeChangedListener onRenderModeChangedListener0, boolean z) {
    }

    void Kkkkk(double f) {
    }

    void Kkkkkk(double f) {
        this.iff.Kkkkkk(f);
    }

    private void Wwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    private void Wwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationComponentOptions locationComponentOptions0) {
    }

    static LocationComponentOptions Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationLayerController locationLayerController0) {
    }

    static LocationLayerRenderer Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LocationLayerController locationLayerController0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Style style0, LocationComponentOptions locationComponentOptions0) {
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LatLng latLng0) {
    }

    private String Zzzzzzzzz(String s, String s1) {
    }

    void br(float f) {
        this.iff.QQOOOOOOOO(Float.valueOf(f));
    }

    Set cqQ() {
    }

    boolean cqT() {
        return this.ieZ == 4;
    }

    int getRenderMode() {
        return this.ieZ;
    }

    void hide() {
    }

    boolean isHidden() {
    }

    void nh(boolean z) {
    }

    void nw(boolean z) {
    }

    void setRenderMode(int v) {
    }

    void show() {
        this.ifc = false;
        this.iff.Kkkkkkkkkkkkkkk(this.ieZ, this.ifd);
    }

    class com.mapbox.mapboxsdk.location.LocationLayerController.1 implements AnimationsValueChangeListener {
        final LocationLayerController ifi;

        com.mapbox.mapboxsdk.location.LocationLayerController.1() {
            LocationLayerController.this = locationLayerController0;
            super();
        }

        public void Wwwwwwwwwwwwwww(LatLng latLng0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
        public void el(Object object0) {
        }
    }


    class com.mapbox.mapboxsdk.location.LocationLayerController.2 implements AnimationsValueChangeListener {
        final LocationLayerController ifi;

        com.mapbox.mapboxsdk.location.LocationLayerController.2(LocationLayerController locationLayerController0) {
        }

        public void QQOOOOO(Float float0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
        public void el(Object object0) {
        }
    }


    class com.mapbox.mapboxsdk.location.LocationLayerController.3 implements AnimationsValueChangeListener {
        final LocationLayerController ifi;

        com.mapbox.mapboxsdk.location.LocationLayerController.3() {
            LocationLayerController.this = locationLayerController0;
            super();
        }

        public void QQOOOOO(Float float0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
        public void el(Object object0) {
            this.QQOOOOO(((Float)object0));
        }
    }


    class com.mapbox.mapboxsdk.location.LocationLayerController.4 implements AnimationsValueChangeListener {
        final LocationLayerController ifi;

        com.mapbox.mapboxsdk.location.LocationLayerController.4() {
            LocationLayerController.this = locationLayerController0;
            super();
        }

        public void QQOOOOO(Float float0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
        public void el(Object object0) {
            this.QQOOOOO(((Float)object0));
        }
    }


    class com.mapbox.mapboxsdk.location.LocationLayerController.5 implements AnimationsValueChangeListener {
        final LocationLayerController ifi;

        com.mapbox.mapboxsdk.location.LocationLayerController.5(LocationLayerController locationLayerController0) {
        }

        public void QQOOOOO(Float float0) {
        }

        @Override  // com.mapbox.mapboxsdk.location.MapboxAnimator$AnimationsValueChangeListener
        public void el(Object object0) {
        }
    }

}

