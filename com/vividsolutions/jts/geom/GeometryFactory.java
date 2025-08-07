package com.vividsolutions.jts.geom;

import com.vividsolutions.jts.geom.util.GeometryEditor;
import java.io.Serializable;
import java.util.Collection;

public class GeometryFactory implements Serializable {
    private int SRID;
    private CoordinateSequenceFactory coordinateSequenceFactory;
    private PrecisionModel precisionModel;
    private static final long serialVersionUID;

    public GeometryFactory() {
    }

    public GeometryFactory(CoordinateSequenceFactory coordinateSequenceFactory0) {
        this(new PrecisionModel(), 0, coordinateSequenceFactory0);
    }

    public GeometryFactory(PrecisionModel precisionModel0) {
    }

    public GeometryFactory(PrecisionModel precisionModel0, int v) {
        this(precisionModel0, v, GeometryFactory.cFV());
    }

    public GeometryFactory(PrecisionModel precisionModel0, int v, CoordinateSequenceFactory coordinateSequenceFactory0) {
    }

    public Geometry buildGeometry(Collection collection0) {
    }

    private static CoordinateSequenceFactory cFV() {
    }

    public Geometry createGeometry(Geometry geometry0) {
        return new GeometryEditor(this).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometry0, new GeometryFactory.1(this));
    }

    public GeometryCollection createGeometryCollection(Geometry[] arr_geometry) {
    }

    public LineString createLineString(CoordinateSequence coordinateSequence0) {
    }

    public LineString createLineString(Coordinate[] arr_coordinate) {
    }

    public LinearRing createLinearRing(CoordinateSequence coordinateSequence0) {
    }

    public LinearRing createLinearRing(Coordinate[] arr_coordinate) {
    }

    public MultiLineString createMultiLineString(LineString[] arr_lineString) {
    }

    public MultiPoint createMultiPoint(CoordinateSequence coordinateSequence0) {
        if(coordinateSequence0 == null) {
            return this.createMultiPoint(new Point[0]);
        }
        Point[] arr_point = new Point[coordinateSequence0.size()];
        for(int v = 0; v < coordinateSequence0.size(); ++v) {
            arr_point[v] = this.createPoint(coordinateSequence0.getCoordinate(v));
        }
        return this.createMultiPoint(arr_point);
    }

    public MultiPoint createMultiPoint(Coordinate[] arr_coordinate) {
        return arr_coordinate == null ? this.createMultiPoint(null) : this.createMultiPoint(this.getCoordinateSequenceFactory().create(arr_coordinate));
    }

    public MultiPoint createMultiPoint(Point[] arr_point) {
    }

    public MultiPolygon createMultiPolygon(Polygon[] arr_polygon) {
    }

    public Point createPoint(Coordinate coordinate0) {
    }

    public Point createPoint(CoordinateSequence coordinateSequence0) {
    }

    public static Point createPointFromInternalCoord(Coordinate coordinate0, Geometry geometry0) {
    }

    public Polygon createPolygon(LinearRing linearRing0, LinearRing[] arr_linearRing) {
    }

    public CoordinateSequenceFactory getCoordinateSequenceFactory() {
    }

    public PrecisionModel getPrecisionModel() {
        return this.precisionModel;
    }

    public int getSRID() {
    }

    public Geometry toGeometry(Envelope envelope0) {
    }

    public static Geometry[] toGeometryArray(Collection collection0) {
    }

    public static LineString[] toLineStringArray(Collection collection0) {
    }

    public static LinearRing[] toLinearRingArray(Collection collection0) {
    }

    public static MultiLineString[] toMultiLineStringArray(Collection collection0) {
    }

    public static MultiPoint[] toMultiPointArray(Collection collection0) {
    }

    public static MultiPolygon[] toMultiPolygonArray(Collection collection0) {
    }

    public static Point[] toPointArray(Collection collection0) {
    }

    public static Polygon[] toPolygonArray(Collection collection0) {
        return (Polygon[])collection0.toArray(new Polygon[collection0.size()]);
    }
}

