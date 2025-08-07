package com.vividsolutions.jts.operation.relate;

import com.vividsolutions.jts.algorithm.BoundaryNodeRule;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.IntersectionMatrix;
import com.vividsolutions.jts.operation.GeometryGraphOperation;

public class RelateOp extends GeometryGraphOperation {
    private RelateComputer iJE;

    public RelateOp(Geometry geometry0, Geometry geometry1) {
    }

    public RelateOp(Geometry geometry0, Geometry geometry1, BoundaryNodeRule boundaryNodeRule0) {
        super(geometry0, geometry1, boundaryNodeRule0);
        this.iJE = new RelateComputer(this.iHr);
    }

    public static IntersectionMatrix Wwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1) {
        return new RelateOp(geometry0, geometry1).cKE();
    }

    public static IntersectionMatrix Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1, BoundaryNodeRule boundaryNodeRule0) {
    }

    public IntersectionMatrix cKE() {
    }
}

