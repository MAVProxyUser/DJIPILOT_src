package com.vividsolutions.jts.operation.buffer;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.algorithm.LineIntersector;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.LineSegment;
import com.vividsolutions.jts.geom.PrecisionModel;
import java.util.ArrayList;
import java.util.List;

public class OffsetCurveBuilder {
    private int bBA;
    private static double iBj;
    private CGAlgorithms iDU;
    private LineIntersector iEx;
    private double iHG;
    public static final int iHM;
    private static final Coordinate[] iHN;
    private double iHO;
    private double iHP;
    private ArrayList iHQ;
    private int iHR;
    private Coordinate iHS;
    private Coordinate iHT;
    private Coordinate iHU;
    private LineSegment iHV;
    private LineSegment iHW;
    private LineSegment iHX;
    private LineSegment iHY;
    private static double iHZ;
    private int iHw;
    private PrecisionModel precisionModel;

    static {
    }

    public OffsetCurveBuilder(PrecisionModel precisionModel0) {
    }

    public OffsetCurveBuilder(PrecisionModel precisionModel0, int v) {
    }

    public void Ed(int v) {
    }

    private void O0000(double f) {
    }

    private void Www(Coordinate[] arr_coordinate) {
    }

    private static Coordinate[] Wwww(Coordinate[] arr_coordinate) {
    }

    private void Wwwwwwwwwwwwwww(Coordinate coordinate0) {
        Coordinate coordinate1 = new Coordinate(coordinate0);
        this.precisionModel.makePrecise(coordinate1);
        Coordinate coordinate2 = this.iHQ.size() < 1 ? null : ((Coordinate)this.iHQ.get(this.iHQ.size() - 1));
        if(coordinate2 != null && (coordinate1.equals(coordinate2))) {
            return;
        }
        this.iHQ.add(coordinate1);
    }

    private void Wwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, double f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, double f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, double f, double f1, int v, double f2) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, int v) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1, Coordinate coordinate2, int v, double f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate coordinate0, boolean z) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineSegment lineSegment0, int v, double f, LineSegment lineSegment1) {
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, double f) {
        List list0 = new ArrayList();
        if((f <= 0.0)) {
            return list0;
        }
        this.O0000(f);
        if(arr_coordinate.length <= 1) {
            switch(this.iHw) {
                case 1: {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate[0], f);
                    break;
                }
                case 3: {
                    this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate[0], f);
                }
            }
        }
        else {
            this.Www(arr_coordinate);
        }
        list0.add(this.getCoordinates());
        return list0;
    }

    public List Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, int v, double f) {
        List list0 = new ArrayList();
        this.O0000(f);
        if(arr_coordinate.length <= 2) {
            return this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate, f);
        }
        if(f == 0.0) {
            list0.add(OffsetCurveBuilder.Wwww(arr_coordinate));
            return list0;
        }
        this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate, v);
        list0.add(this.getCoordinates());
        return list0;
    }

    private void cJw() {
    }

    private void cJx() {
        this.Wwwwwwwwwwwwwww(this.iHY.p1);
    }

    private Coordinate[] getCoordinates() {
    }
}

