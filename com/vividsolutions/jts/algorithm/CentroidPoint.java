package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.Point;

public class CentroidPoint {
    private Coordinate iBA;
    private int iBC;

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
        if((geometry0 instanceof Point)) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometry0.getCoordinate());
            return;
        }
        if((geometry0 instanceof GeometryCollection)) {
            for(int v = 0; v < ((GeometryCollection)geometry0).getNumGeometries(); ++v) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((GeometryCollection)geometry0).getGeometryN(v));
            }
        }
    }

    public Coordinate cFB() {
    }
}

