package com.vividsolutions.jts.geom;

public class MultiPolygon extends GeometryCollection {
    private static final long serialVersionUID;

    public MultiPolygon(Polygon[] arr_polygon, GeometryFactory geometryFactory0) {
    }

    public MultiPolygon(Polygon[] arr_polygon, PrecisionModel precisionModel0, int v) {
        this(arr_polygon, new GeometryFactory(precisionModel0, v));
    }

    @Override  // com.vividsolutions.jts.geom.GeometryCollection
    public boolean equalsExact(Geometry geometry0, double f) {
    }

    @Override  // com.vividsolutions.jts.geom.GeometryCollection
    public Geometry getBoundary() {
    }

    @Override  // com.vividsolutions.jts.geom.GeometryCollection
    public int getBoundaryDimension() {
    }

    @Override  // com.vividsolutions.jts.geom.GeometryCollection
    public int getDimension() {
    }

    @Override  // com.vividsolutions.jts.geom.GeometryCollection
    public String getGeometryType() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isSimple() {
        return true;
    }
}

