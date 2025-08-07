package com.vividsolutions.jts.geom;

import java.io.Serializable;
import java.util.Map;

public class PrecisionModel implements Serializable, Comparable {
    public static class Type implements Serializable {
        private static Map iCD;
        private String name;
        private static final long serialVersionUID;

        static {
        }

        public Type(String s) {
        }

        private Object readResolve() {
        }

        @Override
        public String toString() {
            return this.name;
        }
    }

    public static final Type FIXED;
    public static final Type FLOATING;
    public static final Type FLOATING_SINGLE;
    public static final double maximumPreciseValue;
    private Type modelType;
    private double scale;
    private static final long serialVersionUID;

    static {
    }

    public PrecisionModel() {
        this.modelType = PrecisionModel.FLOATING;
    }

    public PrecisionModel(double f) {
    }

    public PrecisionModel(double f, double f1, double f2) {
    }

    public PrecisionModel(Type precisionModel$Type0) {
    }

    public PrecisionModel(PrecisionModel precisionModel0) {
    }

    private void Illl(double f) {
    }

    @Override
    public int compareTo(Object object0) {
    }

    @Override
    public boolean equals(Object object0) {
        return !(object0 instanceof PrecisionModel) ? false : this.modelType == ((PrecisionModel)object0).modelType && this.scale == ((PrecisionModel)object0).scale;
    }

    public int getMaximumSignificantDigits() {
    }

    public double getOffsetX() {
    }

    public double getOffsetY() {
    }

    public double getScale() {
    }

    public Type getType() {
    }

    public boolean isFloating() {
    }

    public double makePrecise(double f) {
    }

    public void makePrecise(Coordinate coordinate0) {
    }

    public static PrecisionModel mostPrecise(PrecisionModel precisionModel0, PrecisionModel precisionModel1) {
        return precisionModel0.compareTo(precisionModel1) < 0 ? precisionModel1 : precisionModel0;
    }

    public Coordinate toExternal(Coordinate coordinate0) {
        return new Coordinate(coordinate0);
    }

    public void toExternal(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public Coordinate toInternal(Coordinate coordinate0) {
    }

    public void toInternal(Coordinate coordinate0, Coordinate coordinate1) {
    }

    @Override
    public String toString() {
    }
}

