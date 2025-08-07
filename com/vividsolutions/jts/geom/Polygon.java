package com.vividsolutions.jts.geom;

public class Polygon extends Geometry {
    protected LinearRing[] holes;
    private static final long serialVersionUID;
    protected LinearRing shell;

    public Polygon(LinearRing linearRing0, PrecisionModel precisionModel0, int v) {
    }

    public Polygon(LinearRing linearRing0, LinearRing[] arr_linearRing, GeometryFactory geometryFactory0) {
    }

    public Polygon(LinearRing linearRing0, LinearRing[] arr_linearRing, PrecisionModel precisionModel0, int v) {
        this(linearRing0, arr_linearRing, new GeometryFactory(precisionModel0, v));
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0, boolean z) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, CoordinateSequenceComparator coordinateSequenceComparator0) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void apply(CoordinateFilter coordinateFilter0) {
        this.shell.apply(coordinateFilter0);
        for(int v = 0; true; ++v) {
            LinearRing[] arr_linearRing = this.holes;
            if(v >= arr_linearRing.length) {
                return;
            }
            arr_linearRing[v].apply(coordinateFilter0);
        }
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void apply(CoordinateSequenceFilter coordinateSequenceFilter0) {
        this.shell.apply(coordinateSequenceFilter0);
        if(!coordinateSequenceFilter0.isDone()) {
            for(int v = 0; true; ++v) {
                LinearRing[] arr_linearRing = this.holes;
                if(v >= arr_linearRing.length) {
                    break;
                }
                arr_linearRing[v].apply(coordinateSequenceFilter0);
                if(coordinateSequenceFilter0.isDone()) {
                    break;
                }
            }
        }
        if(coordinateSequenceFilter0.cFR()) {
            this.geometryChanged();
        }
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void apply(GeometryComponentFilter geometryComponentFilter0) {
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
    public Geometry convexHull() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean equalsExact(Geometry geometry0, double f) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    protected int ey(Object object0) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public double getArea() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Geometry getBoundary() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getBoundaryDimension() {
        return 1;
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Coordinate getCoordinate() {
        return this.shell.getCoordinate();
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Coordinate[] getCoordinates() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getDimension() {
        return 2;
    }

    public LineString getExteriorRing() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public String getGeometryType() {
    }

    public LineString getInteriorRingN(int v) {
        return this.holes[v];
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public double getLength() {
    }

    public int getNumInteriorRing() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getNumPoints() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isEmpty() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isRectangle() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isSimple() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void normalize() {
    }
}

