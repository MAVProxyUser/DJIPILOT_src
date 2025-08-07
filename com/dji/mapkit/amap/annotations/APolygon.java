package com.dji.mapkit.amap.annotations;

import com.amap.api.maps.model.Polygon;
import com.dji.mapkit.core.models.annotations.DJIPolygon;
import java.util.List;

public class APolygon implements DJIPolygon {
    Polygon gRR;

    public APolygon(Polygon polygon0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override
    public int hashCode() {
        return this.gRR.hashCode();
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolygon
    public boolean isVisible() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolygon
    public void remove() {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolygon
    public void setPoints(List list0) {
    }

    @Override  // com.dji.mapkit.core.models.annotations.DJIPolygon
    public void setVisible(boolean z) {
    }
}

