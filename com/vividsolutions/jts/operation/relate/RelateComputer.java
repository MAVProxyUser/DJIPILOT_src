package com.vividsolutions.jts.operation.relate;

import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.algorithm.PointLocator;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.IntersectionMatrix;
import com.vividsolutions.jts.geomgraph.Edge;
import com.vividsolutions.jts.geomgraph.EdgeIntersection;
import com.vividsolutions.jts.geomgraph.GeometryGraph;
import com.vividsolutions.jts.geomgraph.Node;
import com.vividsolutions.jts.geomgraph.NodeMap;
import com.vividsolutions.jts.geomgraph.index.SegmentIntersector;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RelateComputer {
    private Coordinate iEc;
    private NodeMap iEi;
    private LineIntersector iEx;
    private GeometryGraph[] iHr;
    private PointLocator iIn;
    private IntersectionMatrix iJC;
    private ArrayList iJD;

    public RelateComputer(GeometryGraph[] arr_geometryGraph) {
    }

    private void Eq(int v) {
    }

    private void Er(int v) {
    }

    private void Es(int v) {
        Iterator iterator0 = this.iHr[v].cHs();
    label_1:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            int v1 = ((Edge)object0).cGz().Dx(v);
            Iterator iterator1 = ((Edge)object0).cGK().iterator();
            while(true) {
            label_5:
                if(!iterator1.hasNext()) {
                    continue label_1;
                }
                Object object1 = iterator1.next();
                RelateNode relateNode0 = (RelateNode)this.iEi.Wwwwwwwwwwwwwwwwwwwwwww(((EdgeIntersection)object1).iDI);
                if(!relateNode0.cGz().isNull(v)) {
                    goto label_5;
                }
                if(v1 == 1) {
                    relateNode0.DD(v);
                    goto label_5;
                }
                relateNode0.bu(v, 0);
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntersectionMatrix intersectionMatrix0) {
        Geometry geometry0 = this.iHr[0].cHh();
        if(!geometry0.isEmpty()) {
            intersectionMatrix0.set(0, 2, geometry0.getDimension());
            intersectionMatrix0.set(1, 2, geometry0.getBoundaryDimension());
        }
        Geometry geometry1 = this.iHr[1].cHh();
        if(!geometry1.isEmpty()) {
            intersectionMatrix0.set(2, 0, geometry1.getDimension());
            intersectionMatrix0.set(2, 1, geometry1.getBoundaryDimension());
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(IntersectionMatrix intersectionMatrix0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0, int v, Geometry geometry0) {
        if(geometry0.getDimension() > 0) {
            Coordinate coordinate0 = edge0.getCoordinate();
            int v1 = this.iIn.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, geometry0);
            edge0.cGz().br(v, v1);
            return;
        }
        edge0.cGz().br(v, 2);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SegmentIntersector segmentIntersector0, IntersectionMatrix intersectionMatrix0) {
    }

    private void bB(int v, int v1) {
    }

    public IntersectionMatrix cKB() {
    }

    private void cKC() {
    }

    private void cKD() {
    }

    private void ez(List list0) {
    }
}

