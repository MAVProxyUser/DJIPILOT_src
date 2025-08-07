package com.vividsolutions.jts.geomgraph.index;

public class SweepLineEvent implements Comparable {
    public static final int DELETE;
    public static final int iEF;
    Object iEG;
    private double iEH;
    private int iEI;
    private SweepLineEvent iEJ;
    private int iEK;
    private Object obj;

    public SweepLineEvent(Object object0, double f, SweepLineEvent sweepLineEvent0, Object object1) {
        this.iEG = object0;
        this.iEH = f;
        this.iEJ = sweepLineEvent0;
        this.iEI = 1;
        if(sweepLineEvent0 != null) {
            this.iEI = 2;
        }
        this.obj = object1;
    }

    public void DM(int v) {
    }

    public SweepLineEvent cHE() {
        return this.iEJ;
    }

    public int cHF() {
    }

    @Override
    public int compareTo(Object object0) {
    }

    public Object getObject() {
        return this.obj;
    }

    public boolean isDelete() {
        return this.iEJ != null;
    }

    public boolean isInsert() {
    }
}

