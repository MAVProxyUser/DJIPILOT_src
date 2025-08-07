package com.vividsolutions.jts.operation.linemerge;

import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.planargraph.Node;
import java.util.Collection;

public class LineMerger {
    private GeometryFactory factory;
    private LineMergeGraph iIu;
    private Collection iIv;
    private Collection iIw;

    public void Wwwwwwwwwww(Collection collection0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
    }

    private EdgeString Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineMergeDirectedEdge lineMergeDirectedEdge0) {
    }

    static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineMerger lineMerger0, LineString lineString0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0) {
    }

    private void cJL() {
    }

    private void cJM() {
    }

    private void cJN() {
    }

    private void cJO() {
        for(Object object0: this.iIu.cHv()) {
            Node node0 = (Node)object0;
            if(node0.getDegree() == 2) {
                continue;
            }
            this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(node0);
            node0.pb(true);
        }
    }

    public Collection cJP() {
        this.merge();
        return this.iIv;
    }

    private void merge() {
    }
}

