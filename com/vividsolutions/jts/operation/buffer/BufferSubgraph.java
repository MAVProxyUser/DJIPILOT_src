package com.vividsolutions.jts.operation.buffer;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geomgraph.DirectedEdge;
import com.vividsolutions.jts.geomgraph.DirectedEdgeStar;
import com.vividsolutions.jts.geomgraph.Node;
import com.vividsolutions.jts.util.Assert;
import java.util.List;
import java.util.Stack;

public class BufferSubgraph implements Comparable {
    private Envelope iDu;
    private RightmostEdgeFinder iHJ;
    private List iHK;
    private Coordinate iHL;
    private List nodes;

    public BufferSubgraph(CGAlgorithms cGAlgorithms0) {
    }

    public void Ef(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
        DirectedEdge directedEdge0;
        for(Object object0: ((DirectedEdgeStar)node0.cHq())) {
            directedEdge0 = (DirectedEdge)object0;
            if(!directedEdge0.cGo() && !directedEdge0.cGs().cGo()) {
                continue;
            }
            goto label_7;
        }
        directedEdge0 = null;
    label_7:
        Assert.Wwwwwww(directedEdge0 != null, "unable to find edge to compute depths at " + node0.getCoordinate());
        ((DirectedEdgeStar)node0.cHq()).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(directedEdge0);
        for(Object object1: ((DirectedEdgeStar)node0.cHq())) {
            ((DirectedEdge)object1).oS(true);
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwww(((DirectedEdge)object1));
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0, Stack stack0) {
    }

    public Envelope cGH() {
    }

    public List cJs() {
        return this.iHK;
    }

    public Coordinate cJt() {
    }

    private void cJu() {
    }

    public void cJv() {
    }

    @Override
    public int compareTo(Object object0) {
    }

    public List getNodes() {
    }
}

