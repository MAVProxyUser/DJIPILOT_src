package com.vividsolutions.jts.linearref;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineString;

public class LinearIterator {
    private int componentIndex;
    private Geometry iGh;
    private final int iGi;
    private LineString iGj;
    private int iGk;

    public LinearIterator(Geometry geometry0) {
    }

    public LinearIterator(Geometry geometry0, int v, int v1) {
    }

    public LinearIterator(Geometry geometry0, LinearLocation linearLocation0) {
    }

    private static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearLocation linearLocation0) {
        return linearLocation0.cIN() > 0.0 ? linearLocation0.getSegmentIndex() + 1 : linearLocation0.getSegmentIndex();
    }

    private void cIH() {
    }

    public boolean cII() {
    }

    public int cIJ() {
        return this.iGk;
    }

    public LineString cIK() {
    }

    public Coordinate cIL() {
    }

    public Coordinate cIM() {
    }

    public int getComponentIndex() {
    }

    public boolean hasNext() {
    }

    public void next() {
        if(!this.hasNext()) {
            return;
        }
        ++this.iGk;
        int v = this.iGj.getNumPoints();
        if(this.iGk >= v) {
            ++this.componentIndex;
            this.cIH();
            this.iGk = 0;
        }
    }
}

