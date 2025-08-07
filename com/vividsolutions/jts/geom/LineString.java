package com.vividsolutions.jts.geom;

public class LineString extends Geometry {
    private CoordinateSequence points;
    private static final long serialVersionUID;

    public LineString(CoordinateSequence coordinateSequence0, GeometryFactory geometryFactory0) {
    }

    public LineString(Coordinate[] arr_coordinate, PrecisionModel precisionModel0, int v) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    protected boolean Wwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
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
        geometryComponentFilter0.Wwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void apply(GeometryFilter geometryFilter0) {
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
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getBoundaryDimension() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Coordinate getCoordinate() {
    }

    public Coordinate getCoordinateN(int v) {
        return this.points.getCoordinate(v);
    }

    public CoordinateSequence getCoordinateSequence() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Coordinate[] getCoordinates() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getDimension() {
    }

    public Point getEndPoint() {
        return this.isEmpty() ? null : this.getPointN(this.getNumPoints() - 1);
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public String getGeometryType() {
        return "LineString";
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public double getLength() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getNumPoints() {
    }

    public Point getPointN(int v) {
    }

    public Point getStartPoint() {
        return this.isEmpty() ? null : this.getPointN(0);
    }

    public boolean isClosed() {
    }

    public boolean isCoordinate(Coordinate coordinate0) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isEmpty() {
    }

    public boolean isRing() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void normalize() {
    }

    public LineString reverse() {
    }
}

