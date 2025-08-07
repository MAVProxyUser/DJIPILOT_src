package com.vividsolutions.jts.operation.relate;

import com.vividsolutions.jts.algorithm.BoundaryNodeRule;
import com.vividsolutions.jts.geom.IntersectionMatrix;
import com.vividsolutions.jts.geomgraph.EdgeEnd;
import com.vividsolutions.jts.geomgraph.Label;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;

public class EdgeEndBundle extends EdgeEnd {
    private List iJB;

    public EdgeEndBundle(BoundaryNodeRule boundaryNodeRule0, EdgeEnd edgeEnd0) {
    }

    public EdgeEndBundle(EdgeEnd edgeEnd0) {
    }

    private void Ep(int v) {
    }

    void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntersectionMatrix intersectionMatrix0) {
    }

    @Override  // com.vividsolutions.jts.geomgraph.EdgeEnd
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrintStream printStream0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(int v, BoundaryNodeRule boundaryNodeRule0) {
    }

    @Override  // com.vividsolutions.jts.geomgraph.EdgeEnd
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BoundaryNodeRule boundaryNodeRule0) {
        int v1 = 0;
        for(Object object0: this) {
            if(!((EdgeEnd)object0).cGz().cHp()) {
                continue;
            }
            v1 = 1;
        }
        this.iDr = v1 == 0 ? new Label(-1) : new Label(-1, -1, -1);
        for(int v = 0; v < 2; ++v) {
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(v, boundaryNodeRule0);
            if(v1 != 0) {
                this.Ep(v);
            }
        }
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeEnd edgeEnd0) {
    }

    private void bA(int v, int v1) {
    }

    @Override  // com.vividsolutions.jts.geomgraph.EdgeEnd
    public Label cGz() {
    }

    public List cKA() {
    }

    public Iterator iterator() {
    }
}

