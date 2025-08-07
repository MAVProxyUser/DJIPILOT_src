package com.vividsolutions.jts.geom.impl;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.Envelope;
import java.lang.ref.SoftReference;

public abstract class PackedCoordinateSequence implements CoordinateSequence {
    public static class Double extends PackedCoordinateSequence {
        double[] iCH;

        public Double(int v, int v1) {
        }

        public Double(double[] arr_f, int v) {
        }

        public Double(float[] arr_f, int v) {
        }

        public Double(Coordinate[] arr_coordinate) {
        }

        public Double(Coordinate[] arr_coordinate, int v) {
        }

        @Override  // com.vividsolutions.jts.geom.impl.PackedCoordinateSequence
        public Coordinate Dm(int v) {
            double f = this.iCH[this.dimension * v];
            double f1 = this.iCH[this.dimension * v + 1];
            return this.dimension == 2 ? new Coordinate(f, f1, 0.0) : new Coordinate(f, f1, this.iCH[v * this.dimension + 2]);
        }

        @Override  // com.vividsolutions.jts.geom.impl.PackedCoordinateSequence
        public Object clone() {
        }

        @Override  // com.vividsolutions.jts.geom.CoordinateSequence
        public Envelope expandEnvelope(Envelope envelope0) {
        }

        @Override  // com.vividsolutions.jts.geom.impl.PackedCoordinateSequence
        public double getOrdinate(int v, int v1) {
        }

        @Override  // com.vividsolutions.jts.geom.impl.PackedCoordinateSequence
        public void setOrdinate(int v, int v1, double f) {
        }

        @Override  // com.vividsolutions.jts.geom.CoordinateSequence
        public int size() {
        }
    }

    public static class Float extends PackedCoordinateSequence {
        float[] iCI;

        public Float(int v, int v1) {
        }

        public Float(double[] arr_f, int v) {
        }

        public Float(float[] arr_f, int v) {
        }

        public Float(Coordinate[] arr_coordinate, int v) {
        }

        @Override  // com.vividsolutions.jts.geom.impl.PackedCoordinateSequence
        public Coordinate Dm(int v) {
            double f = (double)this.iCI[this.dimension * v];
            double f1 = (double)this.iCI[this.dimension * v + 1];
            return this.dimension == 2 ? new Coordinate(f, f1, 0.0) : new Coordinate(f, f1, ((double)this.iCI[v * this.dimension + 2]));
        }

        @Override  // com.vividsolutions.jts.geom.impl.PackedCoordinateSequence
        public Object clone() {
        }

        @Override  // com.vividsolutions.jts.geom.CoordinateSequence
        public Envelope expandEnvelope(Envelope envelope0) {
        }

        @Override  // com.vividsolutions.jts.geom.impl.PackedCoordinateSequence
        public double getOrdinate(int v, int v1) {
        }

        @Override  // com.vividsolutions.jts.geom.impl.PackedCoordinateSequence
        public void setOrdinate(int v, int v1, double f) {
        }

        @Override  // com.vividsolutions.jts.geom.CoordinateSequence
        public int size() {
        }
    }

    protected int dimension;
    protected SoftReference iCG;

    protected abstract Coordinate Dm(int arg1);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, double f) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, double f) {
    }

    private Coordinate[] cGe() {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public abstract Object clone();

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Coordinate getCoordinate(int v) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public void getCoordinate(int v, Coordinate coordinate0) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Coordinate getCoordinateCopy(int v) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public int getDimension() {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public abstract double getOrdinate(int arg1, int arg2);

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public double getX(int v) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public double getY(int v) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public abstract void setOrdinate(int arg1, int arg2, double arg3);

    @Override  // com.vividsolutions.jts.geom.CoordinateSequence
    public Coordinate[] toCoordinateArray() {
    }
}

