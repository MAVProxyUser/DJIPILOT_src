package com.vividsolutions.jts.planargraph.algorithm;

import com.vividsolutions.jts.planargraph.DirectedEdge;
import com.vividsolutions.jts.planargraph.Node;
import com.vividsolutions.jts.planargraph.PlanarGraph;
import com.vividsolutions.jts.planargraph.Subgraph;
import java.util.List;
import java.util.Stack;

public class ConnectedSubgraphFinder {
    private PlanarGraph iKx;

    public ConnectedSubgraphFinder(PlanarGraph planarGraph0) {
    }

    private Subgraph Wwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0, Subgraph subgraph0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0, Stack stack0, Subgraph subgraph0) {
        node0.oS(true);
        for(Object object0: node0.cKV()) {
            subgraph0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((DirectedEdge)object0).cKN());
            Node node1 = ((DirectedEdge)object0).cKR();
            if(node1.cGo()) {
                continue;
            }
            stack0.push(node1);
        }
    }

    public List cLa() {
    }
}

