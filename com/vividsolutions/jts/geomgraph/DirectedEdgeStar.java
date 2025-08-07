package com.vividsolutions.jts.geomgraph;

import java.io.PrintStream;
import java.util.List;

public class DirectedEdgeStar extends EdgeEndStar {
    private List iDq;
    private Label iDr;
    private final int iDs;
    private final int iDt;

    private int Kkkk(int v, int v1, int v2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0) {
    }

    public int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0) {
        int v = 0;
        for(Object object0: this) {
            if(((DirectedEdge)object0).cGp() != edgeRing0) {
                continue;
            }
            ++v;
        }
        return v;
    }

    @Override  // com.vividsolutions.jts.geomgraph.EdgeEndStar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0) {
    }

    @Override  // com.vividsolutions.jts.geomgraph.EdgeEndStar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeEnd edgeEnd0) {
    }

    @Override  // com.vividsolutions.jts.geomgraph.EdgeEndStar
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryGraph[] arr_geometryGraph) {
    }

    public int cGA() {
        int v = 0;
        for(Object object0: this) {
            if(!((DirectedEdge)object0).cGn()) {
                continue;
            }
            ++v;
        }
        return v;
    }

    public DirectedEdge cGB() {
    }

    public void cGC() {
        for(Object object0: this) {
            ((DirectedEdge)object0).cGz().Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DirectedEdge)object0).cGs().cGz());
        }
    }

    private List cGD() {
    }

    public void cGE() {
    }

    public void cGF() {
    }

    public void cGG() {
    }

    public Label cGz() {
    }
}

