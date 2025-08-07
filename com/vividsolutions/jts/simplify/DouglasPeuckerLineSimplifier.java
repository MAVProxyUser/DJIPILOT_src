package com.vividsolutions.jts.simplify;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateList;
import com.vividsolutions.jts.geom.LineSegment;

public class DouglasPeuckerLineSimplifier {
    private Coordinate[] iBu;
    private LineSegment iIh;
    private boolean[] iKM;
    private double iKN;

    public DouglasPeuckerLineSimplifier(Coordinate[] arr_coordinate) {
    }

    public void O00(double f) {
        this.iKN = f;
    }

    public static Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, double f) {
        DouglasPeuckerLineSimplifier douglasPeuckerLineSimplifier0 = new DouglasPeuckerLineSimplifier(arr_coordinate);
        douglasPeuckerLineSimplifier0.O00(f);
        return douglasPeuckerLineSimplifier0.cLd();
    }

    private void bC(int v, int v1) {
    }

    public Coordinate[] cLd() {
        Coordinate[] arr_coordinate;
        this.iKM = new boolean[this.iBu.length];
        for(int v1 = 0; true; ++v1) {
            arr_coordinate = this.iBu;
            if(v1 >= arr_coordinate.length) {
                break;
            }
            this.iKM[v1] = true;
        }
        this.bC(0, arr_coordinate.length - 1);
        CoordinateList coordinateList0 = new CoordinateList();
        for(int v = 0; true; ++v) {
            Coordinate[] arr_coordinate1 = this.iBu;
            if(v >= arr_coordinate1.length) {
                break;
            }
            if(this.iKM[v]) {
                coordinateList0.add(new Coordinate(arr_coordinate1[v]));
            }
        }
        return coordinateList0.toCoordinateArray();
    }
}

