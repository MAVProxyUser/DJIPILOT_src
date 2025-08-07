package com.vividsolutions.jts.geom;

public class LinearRing extends LineString {
    private static final long serialVersionUID;

    public LinearRing(CoordinateSequence coordinateSequence0, GeometryFactory geometryFactory0) {
    }

    private LinearRing(Coordinate[] arr_coordinate, GeometryFactory geometryFactory0) {
        this(geometryFactory0.getCoordinateSequenceFactory().create(arr_coordinate), geometryFactory0);
    }

    public LinearRing(Coordinate[] arr_coordinate, PrecisionModel precisionModel0, int v) {
    }

    private void cGc() {
        if(!this.isEmpty() && !super.isClosed()) {
            throw new IllegalArgumentException("points must form a closed linestring");
        }
        if(this.getCoordinateSequence().size() >= 1 && this.getCoordinateSequence().size() <= 3) {
            throw new IllegalArgumentException("Number of points must be 0 or >3");
        }
    }

    @Override  // com.vividsolutions.jts.geom.LineString
    public int getBoundaryDimension() {
    }

    @Override  // com.vividsolutions.jts.geom.LineString
    public String getGeometryType() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isSimple() {
    }
}

