package com.vividsolutions.jts.operation.valid;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geomgraph.GeometryGraph;
import com.vividsolutions.jts.index.sweepline.SweepLineIndex;
import com.vividsolutions.jts.index.sweepline.SweepLineInterval;
import com.vividsolutions.jts.index.sweepline.SweepLineOverlapAction;
import java.util.ArrayList;
import java.util.List;

public class SweeplineNestedRingTester {
    class OverlapAction implements SweepLineOverlapAction {
        boolean iJS;
        private final SweeplineNestedRingTester iJT;

        OverlapAction(SweeplineNestedRingTester sweeplineNestedRingTester0) {
        }

        @Override  // com.vividsolutions.jts.index.sweepline.SweepLineOverlapAction
        public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SweepLineInterval sweepLineInterval0, SweepLineInterval sweepLineInterval1) {
        }
    }

    private GeometryGraph iJL;
    private List iJM;
    private Coordinate iJP;
    private SweepLineIndex iJR;

    public SweeplineNestedRingTester(GeometryGraph geometryGraph0) {
        this.iJM = new ArrayList();
        this.iJP = null;
        this.iJL = geometryGraph0;
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0, LinearRing linearRing1) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SweeplineNestedRingTester sweeplineNestedRingTester0, LinearRing linearRing0, LinearRing linearRing1) {
        return sweeplineNestedRingTester0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearRing0, linearRing1);
    }

    private void cFM() {
    }

    public Coordinate cKK() {
    }

    public boolean cKL() {
        this.cFM();
        OverlapAction sweeplineNestedRingTester$OverlapAction0 = new OverlapAction(this);
        this.iJR.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(sweeplineNestedRingTester$OverlapAction0);
        return sweeplineNestedRingTester$OverlapAction0.iJS;
    }
}

