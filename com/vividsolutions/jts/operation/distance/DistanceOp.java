package com.vividsolutions.jts.operation.distance;

import com.vividsolutions.jts.algorithm.CGAlgorithms;
import com.vividsolutions.jts.algorithm.PointLocator;
import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineSegment;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;
import java.util.List;

public class DistanceOp {
    private double iBJ;
    private Geometry[] iIl;
    private double iIm;
    private PointLocator iIn;
    private GeometryLocation[] iIo;

    public DistanceOp(Geometry geometry0, Geometry geometry1) {
    }

    public DistanceOp(Geometry geometry0, Geometry geometry1, double f) {
    }

    private void O000(double f) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, GeometryLocation[] arr_geometryLocation) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, GeometryLocation[] arr_geometryLocation) {
    }

    public static Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1) {
    }

    public static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1) {
        return new DistanceOp(geometry0, geometry1).cJB();
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, GeometryLocation[] arr_geometryLocation) {
        for(int v = 0; v < list0.size(); ++v) {
            LineString lineString0 = (LineString)list0.get(v);
            for(int v1 = 0; v1 < list1.size(); ++v1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(lineString0, ((LineString)list1.get(v1)), arr_geometryLocation);
                if((this.iBJ <= this.iIm)) {
                    return;
                }
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0, LineString lineString1, GeometryLocation[] arr_geometryLocation) {
        if((lineString0.getEnvelopeInternal().distance(lineString1.getEnvelopeInternal()) > this.iBJ)) {
            return;
        }
        Coordinate[] arr_coordinate = lineString0.getCoordinates();
        Coordinate[] arr_coordinate1 = lineString1.getCoordinates();
        for(int v = 0; v < arr_coordinate.length - 1; ++v) {
            for(int v1 = 0; v1 < arr_coordinate1.length - 1; ++v1) {
                double f = CGAlgorithms.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(arr_coordinate[v], arr_coordinate[v + 1], arr_coordinate1[v1], arr_coordinate1[v1 + 1]);
                if((f < this.iBJ)) {
                    this.iBJ = f;
                    Coordinate[] arr_coordinate2 = new LineSegment(arr_coordinate[v], arr_coordinate[v + 1]).closestPoints(new LineSegment(arr_coordinate1[v1], arr_coordinate1[v1 + 1]));
                    arr_geometryLocation[0] = new GeometryLocation(lineString0, v, arr_coordinate2[0]);
                    arr_geometryLocation[1] = new GeometryLocation(lineString1, v1, arr_coordinate2[1]);
                }
                if((this.iBJ <= this.iIm)) {
                    return;
                }
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0, Point point0, GeometryLocation[] arr_geometryLocation) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryLocation geometryLocation0, Polygon polygon0, GeometryLocation[] arr_geometryLocation) {
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(List list0, List list1, GeometryLocation[] arr_geometryLocation) {
        for(int v = 0; v < list0.size(); ++v) {
            GeometryLocation geometryLocation0 = (GeometryLocation)list0.get(v);
            for(int v1 = 0; v1 < list1.size(); ++v1) {
                this.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(geometryLocation0, ((Polygon)list1.get(v1)), arr_geometryLocation);
                if((this.iBJ <= this.iIm)) {
                    return;
                }
            }
        }
    }

    private void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(GeometryLocation[] arr_geometryLocation, boolean z) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, Geometry geometry1, double f) {
    }

    public double cJB() {
    }

    public Coordinate[] cJC() {
        this.cJE();
        return new Coordinate[]{this.iIo[0].getCoordinate(), this.iIo[1].getCoordinate()};
    }

    public GeometryLocation[] cJD() {
    }

    private void cJE() {
        if(this.iIo != null) {
            return;
        }
        this.iIo = new GeometryLocation[2];
        this.cJF();
        if((this.iBJ <= this.iIm)) {
            return;
        }
        this.cJG();
    }

    private void cJF() {
    }

    private void cJG() {
    }
}

