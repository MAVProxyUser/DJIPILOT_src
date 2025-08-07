package com.vividsolutions.jts.operation.polygonize;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateList;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.Polygon;
import com.vividsolutions.jts.planargraph.DirectedEdge;
import java.util.ArrayList;
import java.util.List;

public class EdgeRing {
    private GeometryFactory factory;
    private List holes;
    private LinearRing iBS;
    private static CGAlgorithms iDU;
    private List iJe;
    private Coordinate[] iJf;

    static {
        EdgeRing.iDU = new CGAlgorithms();
    }

    public EdgeRing(GeometryFactory geometryFactory0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate[] arr_coordinate) {
    }

    public static Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, Coordinate[] arr_coordinate1) {
    }

    public static EdgeRing Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(EdgeRing edgeRing0, List list0) {
    }

    private static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, boolean z, CoordinateList coordinateList0) {
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LinearRing linearRing0) {
        if(this.holes == null) {
            this.holes = new ArrayList();
        }
        this.holes.add(linearRing0);
    }

    public void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DirectedEdge directedEdge0) {
    }

    public boolean cGW() {
        return CGAlgorithms.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.cKl().getCoordinates());
    }

    public Polygon cKj() {
    }

    public LineString cKk() {
    }

    public LinearRing cKl() {
    }

    private Coordinate[] getCoordinates() {
    }

    public boolean isValid() {
    }
}

