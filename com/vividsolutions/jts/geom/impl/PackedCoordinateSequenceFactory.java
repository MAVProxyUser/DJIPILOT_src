package com.vividsolutions.jts.geom.impl;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.CoordinateSequenceFactory;

public class PackedCoordinateSequenceFactory implements CoordinateSequenceFactory {
    public static final int DOUBLE;
    public static final int FLOAT;
    private int dimension;
    public static final PackedCoordinateSequenceFactory iCJ;
    public static final PackedCoordinateSequenceFactory iCK;
    private int type;

    static {
        PackedCoordinateSequenceFactory.iCJ = new PackedCoordinateSequenceFactory(0);
        PackedCoordinateSequenceFactory.iCK = new PackedCoordinateSequenceFactory(1);
    }

    public PackedCoordinateSequenceFactory() {
    }

    public PackedCoordinateSequenceFactory(int v) {
    }

    public PackedCoordinateSequenceFactory(int v, int v1) {
    }

    public void Dn(int v) {
    }

    public CoordinateSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(float[] arr_f, int v) {
    }

    public CoordinateSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double[] arr_f, int v) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFactory
    public CoordinateSequence create(int v, int v1) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFactory
    public CoordinateSequence create(CoordinateSequence coordinateSequence0) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFactory
    public CoordinateSequence create(Coordinate[] arr_coordinate) {
    }

    public int getDimension() {
    }

    public int getType() {
    }

    public void setType(int v) {
    }
}

