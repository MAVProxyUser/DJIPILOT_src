package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.Polygon;

public class PointLocator {
    private BoundaryNodeRule iCe;
    private boolean iCf;
    private int iCg;

    public PointLocator() {
    }

    public PointLocator(BoundaryNodeRule boundaryNodeRule0) {
    }

    private void Di(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Geometry geometry0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Geometry geometry0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, LineString lineString0) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, LinearRing linearRing0) {
        if(CGAlgorithms.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, linearRing0.getCoordinates())) {
            return 1;
        }
        return CGAlgorithms.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, linearRing0.getCoordinates()) ? 0 : 2;
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Polygon polygon0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Geometry geometry0) {
    }
}

