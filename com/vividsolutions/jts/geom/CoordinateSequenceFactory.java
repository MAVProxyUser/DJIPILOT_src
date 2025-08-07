package com.vividsolutions.jts.geom;

public interface CoordinateSequenceFactory {
    CoordinateSequence create(int arg1, int arg2);

    CoordinateSequence create(CoordinateSequence arg1);

    CoordinateSequence create(Coordinate[] arg1);
}

