package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.LineString;

public class InteriorPointLine {
    private Coordinate iBG;
    private Coordinate iBI;
    private double iBJ;

    public InteriorPointLine(Geometry geometry0) {
    }

    private void Wwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    private void Wwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
        if((geometry0 instanceof LineString)) {
            this.Wwwwwwwwwwwwwwwwwwww(geometry0.getCoordinates());
            return;
        }
        if((geometry0 instanceof GeometryCollection)) {
            for(int v = 0; v < ((GeometryCollection)geometry0).getNumGeometries(); ++v) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(((GeometryCollection)geometry0).getGeometryN(v));
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    public Coordinate cFD() {
        return this.iBG;
    }
}

