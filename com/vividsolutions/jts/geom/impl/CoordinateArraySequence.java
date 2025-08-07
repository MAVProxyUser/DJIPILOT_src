package com.vividsolutions.jts.geom.impl;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.Envelope;
import java.io.Serializable;

public class CoordinateArraySequence implements CoordinateSequence, Serializable {
    private Coordinate[] coordinates;
    private static final long serialVersionUID;

    public CoordinateArraySequence(int v) {
    }

    public CoordinateArraySequence(CoordinateSequence coordinateSequence0) {
    }

    public CoordinateArraySequence(Coordinate[] arr_coordinate) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Object clone() {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Envelope expandEnvelope(Envelope envelope0) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Coordinate getCoordinate(int v) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public void getCoordinate(int v, Coordinate coordinate0) {
        coordinate0.x = this.coordinates[v].x;
        coordinate0.y = this.coordinates[v].y;
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Coordinate getCoordinateCopy(int v) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public int getDimension() {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public double getOrdinate(int v, int v1) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public double getX(int v) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public double getY(int v) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public void setOrdinate(int v, int v1, double f) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public int size() {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Coordinate[] toCoordinateArray() {
    }

    @Override
    public String toString() {
    }
}

