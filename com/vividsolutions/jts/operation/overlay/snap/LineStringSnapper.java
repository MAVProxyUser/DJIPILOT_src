package com.vividsolutions.jts.operation.overlay.snap;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateList;
import com.vividsolutions.jts.geom.LineSegment;
import com.vividsolutions.jts.geom.LineString;

public class LineStringSnapper {
    private boolean iHu;
    private double iIR;
    private Coordinate[] iIS;
    private LineSegment iIh;

    public LineStringSnapper(LineString lineString0, double f) {
    }

    public LineStringSnapper(Coordinate[] arr_coordinate, double f) {
    }

    public Coordinate[] Kkkkkkkkkkkkkkkkkkkkkkkk(Coordinate[] arr_coordinate) {
    }

    private Coordinate Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate[] arr_coordinate) {
        for(int v = 0; v < arr_coordinate.length; ++v) {
            if(coordinate0.equals2D(arr_coordinate[v])) {
                return null;
            }
            if((coordinate0.distance(arr_coordinate[v]) < this.iIR)) {
                return arr_coordinate[v];
            }
        }
        return null;
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateList coordinateList0, Coordinate[] arr_coordinate) {
    }

    private int Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, CoordinateList coordinateList0) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateList coordinateList0, Coordinate[] arr_coordinate) {
    }
}

