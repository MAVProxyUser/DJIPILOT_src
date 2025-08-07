package com.vividsolutions.jts.index.sweepline;

public class SweepLineEvent implements Comparable {
    public static final int DELETE;
    public static final int iEF;
    private double iEH;
    private int iEI;
    private int iEK;
    private SweepLineEvent iFq;
    SweepLineInterval iFr;

    public SweepLineEvent(double f, SweepLineEvent sweepLineEvent0, SweepLineInterval sweepLineInterval0) {
    }

    public void DM(int v) {
        this.iEK = v;
    }

    public int cHF() {
    }

    public SweepLineEvent cIa() {
        return this.iFq;
    }

    SweepLineInterval cIb() {
    }

    @Override
    public int compareTo(Object object0) {
        double f = this.iEH;
        double f1 = ((SweepLineEvent)object0).iEH;
        if((f < f1)) {
            return -1;
        }
        if((f > f1)) {
            return 1;
        }
        int v = this.iEI;
        int v1 = ((SweepLineEvent)object0).iEI;
        if(v < v1) {
            return -1;
        }
        return v <= v1 ? 0 : 1;
    }

    public boolean isDelete() {
    }

    public boolean isInsert() {
    }
}

