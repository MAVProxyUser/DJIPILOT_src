package com.vividsolutions.jts.operation.valid;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.GeometryCollection;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.MultiPoint;
import com.vividsolutions.jts.geom.MultiPolygon;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;
import com.vividsolutions.jts.geomgraph.EdgeIntersection;
import com.vividsolutions.jts.geomgraph.EdgeIntersectionList;
import com.vividsolutions.jts.geomgraph.GeometryGraph;
import java.util.TreeSet;

public class IsValidOp {
    private Geometry iJI;
    private boolean iJJ;
    private TopologyValidationError iJK;
    private boolean iwy;

    public IsValidOp(Geometry geometry0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkk(Geometry geometry0) {
    }

    private void Kkkkkkkkkkkkkkkkkkkkkkk(Coordinate[] arr_coordinate) {
    }

    public static boolean Wwwwww(Coordinate coordinate0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryGraph geometryGraph0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryGraph geometryGraph0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryGraph geometryGraph0) {
        ConsistentAreaTester consistentAreaTester0 = new ConsistentAreaTester(geometryGraph0);
        if(!consistentAreaTester0.cKG()) {
            this.iJK = new TopologyValidationError(5, consistentAreaTester0.cHg());
            return;
        }
        if(consistentAreaTester0.cKI()) {
            this.iJK = new TopologyValidationError(8, consistentAreaTester0.cHg());
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryGraph geometryGraph0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
        this.Kkkkkkkkkkkkkkkkkkkkkkk(polygon0.getExteriorRing().getCoordinates());
        if(this.iJK != null) {
            return;
        }
        for(int v = 0; v < polygon0.getNumInteriorRing(); ++v) {
            this.Kkkkkkkkkkkkkkkkkkkkkkk(polygon0.getInteriorRingN(v).getCoordinates());
            if(this.iJK != null) {
                return;
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryCollection geometryCollection0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPoint multiPoint0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, GeometryGraph geometryGraph0) {
    }

    private Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0, LinearRing linearRing1, GeometryGraph geometryGraph0) {
    }

    public static Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, LinearRing linearRing0, GeometryGraph geometryGraph0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0, Polygon polygon0, GeometryGraph geometryGraph0) {
        Coordinate[] arr_coordinate = linearRing0.getCoordinates();
        LinearRing linearRing1 = (LinearRing)polygon0.getExteriorRing();
        Coordinate[] arr_coordinate1 = linearRing1.getCoordinates();
        Coordinate coordinate0 = IsValidOp.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate, linearRing1, geometryGraph0);
        if(coordinate0 == null) {
            return;
        }
        if(!CGAlgorithms.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinate0, arr_coordinate1)) {
            return;
        }
        if(polygon0.getNumInteriorRing() <= 0) {
            this.iJK = new TopologyValidationError(7, coordinate0);
            return;
        }
        Coordinate coordinate1 = null;
        for(int v = 0; v < polygon0.getNumInteriorRing(); ++v) {
            coordinate1 = this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(linearRing0, ((LinearRing)polygon0.getInteriorRingN(v)), geometryGraph0);
            if(coordinate1 == null) {
                return;
            }
        }
        this.iJK = new TopologyValidationError(7, coordinate1);
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0, GeometryGraph geometryGraph0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, GeometryGraph geometryGraph0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeIntersectionList edgeIntersectionList0) {
        TreeSet treeSet0 = new TreeSet();
        int v = 1;
        for(Object object0: edgeIntersectionList0) {
            EdgeIntersection edgeIntersection0 = (EdgeIntersection)object0;
            if(v != 0) {
                v = 0;
                continue;
            }
            if(treeSet0.contains(edgeIntersection0.iDI)) {
                this.iJK = new TopologyValidationError(6, edgeIntersection0.iDI);
                return;
            }
            treeSet0.add(edgeIntersection0.iDI);
        }
    }

    public TopologyValidationError cKJ() {
        this.Kkkkkkkkkkkkkkkkkkkk(this.iJI);
        return this.iJK;
    }

    public boolean isValid() {
    }

    public void pa(boolean z) {
    }
}

