package com.vividsolutions.jts.operation.buffer;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;
import java.util.List;

public class OffsetCurveSetBuilder {
    private Geometry iBY;
    private CGAlgorithms iDU;
    private double iHG;
    private OffsetCurveBuilder iIa;
    private List iIb;

    public OffsetCurveSetBuilder(Geometry geometry0, double f, OffsetCurveBuilder offsetCurveBuilder0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, int v, int v1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryCollection geometryCollection0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, int v, int v1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, double f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
        if((this.iHG <= 0.0)) {
            return;
        }
        Coordinate[] arr_coordinate = point0.getCoordinates();
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iIa.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate, this.iHG), 2, 0);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, double f, int v, int v1, int v2) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0, double f) {
        Coordinate[] arr_coordinate = linearRing0.getCoordinates();
        if(arr_coordinate.length < 4) {
            return f < 0.0;
        }
        if(arr_coordinate.length == 4) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate, f);
        }
        Envelope envelope0 = linearRing0.getEnvelopeInternal();
        return ((f < 0.0)) && ((Math.abs(f) * 2.0 > Math.min(envelope0.getHeight(), envelope0.getWidth())));
    }

    public List vW() {
    }
}

