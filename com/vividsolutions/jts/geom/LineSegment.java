package com.vividsolutions.jts.geom;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import java.io.Serializable;

public class LineSegment implements Serializable, Comparable {
    public Coordinate p0;
    public Coordinate p1;
    private static final long serialVersionUID;

    public LineSegment() {
    }

    public LineSegment(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public LineSegment(LineSegment lineSegment0) {
    }

    public double angle() {
        return Math.atan2(this.p1.y - this.p0.y, this.p1.x - this.p0.x);
    }

    public Coordinate closestPoint(Coordinate coordinate0) {
    }

    public Coordinate[] closestPoints(LineSegment lineSegment0) {
    }

    @Override
    public int compareTo(Object object0) {
        int v = this.p0.compareTo(((LineSegment)object0).p0);
        return v == 0 ? this.p1.compareTo(((LineSegment)object0).p1) : v;
    }

    public double distance(Coordinate coordinate0) {
    }

    public double distance(LineSegment lineSegment0) {
        return CGAlgorithms.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.p0, this.p1, lineSegment0.p0, lineSegment0.p1);
    }

    public double distancePerpendicular(Coordinate coordinate0) {
        return CGAlgorithms.Wwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, this.p0, this.p1);
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof LineSegment) ? false : (this.p0.equals(((LineSegment)object0).p0)) && (this.p1.equals(((LineSegment)object0).p1));
    }

    public boolean equalsTopo(LineSegment lineSegment0) {
    }

    public Coordinate getCoordinate(int v) {
    }

    public double getLength() {
    }

    public Coordinate intersection(LineSegment lineSegment0) {
    }

    public boolean isHorizontal() {
    }

    public boolean isVertical() {
    }

    public Coordinate midPoint() {
    }

    public void normalize() {
    }

    public int orientationIndex(LineSegment lineSegment0) {
    }

    public Coordinate pointAlong(double f) {
    }

    public Coordinate project(Coordinate coordinate0) {
        if(!coordinate0.equals(this.p0) && !coordinate0.equals(this.p1)) {
            double f = this.projectionFactor(coordinate0);
            Coordinate coordinate1 = new Coordinate();
            coordinate1.x = this.p0.x + (this.p1.x - this.p0.x) * f;
            coordinate1.y = this.p0.y + f * (this.p1.y - this.p0.y);
            return coordinate1;
        }
        return new Coordinate(coordinate0);
    }

    public LineSegment project(LineSegment lineSegment0) {
    }

    public double projectionFactor(Coordinate coordinate0) {
    }

    public void reverse() {
    }

    public void setCoordinates(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public void setCoordinates(LineSegment lineSegment0) {
    }

    @Override
    public String toString() {
    }
}

