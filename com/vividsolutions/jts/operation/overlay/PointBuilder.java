package com.vividsolutions.jts.operation.overlay;

import com.vividsolutions.jts.algorithm.PointLocator;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geomgraph.Node;
import java.util.ArrayList;
import java.util.List;

public class PointBuilder {
    private GeometryFactory iDT;
    private OverlayOp iIE;
    private List iIN;

    public PointBuilder(OverlayOp overlayOp0, GeometryFactory geometryFactory0, PointLocator pointLocator0) {
        this.iIN = new ArrayList();
        this.iIE = overlayOp0;
        this.iDT = geometryFactory0;
    }

    public List Eg(int v) {
    }

    private void En(int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(Node node0) {
        Coordinate coordinate0 = node0.getCoordinate();
        if(!this.iIE.Wwwwwwwwwww(coordinate0)) {
            Point point0 = this.iDT.createPoint(coordinate0);
            this.iIN.add(point0);
        }
    }
}

