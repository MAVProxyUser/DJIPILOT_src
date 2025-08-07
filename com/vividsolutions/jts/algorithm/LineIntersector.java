package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.PrecisionModel;

public abstract class LineIntersector {
    public static final int iBK;
    public static final int iBL;
    protected Coordinate[][] iBM;
    protected Coordinate[] iBN;
    protected int[][] iBO;
    protected boolean iBP;
    protected Coordinate iBQ;
    protected Coordinate iBR;
    public static final int iBs;
    protected PrecisionModel precisionModel;
    protected int result;

    public Coordinate Df(int v) {
    }

    public boolean Dg(int v) {
    }

    protected void Dh(int v) {
        if((this.bg(v, 0) > this.bg(v, 1))) {
            int[][] arr2_v = this.iBO;
            arr2_v[v][0] = 0;
            arr2_v[v][1] = 1;
            return;
        }
        int[][] arr2_v1 = this.iBO;
        arr2_v1[v][0] = 1;
        arr2_v1[v][1] = 0;
    }

    public abstract void Wwwwwwwwwwwwwwwwwwwww(Coordinate arg1, Coordinate arg2, Coordinate arg3);

    public static double Wwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2) {
    }

    protected abstract int Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate arg1, Coordinate arg2, Coordinate arg3, Coordinate arg4);

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrecisionModel precisionModel0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrecisionModel precisionModel0) {
    }

    public Coordinate be(int v, int v1) {
    }

    public int bf(int v, int v1) {
    }

    public double bg(int v, int v1) {
    }

    protected boolean cFE() {
    }

    private String cFF() {
    }

    protected boolean cFG() {
    }

    public boolean cFH() {
    }

    public int cFI() {
        return this.result;
    }

    protected void cFJ() {
    }

    public boolean cFK() {
        return this.Dg(0) ? true : this.Dg(1);
    }

    public boolean cFL() {
    }

    @Override
    public String toString() {
    }
}

