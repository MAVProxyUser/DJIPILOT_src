package com.vividsolutions.jts.operation.valid;

import com.vividsolutions.jts.geom.Coordinate;

public class TopologyValidationError {
    public static final int ERROR;
    public static final int iJU;
    public static final int iJV;
    public static final int iJW;
    public static final int iJX;
    public static final int iJY;
    public static final int iJZ;
    public static final int iKa;
    public static final int iKb;
    public static final int iKc;
    public static final int iKd;
    public static final int iKe;
    private static String[] iKf;
    private int iKg;
    private Coordinate pt;

    static {
    }

    public TopologyValidationError(int v) {
    }

    public TopologyValidationError(int v, Coordinate coordinate0) {
    }

    public Coordinate getCoordinate() {
        return this.pt;
    }

    public int getErrorType() {
    }

    public String getMessage() {
    }

    @Override
    public String toString() {
    }
}

