package com.vividsolutions.jts.operation.polygonize;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.planargraph.DirectedEdge;
import com.vividsolutions.jts.planargraph.Node;

public class PolygonizeDirectedEdge extends DirectedEdge {
    private EdgeRing iJg;
    private PolygonizeDirectedEdge iJh;
    private long iJi;

    public PolygonizeDirectedEdge(Node node0, Node node1, Coordinate coordinate0, boolean z) {
        super(node0, node1, coordinate0, z);
        this.iJg = null;
        this.iJh = null;
        this.iJi = -1L;
    }

    public void Mmm(long v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PolygonizeDirectedEdge polygonizeDirectedEdge0) {
        this.iJh = polygonizeDirectedEdge0;
    }

    public long cKm() {
    }

    public PolygonizeDirectedEdge cKn() {
    }

    public boolean cKo() {
    }
}

