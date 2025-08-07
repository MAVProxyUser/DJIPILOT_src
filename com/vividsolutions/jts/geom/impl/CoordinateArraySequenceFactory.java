package com.vividsolutions.jts.geom.impl;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.CoordinateSequenceFactory;
import java.io.Serializable;

public final class CoordinateArraySequenceFactory implements CoordinateSequenceFactory, Serializable {
    private static CoordinateArraySequenceFactory iCF;
    private static final long serialVersionUID;

    static {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFactory
    public CoordinateSequence create(int v, int v1) {
        if(v1 <= 3) {
            return new CoordinateArraySequence(v);
        }
        throw new IllegalArgumentException("dimension must be <= 3");
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFactory
    public CoordinateSequence create(CoordinateSequence coordinateSequence0) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFactory
    public CoordinateSequence create(Coordinate[] arr_coordinate) {
    }

    public static CoordinateArraySequenceFactory instance() {
    }

    private Object readResolve() {
    }
}

