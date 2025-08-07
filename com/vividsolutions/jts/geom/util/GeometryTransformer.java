package com.vividsolutions.jts.geom.util;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.MultiLineString;
import com.vividsolutions.jts.geom.MultiPoint;
import com.vividsolutions.jts.geom.MultiPolygon;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;

public class GeometryTransformer {
    protected GeometryFactory factory;
    private Geometry iBY;
    private boolean iCX;
    private boolean iCY;
    private boolean iCZ;
    private boolean iDa;

    protected final CoordinateSequence Wwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    public final Geometry Wwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    protected final CoordinateSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0) {
    }

    protected CoordinateSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0, Geometry geometry0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinateSequence0);
    }

    protected Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryCollection geometryCollection0, Geometry geometry0) {
    }

    protected Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0, Geometry geometry0) {
        return this.factory.createLineString(this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lineString0.getCoordinateSequence(), lineString0));
    }

    protected Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0, Geometry geometry0) {
    }

    protected Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLineString multiLineString0, Geometry geometry0) {
    }

    protected Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPoint multiPoint0, Geometry geometry0) {
    }

    protected Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0, Geometry geometry0) {
    }

    protected Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0, Geometry geometry0) {
    }

    protected Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, Geometry geometry0) {
    }

    public Geometry cGl() {
        return this.iBY;
    }
}

