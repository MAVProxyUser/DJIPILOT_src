package com.mapbox.mapboxsdk.maps;

import com.mapbox.mapboxsdk.annotations.InfoWindow;
import com.mapbox.mapboxsdk.annotations.Marker;
import java.util.ArrayList;
import java.util.List;

class InfoWindowManager {
    private final List igZ;
    private InfoWindowAdapter iha;
    private boolean ihb;
    private OnInfoWindowClickListener ihc;
    private OnInfoWindowLongClickListener ihd;
    private OnInfoWindowCloseListener ihe;

    InfoWindowManager() {
        this.igZ = new ArrayList();
    }

    boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(Marker marker0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindow infoWindow0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(InfoWindowAdapter mapboxMap$InfoWindowAdapter0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnInfoWindowClickListener mapboxMap$OnInfoWindowClickListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnInfoWindowCloseListener mapboxMap$OnInfoWindowCloseListener0) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnInfoWindowLongClickListener mapboxMap$OnInfoWindowLongClickListener0) {
    }

    InfoWindowAdapter ctI() {
    }

    boolean ctJ() {
    }

    OnInfoWindowClickListener ctK() {
    }

    OnInfoWindowLongClickListener ctL() {
    }

    OnInfoWindowCloseListener ctM() {
        return this.ihe;
    }

    void nz(boolean z) {
    }

    void update() {
        if(!this.igZ.isEmpty()) {
            for(Object object0: this.igZ) {
                ((InfoWindow)object0).update();
            }
        }
    }
}

