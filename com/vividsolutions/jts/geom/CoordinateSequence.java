package com.vividsolutions.jts.geom;

public interface CoordinateSequence extends Cloneable {
    public static final int M;
    public static final int Y;
    public static final int Z;
    public static final int iyP;

    @Override
    Object clone();

    Envelope expandEnvelope(Envelope arg1);

    Coordinate getCoordinate(int arg1);

    void getCoordinate(int arg1, Coordinate arg2);

    Coordinate getCoordinateCopy(int arg1);

    int getDimension();

    double getOrdinate(int arg1, int arg2);

    double getX(int arg1);

    double getY(int arg1);

    void setOrdinate(int arg1, int arg2, double arg3);

    int size();

    Coordinate[] toCoordinateArray();
}

