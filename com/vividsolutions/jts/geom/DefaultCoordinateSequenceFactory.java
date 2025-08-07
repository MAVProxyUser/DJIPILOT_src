package com.vividsolutions.jts.geom;

import java.io.Serializable;

public class DefaultCoordinateSequenceFactory implements CoordinateSequenceFactory, Serializable {
    private static final DefaultCoordinateSequenceFactory iCl;
    private static final long serialVersionUID;

    static {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFactory
    public CoordinateSequence create(int v, int v1) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFactory
    public CoordinateSequence create(CoordinateSequence coordinateSequence0) {
        return new DefaultCoordinateSequence(coordinateSequence0);
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFactory
    public CoordinateSequence create(Coordinate[] arr_coordinate) {
    }

    public static DefaultCoordinateSequenceFactory instance() {
        return DefaultCoordinateSequenceFactory.iCl;
    }

    private Object readResolve() {
    }
}

