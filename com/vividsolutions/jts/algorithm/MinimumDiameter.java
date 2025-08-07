package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineSegment;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.Polygon;

public class MinimumDiameter {
    private final Geometry iBY;
    private final boolean iBZ;
    private LineSegment iCa;
    private Coordinate iCb;
    private int iCc;
    private double iCd;

    public MinimumDiameter(Geometry geometry0) {
    }

    public MinimumDiameter(Geometry geometry0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
        Coordinate[] arr_coordinate = (geometry0 instanceof Polygon) ? ((Polygon)geometry0).getExteriorRing().getCoordinates() : geometry0.getCoordinates();
        switch(arr_coordinate.length) {
            case 0: {
                this.iCd = 0.0;
                this.iCb = null;
                this.iCa = null;
                return;
            }
            case 1: {
                this.iCd = 0.0;
                this.iCb = arr_coordinate[0];
                LineSegment lineSegment0 = this.iCa;
                lineSegment0.p0 = arr_coordinate[0];
                lineSegment0.p1 = arr_coordinate[0];
                return;
            }
            case 2: 
            case 3: {
                this.iCd = 0.0;
                this.iCb = arr_coordinate[0];
                LineSegment lineSegment1 = this.iCa;
                lineSegment1.p0 = arr_coordinate[0];
                lineSegment1.p1 = arr_coordinate[1];
                return;
            }
            default: {
                this.Wwwwwwwwwwwwwwwwwww(arr_coordinate);
                return;
            }
        }
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, int v) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, LineSegment lineSegment0, int v) {
    }

    public Coordinate cFN() {
    }

    public LineString cFO() {
    }

    public LineString cFP() {
        this.cFQ();
        Coordinate coordinate0 = this.iCb;
        if(coordinate0 == null) {
            return this.iBY.getFactory().createLineString(((Coordinate[])0));
        }
        Coordinate[] arr_coordinate = {this.iCa.project(coordinate0), this.iCb};
        return this.iBY.getFactory().createLineString(arr_coordinate);
    }

    private void cFQ() {
    }

    public double getLength() {
    }
}

