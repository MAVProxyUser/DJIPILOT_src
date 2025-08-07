package com.vividsolutions.jts.operation.overlay;

import com.vividsolutions.jts.algorithm.PointLocator;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geomgraph.DirectedEdge;
import com.vividsolutions.jts.geomgraph.Edge;
import java.util.ArrayList;
import java.util.List;

public class LineBuilder {
    private GeometryFactory iDT;
    private OverlayOp iIE;
    private List iIF;
    private List iIG;
    private PointLocator iIn;

    public LineBuilder(OverlayOp overlayOp0, GeometryFactory geometryFactory0, PointLocator pointLocator0) {
        this.iIF = new ArrayList();
        this.iIG = new ArrayList();
        this.iIE = overlayOp0;
        this.iDT = geometryFactory0;
        this.iIn = pointLocator0;
    }

    public List Eg(int v) {
    }

    private void Eh(int v) {
    }

    private void Ei(int v) {
        for(Object object0: this.iIF) {
            LineString lineString0 = this.iDT.createLineString(((Edge)object0).getCoordinates());
            this.iIG.add(lineString0);
            ((Edge)object0).oR(true);
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0, int v, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0, int v, List list0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Edge edge0, int v) {
    }

    private void cGG() {
    }

    private void et(List list0) {
    }
}

