package com.vividsolutions.jts.geomgraph.index;

import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geomgraph.Edge;
import com.vividsolutions.jts.geomgraph.Node;
import java.util.Collection;

public class SegmentIntersector {
    private boolean iEA;
    private int iEB;
    public int iEC;
    private Collection[] iED;
    private boolean iEt;
    private boolean iEu;
    private boolean iEv;
    private Coordinate iEw;
    private LineIntersector iEx;
    private boolean iEy;
    private boolean iEz;

    public SegmentIntersector(LineIntersector lineIntersector0, boolean z, boolean z1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0, int v, Edge edge1, int v1) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Collection collection0, Collection collection1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineIntersector lineIntersector0, Collection collection0) {
        for(Object object0: collection0) {
            if(!lineIntersector0.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((Node)object0).getCoordinate())) {
                continue;
            }
            return true;
        }
        return false;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineIntersector lineIntersector0, Collection[] arr_collection) {
        if(arr_collection == null) {
            return false;
        }
        return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lineIntersector0, arr_collection[0]) ? true : this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lineIntersector0, arr_collection[1]);
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0, int v, Edge edge1, int v1) {
    }

    public static boolean by(int v, int v1) {
    }

    public boolean cFH() {
        return this.iEt;
    }

    public Coordinate cHA() {
    }

    public boolean cHB() {
    }

    public boolean cHC() {
    }
}

