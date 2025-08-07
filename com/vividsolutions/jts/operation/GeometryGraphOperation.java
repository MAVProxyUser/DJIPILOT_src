package com.vividsolutions.jts.operation;

import com.vividsolutions.jts.algorithm.BoundaryNodeRule;
import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.PrecisionModel;
import com.vividsolutions.jts.geomgraph.GeometryGraph;

public class GeometryGraphOperation {
    protected final CGAlgorithms iDU;
    protected final LineIntersector iEx;
    protected PrecisionModel iHq;
    protected GeometryGraph[] iHr;

    public GeometryGraphOperation(Geometry geometry0) {
    }

    public GeometryGraphOperation(Geometry geometry0, Geometry geometry1) {
        this(geometry0, geometry1, BoundaryNodeRule.iBr);
    }

    public GeometryGraphOperation(Geometry geometry0, Geometry geometry1, BoundaryNodeRule boundaryNodeRule0) {
    }

    public Geometry Eb(int v) {
    }

    protected void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(PrecisionModel precisionModel0) {
    }
}

