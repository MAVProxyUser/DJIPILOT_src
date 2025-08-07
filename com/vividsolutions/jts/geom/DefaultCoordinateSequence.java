package com.vividsolutions.jts.geom;

import java.io.Serializable;

class DefaultCoordinateSequence implements CoordinateSequence, Serializable {
    private Coordinate[] coordinates;
    private static final long serialVersionUID;

    public DefaultCoordinateSequence(int v) {
    }

    public DefaultCoordinateSequence(CoordinateSequence coordinateSequence0) {
    }

    public DefaultCoordinateSequence(Coordinate[] arr_coordinate) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Object clone() {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Envelope expandEnvelope(Envelope envelope0) {
        for(int v = 0; true; ++v) {
            Coordinate[] arr_coordinate = this.coordinates;
            if(v >= arr_coordinate.length) {
                return envelope0;
            }
            envelope0.expandToInclude(arr_coordinate[v]);
        }
        return envelope0;
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Coordinate getCoordinate(int v) {
        return this.coordinates[v];
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public void getCoordinate(int v, Coordinate coordinate0) {
        coordinate0.x = this.coordinates[v].x;
        coordinate0.y = this.coordinates[v].y;
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Coordinate getCoordinateCopy(int v) {
        return new Coordinate(this.coordinates[v]);
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public int getDimension() {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public double getOrdinate(int v, int v1) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public double getX(int v) {
        return this.coordinates[v].x;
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

