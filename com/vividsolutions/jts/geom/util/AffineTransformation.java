package com.vividsolutions.jts.geom.util;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.CoordinateSequenceFilter;

public class AffineTransformation implements CoordinateSequenceFilter, Cloneable {
    private double iCL;
    private double iCM;
    private double iCN;
    private double iCO;
    private double iCP;
    private double iCQ;

    public AffineTransformation() {
    }

    public AffineTransformation(double f, double f1, double f2, double f3, double f4, double f5) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(f, f1, f2, f3, f4, f5);
    }

    public AffineTransformation(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3, Coordinate coordinate4, Coordinate coordinate5) {
    }

    public AffineTransformation(AffineTransformation affineTransformation0) {
    }

    public AffineTransformation(double[] arr_f) {
        this.iCL = arr_f[0];
        this.iCM = arr_f[1];
        this.iCN = arr_f[2];
        this.iCO = arr_f[3];
        this.iCP = arr_f[4];
        this.iCQ = arr_f[5];
    }

    public AffineTransformation IIlllllllll(double f) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AffineTransformation.Ill(f));
        return this;
    }

    private AffineTransformation Il(double f) {
    }

    public static AffineTransformation Ill(double f) {
    }

    public AffineTransformation Illllllllllllllllllll(double f, double f1) {
    }

    public AffineTransformation Illlllllllllllllllllll(double f, double f1) {
    }

    public AffineTransformation Illllllllllllllllllllll(double f, double f1) {
    }

    public AffineTransformation Illlllllllllllllllllllll(double f, double f1) {
    }

    public AffineTransformation Illllllllllllllllllllllll(double f, double f1) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AffineTransformation.Kkkkkkk(f, f1));
        return this;
    }

    public AffineTransformation Illlllllllllllllllllllllll(double f, double f1) {
    }

    public AffineTransformation Illllllllllllllllllllllllll(double f, double f1) {
    }

    public AffineTransformation Illlllllllllllllllllllllllll(double f, double f1) {
        this.iCL = f;
        this.iCM = 0.0;
        this.iCN = 0.0;
        this.iCO = 0.0;
        this.iCP = f1;
        this.iCQ = 0.0;
        return this;
    }

    public AffineTransformation Illllllllllllllllllllllllllll(double f, double f1) {
    }

    public AffineTransformation Kk(double f, double f1) {
    }

    public static AffineTransformation Kkk(double f, double f1) {
    }

    public static AffineTransformation Kkkk(double f, double f1) {
    }

    public static AffineTransformation Kkkkk(double f, double f1) {
        AffineTransformation affineTransformation0 = new AffineTransformation();
        affineTransformation0.Illlllllllllllllllllllllllll(f, f1);
        return affineTransformation0;
    }

    public static AffineTransformation Kkkkkk(double f, double f1) {
    }

    public static AffineTransformation Kkkkkkk(double f, double f1) {
    }

    public AffineTransformation Wwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    public AffineTransformation Wwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
    }

    public AffineTransformation Wwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
        if(f == f2 && f1 == f3) {
            throw new IllegalArgumentException("Reflection line points must be distinct");
        }
        double f4 = f2 - f;
        double f5 = f3 - f1;
        double f6 = Math.sqrt(f4 * f4 + f5 * f5);
        double f7 = f5 / f6;
        double f8 = f4 / f6;
        double f9 = 2.0 * f7 * f8;
        double f10 = f8 * f8 - f7 * f7;
        this.iCL = f10;
        this.iCM = f9;
        this.iCN = 0.0;
        this.iCO = f9;
        this.iCP = -f10;
        this.iCQ = 0.0;
        return this;
    }

    public static AffineTransformation Wwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3) {
        AffineTransformation affineTransformation0 = new AffineTransformation();
        affineTransformation0.Wwwwwwwwwwwwwww(f, f1, f2, f3);
        return affineTransformation0;
    }

    public Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1) {
    }

    public AffineTransformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AffineTransformation affineTransformation0) {
    }

    public AffineTransformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AffineTransformation affineTransformation0) {
        double f = affineTransformation0.iCL * this.iCM + affineTransformation0.iCM * this.iCP;
        double f1 = affineTransformation0.iCL * this.iCN + affineTransformation0.iCM * this.iCQ + affineTransformation0.iCN;
        double f2 = this.iCL * affineTransformation0.iCO + this.iCO * affineTransformation0.iCP;
        double f3 = this.iCM * affineTransformation0.iCO + this.iCP * affineTransformation0.iCP;
        double f4 = affineTransformation0.iCO * this.iCN + affineTransformation0.iCP * this.iCQ + affineTransformation0.iCQ;
        this.iCL = affineTransformation0.iCL * this.iCL + affineTransformation0.iCM * this.iCO;
        this.iCM = f;
        this.iCN = f1;
        this.iCO = f2;
        this.iCP = f3;
        this.iCQ = f4;
        return this;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0, int v) {
    }

    public AffineTransformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(double f, double f1, double f2, double f3, double f4, double f5) {
    }

    public AffineTransformation Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(AffineTransformation affineTransformation0) {
        this.iCL = affineTransformation0.iCL;
        this.iCM = affineTransformation0.iCM;
        this.iCN = affineTransformation0.iCN;
        this.iCO = affineTransformation0.iCO;
        this.iCP = affineTransformation0.iCP;
        this.iCQ = affineTransformation0.iCQ;
        return this;
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFilter
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0, int v) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFilter
    public boolean cFR() {
    }

    public AffineTransformation cGf() {
    }

    public double[] cGg() {
    }

    public double cGh() {
        return this.iCL * this.iCP - this.iCM * this.iCO;
    }

    public AffineTransformation cGi() throws NoninvertibleTransformationException {
    }

    @Override
    public Object clone() {
        return new AffineTransformation(this);
    }

    @Override
    public boolean equals(Object object0) {
    }

    @Override  // com.vividsolutions.jts.geom.CoordinateSequenceFilter
    public boolean isDone() {
        return false;
    }

    public boolean isIdentity() {
    }

    @Override
    public String toString() {
    }
}

