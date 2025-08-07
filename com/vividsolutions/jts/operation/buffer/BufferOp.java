package com.vividsolutions.jts.operation.buffer;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.PrecisionModel;

public class BufferOp {
    public static final int iHB;
    public static final int iHC;
    public static final int iHD;
    private static int iHE;
    private Geometry iHF;
    private double iHG;
    private Geometry iHH;
    private RuntimeException iHI;
    private int iHv;
    private int iHw;

    static {
    }

    public BufferOp(Geometry geometry0) {
    }

    public void Ec(int v) {
    }

    public void Ed(int v) {
    }

    private void Ee(int v) {
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(new PrecisionModel(BufferOp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iHF, this.iHG, v)));
    }

    public Geometry O00000(double f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(PrecisionModel precisionModel0) {
    }

    public static Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f) {
    }

    public static Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f, int v) {
    }

    private static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f, int v) {
    }

    public static Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f, int v, int v1) {
    }

    private void cJp() {
        this.cJr();
        if(this.iHH != null) {
            return;
        }
        PrecisionModel precisionModel0 = this.iHF.getFactory().getPrecisionModel();
        if(precisionModel0.getType() == PrecisionModel.FIXED) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(precisionModel0);
            return;
        }
        this.cJq();
    }

    private void cJq() {
    }

    private void cJr() {
    }
}

