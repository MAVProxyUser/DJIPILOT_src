package com.vividsolutions.jts.geom;

import java.io.Serializable;
import java.util.Comparator;

public class Coordinate implements Serializable, Cloneable, Comparable {
    public static class DimensionalComparator implements Comparator {
        private int iCi;

        public DimensionalComparator() {
        }

        public DimensionalComparator(int v) {
        }

        public static int compare(double f, double f1) {
        }

        @Override
        public int compare(Object object0, Object object1) {
        }
    }

    private static final long serialVersionUID;
    public double x;
    public double y;
    public double z;

    public Coordinate() {
    }

    public Coordinate(double f, double f1) {
    }

    public Coordinate(double f, double f1, double f2) {
        this.x = f;
        this.y = f1;
        this.z = f2;
    }

    public Coordinate(Coordinate coordinate0) {
    }

    @Override
    public Object clone() {
    }

    @Override
    public int compareTo(Object object0) {
    }

    public double distance(Coordinate coordinate0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public boolean equals2D(Coordinate coordinate0) {
    }

    public boolean equals3D(Coordinate coordinate0) {
    }

    public static int hashCode(double f) {
    }

    @Override
    public int hashCode() {
    }

    public void setCoordinate(Coordinate coordinate0) {
    }

    @Override
    public String toString() {
        return "(" + this.x + ", " + this.y + ", " + this.z + ")";
    }
}

