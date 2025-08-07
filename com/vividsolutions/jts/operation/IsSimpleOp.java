package com.vividsolutions.jts.operation;

import com.vividsolutions.jts.algorithm.BoundaryNodeRule;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.MultiLineString;
import com.vividsolutions.jts.geom.MultiPoint;
import com.vividsolutions.jts.geomgraph.GeometryGraph;
import java.util.Map;

public class IsSimpleOp {
    static class EndpointInfo {
        int degree;
        boolean iHu;
        Coordinate pt;

        public EndpointInfo(Coordinate coordinate0) {
        }

        public Coordinate getCoordinate() {
        }

        public void oZ(boolean z) {
        }
    }

    private Geometry iHn;
    private boolean iHs;
    private Coordinate iHt;

    public IsSimpleOp() {
    }

    public IsSimpleOp(Geometry geometry0) {
    }

    public IsSimpleOp(Geometry geometry0, BoundaryNodeRule boundaryNodeRule0) {
    }

    private boolean Wwww(Geometry geometry0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
        return this.Wwww(lineString0);
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryGraph geometryGraph0) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiLineString multiLineString0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPoint multiPoint0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryGraph geometryGraph0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Map map0, Coordinate coordinate0, boolean z) {
    }

    public boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPoint multiPoint0) {
    }

    public Coordinate cJo() {
    }

    public boolean isSimple() {
        this.iHt = null;
        Geometry geometry0 = this.iHn;
        if((geometry0 instanceof LineString)) {
            return this.Wwww(geometry0);
        }
        if((geometry0 instanceof MultiLineString)) {
            return this.Wwww(geometry0);
        }
        return (geometry0 instanceof MultiPoint) ? this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(((MultiPoint)geometry0)) : true;
    }
}

