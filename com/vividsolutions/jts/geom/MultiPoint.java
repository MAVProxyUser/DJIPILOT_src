package com.vividsolutions.jts.geom;

public class MultiPoint extends GeometryCollection {
    private static final long serialVersionUID;

    public MultiPoint(Point[] arr_point, GeometryFactory geometryFactory0) {
        super(arr_point, geometryFactory0);
    }

    public MultiPoint(Point[] arr_point, PrecisionModel precisionModel0, int v) {
    }

    @Override  // com.vividsolutions.jts.geom.GeometryCollection
    public boolean equalsExact(Geometry geometry0, double f) {
    }

    @Override  // com.vividsolutions.jts.geom.GeometryCollection
    public Geometry getBoundary() {
    }

    @Override  // com.vividsolutions.jts.geom.GeometryCollection
    public int getBoundaryDimension() {
        return -1;
    }

    protected Coordinate getCoordinate(int v) {
        return ((Point)this.geometries[v]).getCoordinate();
    }

    @Override  // com.vividsolutions.jts.geom.GeometryCollection
    public int getDimension() {
    }

    @Override  // com.vividsolutions.jts.geom.GeometryCollection
    public String getGeometryType() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isValid() {
        return true;
    }
}

