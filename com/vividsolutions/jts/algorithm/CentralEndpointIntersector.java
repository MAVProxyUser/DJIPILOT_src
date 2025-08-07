package com.vividsolutions.jts.algorithm;

import com.vividsolutions.jts.geom.Coordinate;

public class CentralEndpointIntersector {
    private Coordinate[] iBu;
    private Coordinate iBv;

    public CentralEndpointIntersector(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    private Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate[] arr_coordinate) {
        double f = 1.797693E+308;
        Coordinate coordinate1 = null;
        for(int v = 0; v < arr_coordinate.length; ++v) {
            double f1 = coordinate0.distance(arr_coordinate[v]);
            if((f1 < f)) {
                coordinate1 = arr_coordinate[v];
                f = f1;
            }
        }
        return coordinate1;
    }

    private static Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate) {
    }

    public static Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, Coordinate coordinate3) {
    }

    public Coordinate cFA() {
    }

    private void compute() {
    }
}

