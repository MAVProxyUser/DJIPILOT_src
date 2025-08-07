package com.vividsolutions.jts.geom;

public class Point extends Geometry {
    private CoordinateSequence coordinates;
    private static final long serialVersionUID;

    public Point(Coordinate coordinate0, PrecisionModel precisionModel0, int v) {
    }

    public Point(CoordinateSequence coordinateSequence0, GeometryFactory geometryFactory0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, CoordinateSequenceComparator coordinateSequenceComparator0) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void apply(CoordinateFilter coordinateFilter0) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void apply(CoordinateSequenceFilter coordinateSequenceFilter0) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void apply(GeometryComponentFilter geometryComponentFilter0) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void apply(GeometryFilter geometryFilter0) {
        geometryFilter0.Wwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    protected Envelope cFT() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Object clone() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean equalsExact(Geometry geometry0, double f) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    protected int ey(Object object0) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Geometry getBoundary() {
        return this.getFactory().createGeometryCollection(null);
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getBoundaryDimension() {
        return -1;
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Coordinate getCoordinate() {
    }

    public CoordinateSequence getCoordinateSequence() {
        return this.coordinates;
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Coordinate[] getCoordinates() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getDimension() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public String getGeometryType() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getNumPoints() {
    }

    public double getX() {
    }

    public double getY() {
        if(this.getCoordinate() != null) {
            return this.getCoordinate().y;
        }
        throw new IllegalStateException("getY called on empty Point");
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isEmpty() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isSimple() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isValid() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void normalize() {
    }
}

