package com.vividsolutions.jts.simplify;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.MultiPolygon;
import com.vividsolutions.jts.geom.Polygon;
import com.vividsolutions.jts.geom.util.GeometryTransformer;

public class DouglasPeuckerSimplifier {
    class DPTransformer extends GeometryTransformer {
        private final DouglasPeuckerSimplifier iKO;

        DPTransformer(DouglasPeuckerSimplifier douglasPeuckerSimplifier0) {
        }

        private Geometry Kkkkkkkkkk(Geometry geometry0) {
            return geometry0.buffer(0.0);
        }

        @Override  // com.vividsolutions.jts.geom.util.GeometryTransformer
        public CoordinateSequence Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(CoordinateSequence coordinateSequence0, Geometry geometry0) {
            Coordinate[] arr_coordinate = DouglasPeuckerLineSimplifier.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(coordinateSequence0.toCoordinateArray(), DouglasPeuckerSimplifier.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(this.iKO));
            return this.factory.getCoordinateSequenceFactory().create(arr_coordinate);
        }

        @Override  // com.vividsolutions.jts.geom.util.GeometryTransformer
        public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(MultiPolygon multiPolygon0, Geometry geometry0) {
        }

        @Override  // com.vividsolutions.jts.geom.util.GeometryTransformer
        public Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, Geometry geometry0) {
        }
    }

    private Geometry iBY;
    private double iKN;

    public DouglasPeuckerSimplifier(Geometry geometry0) {
    }

    public void O00(double f) {
    }

    public static Geometry Wwwwwwwwwwwwwwwwwwwwwwwwwwwww(Geometry geometry0, double f) {
    }

    static double Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(DouglasPeuckerSimplifier douglasPeuckerSimplifier0) {
    }

    public Geometry cLe() {
    }
}

