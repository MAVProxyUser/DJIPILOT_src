package com.vividsolutions.jts.geomgraph;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.IntersectionMatrix;
import java.io.PrintStream;

public class Node extends GraphComponent {
    protected Coordinate iDI;
    protected EdgeEndStar iEg;

    public Node(Coordinate coordinate0, EdgeEndStar edgeEndStar0) {
    }

    public void DD(int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeEnd edgeEnd0) {
        this.iEg.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edgeEnd0);
        edgeEnd0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this);
    }

    int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0, int v) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Label label0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
    }

    @Override  // com.vividsolutions.jts.geomgraph.GraphComponent
    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntersectionMatrix intersectionMatrix0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    public void bu(int v, int v1) {
    }

    public EdgeEndStar cHq() {
    }

    public boolean cHr() {
    }

    @Override  // com.vividsolutions.jts.geomgraph.GraphComponent
    public Coordinate getCoordinate() {
    }

    @Override  // com.vividsolutions.jts.geomgraph.GraphComponent
    public boolean isIsolated() {
        return this.iDr.cHo() == 1;
    }
}

