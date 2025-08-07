package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;

public class HCoordinate {
    public double w;
    public double x;
    public double y;

    public HCoordinate() {
    }

    public HCoordinate(double f, double f1) {
    }

    public HCoordinate(double f, double f1, double f2) {
    }

    public HCoordinate(HCoordinate hCoordinate0, HCoordinate hCoordinate1) {
    }

    public HCoordinate(Coordinate coordinate0) {
    }

    public static Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) throws NotRepresentableException {
    }

    public Coordinate getCoordinate() throws NotRepresentableException {
    }

    public double getX() throws NotRepresentableException {
    }

    public double getY() throws NotRepresentableException {
        double f = this.y / this.w;
        if(!Double.isNaN(f) && !Double.isInfinite(f)) {
            return f;
        }
        throw new NotRepresentableException();
    }
}

