package com.dji.mapkit.core.maps;

import com.dji.mapkit.core.callback.OnCameraChangeListener;
import com.dji.mapkit.core.models.DJICameraPosition;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIMarker;
import java.util.List;

public abstract class DJIBaseMap implements DJIMap {
    protected List gUe;
    public List gUf;
    protected List gUg;
    protected List gUh;
    public List gUi;
    protected List gUj;

    protected void Kkkkkkkkk(DJILatLng dJILatLng0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJICameraPosition dJICameraPosition0) {
        for(Object object0: this.gUe) {
            ((OnCameraChangeListener)object0).onCameraChange(dJICameraPosition0);
        }
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        for(Object object0: this.gUi) {
            ((OnMarkerDragListener)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
        for(Object object0: this.gUi) {
            ((OnMarkerDragListener)object0).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(dJIMarker0);
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraChangeListener onCameraChangeListener0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener dJIMap$OnMapClickListener0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener dJIMap$OnMapLongClickListener0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMarkerDragListener dJIMap$OnMarkerDragListener0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnCameraChangeListener onCameraChangeListener0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnInfoWindowClickListener dJIMap$OnInfoWindowClickListener0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapClickListener dJIMap$OnMapClickListener0) {
        if(dJIMap$OnMapClickListener0 != null && !this.gUj.contains(dJIMap$OnMapClickListener0)) {
            this.gUj.add(dJIMap$OnMapClickListener0);
        }
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMapLongClickListener dJIMap$OnMapLongClickListener0) {
        if(dJIMap$OnMapLongClickListener0 != null && !this.gUg.contains(dJIMap$OnMapLongClickListener0)) {
            this.gUg.add(dJIMap$OnMapLongClickListener0);
        }
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMarkerClickListener dJIMap$OnMarkerClickListener0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(OnMarkerDragListener dJIMap$OnMarkerDragListener0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIMarker dJIMarker0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void bSl() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void bSm() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void bSn() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void bSo() {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void bSp() {
        this.gUj.clear();
    }

    protected void onCameraChange(DJICameraPosition dJICameraPosition0) {
    }

    protected void onMapClick(DJILatLng dJILatLng0) {
    }

    @Override  // com.dji.mapkit.core.maps.DJIMap
    public void setOnMarkerClickListener(OnMarkerClickListener dJIMap$OnMarkerClickListener0) {
    }
}

