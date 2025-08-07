package com.vividsolutions.jts.geom;

import java.util.Arrays;
import java.util.TreeSet;

public class GeometryCollection extends Geometry {
    protected Geometry[] geometries;
    private static final long serialVersionUID;

    public GeometryCollection(Geometry[] arr_geometry, GeometryFactory geometryFactory0) {
        super(geometryFactory0);
        if(arr_geometry == null) {
            arr_geometry = new Geometry[0];
        }
        if(!GeometryCollection.Wwww(arr_geometry)) {
            this.geometries = arr_geometry;
            return;
        }
        throw new IllegalArgumentException("geometries must not contain null elements");
    }

    public GeometryCollection(Geometry[] arr_geometry, PrecisionModel precisionModel0, int v) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    protected int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object object0, CoordinateSequenceComparator coordinateSequenceComparator0) {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void apply(CoordinateFilter coordinateFilter0) {
        for(int v = 0; true; ++v) {
            Geometry[] arr_geometry = this.geometries;
            if(v >= arr_geometry.length) {
                return;
            }
            arr_geometry[v].apply(coordinateFilter0);
        }
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void apply(CoordinateSequenceFilter coordinateSequenceFilter0) {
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
    public boolean equalsExact(Geometry geometry0, double f) {
        if(!this.Wwwwwwwwwwwwwwwwwwwwwwwwww(geometry0)) {
            return false;
        }
        if(this.geometries.length != ((GeometryCollection)geometry0).geometries.length) {
            return false;
        }
        for(int v = 0; true; ++v) {
            Geometry[] arr_geometry = this.geometries;
            if(v >= arr_geometry.length) {
                return true;
            }
            if(!arr_geometry[v].equalsExact(((GeometryCollection)geometry0).geometries[v], f)) {
                return false;
            }
        }
        return true;
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    protected int ey(Object object0) {
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new TreeSet(Arrays.asList(this.geometries)), new TreeSet(Arrays.asList(((GeometryCollection)object0).geometries)));
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public double getArea() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Geometry getBoundary() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getBoundaryDimension() {
        int v = -1;
        for(int v1 = 0; true; ++v1) {
            Geometry[] arr_geometry = this.geometries;
            if(v1 >= arr_geometry.length) {
                return v;
            }
            v = Math.max(v, arr_geometry[v1].getBoundaryDimension());
        }
        return v;
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Coordinate getCoordinate() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Coordinate[] getCoordinates() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getDimension() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public Geometry getGeometryN(int v) {
        return this.geometries[v];
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public String getGeometryType() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public double getLength() {
        double f = 0.0;
        for(int v = 0; true; ++v) {
            Geometry[] arr_geometry = this.geometries;
            if(v >= arr_geometry.length) {
                return f;
            }
            f += arr_geometry[v].getLength();
        }
        return f;
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getNumGeometries() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public int getNumPoints() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public boolean isEmpty() {
    }

    @Override  // com.vividsolutions.jts.geom.Geometry
    public void normalize() {
    }
}

