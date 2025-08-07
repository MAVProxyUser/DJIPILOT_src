package com.vividsolutions.jts.util;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.GeometryFactory;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.LinearRing;
import com.vividsolutions.jts.geom.Polygon;

public class GeometricShapeFactory {
    class Dimensions {
        public double bgS;
        public Coordinate iFc;
        public Coordinate iLo;
        public double iLp;
        private final GeometricShapeFactory iLq;

        private Dimensions(GeometricShapeFactory geometricShapeFactory0) {
        }

        Dimensions(GeometricShapeFactory geometricShapeFactory0, GeometricShapeFactory.1 geometricShapeFactory$10) {
        }

        public void Kkkkkkkkkkkkkkkkkkkkkkkkk(Coordinate coordinate0) {
        }

        public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Coordinate coordinate0) {
            this.iLo = coordinate0;
        }

        public void O0(double f) {
        }

        public void OO00000000(double f) {
        }

        public void OO000000000(double f) {
        }

        public Envelope cGH() {
        }
    }

    private GeometryFactory iGc;
    private Dimensions iLm;
    private int iLn;

    public GeometricShapeFactory() {
    }

    public GeometricShapeFactory(GeometryFactory geometryFactory0) {
    }

    public void Ew(int v) {
    }

    public LineString Illllllllll(double f, double f1) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkk(Coordinate coordinate0) {
    }

    public void Kkkkkkkkkkkkkkkkkkkkkkkkkk(Coordinate coordinate0) {
        this.iLm.Kkkkkkkkkkkkkkkkkkkkkkkkkk(coordinate0);
    }

    public void O0(double f) {
        this.iLm.O0(f);
    }

    public void OO00000000(double f) {
    }

    public void OO000000000(double f) {
    }

    public Polygon cLr() {
        int v = this.iLn / 4 >= 1 ? this.iLn / 4 : 1;
        double f = this.iLm.cGH().getWidth() / ((double)v);
        double f1 = this.iLm.cGH().getHeight() / ((double)v);
        Coordinate[] arr_coordinate = new Coordinate[v * 4 + 1];
        Envelope envelope0 = this.iLm.cGH();
        int v1 = 0;
        int v2;
        for(v2 = 0; v1 < v; ++v2) {
            arr_coordinate[v2] = new Coordinate(envelope0.getMinX() + ((double)v1) * f, envelope0.getMinY());
            ++v1;
        }
        int v3 = 0;
        while(v3 < v) {
            arr_coordinate[v2] = new Coordinate(envelope0.getMaxX(), envelope0.getMinY() + ((double)v3) * f1);
            ++v3;
            ++v2;
            f = f;
        }
        int v4 = 0;
        while(v4 < v) {
            arr_coordinate[v2] = new Coordinate(envelope0.getMaxX() - ((double)v4) * f, envelope0.getMaxY());
            ++v4;
            ++v2;
        }
        int v5 = 0;
        while(v5 < v) {
            arr_coordinate[v2] = new Coordinate(envelope0.getMinX(), envelope0.getMaxY() - ((double)v5) * f1);
            ++v5;
            ++v2;
            envelope0 = envelope0;
        }
        arr_coordinate[v2] = new Coordinate(arr_coordinate[0]);
        LinearRing linearRing0 = this.iGc.createLinearRing(arr_coordinate);
        return this.iGc.createPolygon(linearRing0, null);
    }

    public Polygon cLs() {
        Envelope envelope0 = this.iLm.cGH();
        double f = envelope0.getWidth() / 2.0;
        double f1 = envelope0.getHeight() / 2.0;
        double f2 = envelope0.getMinX() + f;
        double f3 = envelope0.getMinY() + f1;
        Coordinate[] arr_coordinate = new Coordinate[this.iLn + 1];
        int v = 0;
        int v1;
        for(v1 = 0; true; ++v1) {
            int v2 = this.iLn;
            if(v >= v2) {
                break;
            }
            double f4 = ((double)v) * (6.283185 / ((double)v2));
            arr_coordinate[v1] = new Coordinate(Math.cos(f4) * f + f2, Math.sin(f4) * f1 + f3);
            ++v;
        }
        arr_coordinate[v1] = arr_coordinate[0];
        LinearRing linearRing0 = this.iGc.createLinearRing(arr_coordinate);
        return this.iGc.createPolygon(linearRing0, null);
    }
}

