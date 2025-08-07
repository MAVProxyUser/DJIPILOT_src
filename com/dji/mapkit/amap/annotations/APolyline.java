package com.dji.mapkit.amap.annotations;

import com.amap.api.maps.model.Polyline;
import com.dji.mapkit.amap.utils.AMapUtils;
import com.dji.mapkit.core.models.DJILatLng;
import com.dji.mapkit.core.models.annotations.DJIPolyline;
import com.dji.mapkit.core.models.annotations.DJIPolylineOptions;
import java.util.ArrayList;
import java.util.List;

public class APolyline implements DJIPolyline {
    Polyline gRS;
    DJIPolylineOptions gRT;

    public APolyline(Polyline polyline0) {
        this.gRS = polyline0;
    }

    public APolyline(Polyline polyline0, DJIPolylineOptions dJIPolylineOptions0) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DJIPolylineOptions dJIPolylineOptions0) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public DJIPolylineOptions bRs() {
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 == null || this.getClass() != object0.getClass() ? false : this.gRS.equals(((APolyline)object0).gRS);
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public float getWidth() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public float getZIndex() {
    }

    @Override
    public int hashCode() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void remove() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void setColor(int v) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void setPoints(List list0) {
        ArrayList arrayList0 = new ArrayList(list0.size());
        for(Object object0: list0) {
            arrayList0.add(AMapUtils.Kkkkkkkkkk(((DJILatLng)object0)));
        }
        this.gRS.setPoints(arrayList0);
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void setWidth(float f) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolyline
    public void setZIndex(float f) {
    }
}

