package com.vividsolutions.jts.geom;

public class MultiLineString extends GeometryCollection {
    private static final long serialVersionUID;

    public MultiLineString(LineString[] arr_lineString, GeometryFactory geometryFactory0) {
        super(arr_lineString, geometryFactory0);
    }

    public MultiLineString(LineString[] arr_lineString, PrecisionModel precisionModel0, int v) {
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

    public boolean isClosed() {
    }

    public MultiLineString reverse() {
        int v = this.geometries.length;
        LineString[] arr_lineString = new LineString[v];
        for(int v1 = 0; v1 < this.geometries.length; ++v1) {
            arr_lineString[v - 1 - v1] = ((LineString)this.geometries[v1]).reverse();
        }
        return this.getFactory().createMultiLineString(arr_lineString);
    }
}

