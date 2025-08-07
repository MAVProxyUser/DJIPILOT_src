package com.vividsolutions.jts.operation.valid;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geomgraph.GeometryGraph;
import com.vividsolutions.jts.index.quadtree.Quadtree;
import java.util.List;

public class QuadtreeNestedRingTester {
    private GeometryGraph iJL;
    private List iJM;
    private Envelope iJN;
    private Quadtree iJO;
    private Coordinate iJP;

    public QuadtreeNestedRingTester(GeometryGraph geometryGraph0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0) {
        this.iJM.add(linearRing0);
        this.iJN.expandToInclude(linearRing0.getEnvelopeInternal());
    }

    public Coordinate cKK() {
    }

    public boolean cKL() {
    }

    private void cKM() {
    }
}

