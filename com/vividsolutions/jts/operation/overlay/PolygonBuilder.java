package com.vividsolutions.jts.operation.overlay;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.TopologyException;
import com.vividsolutions.jts.geomgraph.DirectedEdge;
import com.vividsolutions.jts.geomgraph.EdgeRing;
import com.vividsolutions.jts.geomgraph.PlanarGraph;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class PolygonBuilder {
    private GeometryFactory iDT;
    private CGAlgorithms iDU;
    private List iIO;

    public PolygonBuilder(GeometryFactory geometryFactory0, CGAlgorithms cGAlgorithms0) {
    }

    private List Wwwwwwwwww(Collection collection0) {
        List list0 = new ArrayList();
        for(Object object0: collection0) {
            DirectedEdge directedEdge0 = (DirectedEdge)object0;
            if(!directedEdge0.cGn() || !directedEdge0.cGz().cHp() || directedEdge0.cGp() != null) {
                continue;
            }
            MaximalEdgeRing maximalEdgeRing0 = new MaximalEdgeRing(directedEdge0, this.iDT, this.iDU);
            list0.add(maximalEdgeRing0);
            maximalEdgeRing0.cHd();
        }
        return list0;
    }

    private void Wwwwwwwwwwwwwwww(List list0, List list1) {
        for(Object object0: list1) {
            EdgeRing edgeRing0 = (EdgeRing)object0;
            if(edgeRing0.cGZ() != null) {
                continue;
            }
            EdgeRing edgeRing1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edgeRing0, list0);
            if(edgeRing1 != null) {
                edgeRing0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(edgeRing1);
                continue;
            }
            throw new TopologyException("unable to assign hole to a shell", edgeRing0.getCoordinate(0));
        }
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Collection collection1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, List list2) {
    }

    private EdgeRing Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0, List list0) {
    }

    private List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, List list2) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PlanarGraph planarGraph0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0, List list0) {
    }

    private EdgeRing ev(List list0) {
    }

    private List ew(List list0) {
    }

    public List getPolygons() {
    }
}

