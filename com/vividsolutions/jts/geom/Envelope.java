package com.vividsolutions.jts.geom;

import java.io.Serializable;

public class Envelope implements Serializable {
    private double maxx;
    private double maxy;
    private double minx;
    private double miny;
    private static final long serialVersionUID;

    public Envelope() {
        this.init();
    }

    public Envelope(double f, double f1, double f2, double f3) {
    }

    public Envelope(Coordinate coordinate0) {
    }

    public Envelope(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public Envelope(Envelope envelope0) {
    }

    public Coordinate centre() {
    }

    public boolean contains(double f, double f1) {
    }

    public boolean contains(Coordinate coordinate0) {
    }

    public boolean contains(Envelope envelope0) {
    }

    public double distance(Envelope envelope0) {
    }

    @Override
    public boolean equals(Object object0) {
    }

    public void expandBy(double f) {
    }

    public void expandBy(double f, double f1) {
    }

    public void expandToInclude(double f, double f1) {
    }

    public void expandToInclude(Coordinate coordinate0) {
    }

    public void expandToInclude(Envelope envelope0) {
        if(envelope0.isNull()) {
            return;
        }
        if(this.isNull()) {
            this.minx = envelope0.getMinX();
            this.maxx = envelope0.getMaxX();
            this.miny = envelope0.getMinY();
            this.maxy = envelope0.getMaxY();
            return;
        }
        double f = envelope0.minx;
        if((f < this.minx)) {
            this.minx = f;
        }
        double f1 = envelope0.maxx;
        if((f1 > this.maxx)) {
            this.maxx = f1;
        }
        double f2 = envelope0.miny;
        if((f2 < this.miny)) {
            this.miny = f2;
        }
        double f3 = envelope0.maxy;
        if((f3 > this.maxy)) {
            this.maxy = f3;
        }
    }

    public double getHeight() {
    }

    public double getMaxX() {
    }

    public double getMaxY() {
    }

    public double getMinX() {
    }

    public double getMinY() {
    }

    public double getWidth() {
    }

    @Override
    public int hashCode() {
    }

    public void init() {
    }

    public void init(double f, double f1, double f2, double f3) {
    }

    public void init(Coordinate coordinate0) {
    }

    public void init(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public void init(Envelope envelope0) {
    }

    public Envelope intersection(Envelope envelope0) {
    }

    public static boolean intersects(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    public static boolean intersects(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    public boolean intersects(double f, double f1) {
    }

    public boolean intersects(Coordinate coordinate0) {
    }

    public boolean intersects(Envelope envelope0) {
        return !this.isNull() && !envelope0.isNull() && envelope0.minx <= this.maxx && envelope0.maxx >= this.minx && envelope0.miny <= this.maxy && envelope0.maxy >= this.miny;
    }

    public boolean isNull() {
    }

    public boolean overlaps(double f, double f1) {
    }

    public boolean overlaps(Coordinate coordinate0) {
        return this.intersects(coordinate0);
    }

    public boolean overlaps(Envelope envelope0) {
    }

    public void setToNull() {
    }

    @Override
    public String toString() {
    }

    public void translate(double f, double f1) {
    }
}

