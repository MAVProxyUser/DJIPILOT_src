package com.vividsolutions.jts.operation.overlay;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geomgraph.DirectedEdge;
import com.vividsolutions.jts.geomgraph.EdgeRing;
import java.util.ArrayList;
import java.util.List;

public class MaximalEdgeRing extends EdgeRing {
    public MaximalEdgeRing(DirectedEdge directedEdge0, GeometryFactory geometryFactory0, CGAlgorithms cGAlgorithms0) {
    }

    @Override  // com.vividsolutions.jts.geomgraph.EdgeRing
    public DirectedEdge Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    @Override  // com.vividsolutions.jts.geomgraph.EdgeRing
    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0, EdgeRing edgeRing0) {
    }

    public void cJW() {
    }

    public List cJX() {
        List list0 = new ArrayList();
        DirectedEdge directedEdge0 = this.iDO;
        do {
            if(directedEdge0.cGq() == null) {
                list0.add(new MinimalEdgeRing(directedEdge0, this.iDT, this.iDU));
            }
            directedEdge0 = directedEdge0.cGu();
        }
        while(directedEdge0 != this.iDO);
        return list0;
    }
}

