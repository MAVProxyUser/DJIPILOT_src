package com.vividsolutions.jts.linearref;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineString;

public class LinearLocation implements Comparable {
    private int componentIndex;
    private double iGl;
    private int segmentIndex;

    public LinearLocation() {
    }

    public LinearLocation(int v, double f) {
        this(0, v, f);
    }

    public LinearLocation(int v, int v1, double f) {
    }

    public boolean Wwwwww(Geometry geometry0) {
    }

    public Coordinate Wwwwwww(Geometry geometry0) {
    }

    public void Wwwwwwww(Geometry geometry0) {
    }

    public double Wwwwwwwww(Geometry geometry0) {
    }

    public void Wwwwwwwwww(Geometry geometry0) {
        if(this.componentIndex >= geometry0.getNumGeometries()) {
            this.Wwwwwwww(geometry0);
            return;
        }
        if(this.segmentIndex >= geometry0.getNumPoints()) {
            this.segmentIndex = ((LineString)geometry0.getGeometryN(this.componentIndex)).getNumPoints() - 1;
            this.iGl = 1.0;
        }
    }

    public static LinearLocation Wwwwwwwwwww(Geometry geometry0) {
    }

    public static Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f) {
    }

    public static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, double f, int v2, int v3, double f1) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, int v1, double f) {
    }

    public double cIN() {
        return this.iGl;
    }

    public boolean cIO() {
    }

    @Override
    public Object clone() {
    }

    @Override
    public int compareTo(Object object0) {
    }

    public int getComponentIndex() {
        return this.componentIndex;
    }

    public int getSegmentIndex() {
        return this.segmentIndex;
    }

    private void normalize() {
    }
}

