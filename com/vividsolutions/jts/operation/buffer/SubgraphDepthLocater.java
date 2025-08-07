package com.vividsolutions.jts.operation.buffer;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.LineSegment;
import com.vividsolutions.jts.geomgraph.DirectedEdge;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class SubgraphDepthLocater {
    class DepthSegment implements Comparable {
        private LineSegment iIi;
        private int iIj;
        private final SubgraphDepthLocater iIk;

        public DepthSegment(SubgraphDepthLocater subgraphDepthLocater0, LineSegment lineSegment0, int v) {
        }

        private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineSegment lineSegment0, LineSegment lineSegment1) {
        }

        static int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DepthSegment subgraphDepthLocater$DepthSegment0) {
        }

        @Override
        public int compareTo(Object object0) {
        }
    }

    private CGAlgorithms iDU;
    private Collection iIg;
    private LineSegment iIh;

    public SubgraphDepthLocater(List list0) {
    }

    private List Wwwwwwwwwwwww(Coordinate coordinate0) {
        List list0 = new ArrayList();
        for(Object object0: this.iIg) {
            BufferSubgraph bufferSubgraph0 = (BufferSubgraph)object0;
            Envelope envelope0 = bufferSubgraph0.cGH();
            if(coordinate0.y < envelope0.getMinY() || coordinate0.y > envelope0.getMaxY()) {
                continue;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, bufferSubgraph0.cJs(), list0);
        }
        return list0;
    }

    public int Wwwwwwwwwwwwww(Coordinate coordinate0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, DirectedEdge directedEdge0, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, List list0, List list1) {
    }
}

