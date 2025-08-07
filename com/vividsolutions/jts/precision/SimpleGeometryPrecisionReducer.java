package com.vividsolutions.jts.precision;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.PrecisionModel;
import com.vividsolutions.jts.geom.util.GeometryEditor.CoordinateOperation;

public class SimpleGeometryPrecisionReducer {
    class PrecisionReducerCoordinateOperation extends CoordinateOperation {
        private final SimpleGeometryPrecisionReducer iKL;

        private PrecisionReducerCoordinateOperation() {
        }

        PrecisionReducerCoordinateOperation(SimpleGeometryPrecisionReducer simpleGeometryPrecisionReducer0, SimpleGeometryPrecisionReducer.1 simpleGeometryPrecisionReducer$10) {
        }

        @Override  // com.vividsolutions.jts.geom.util.GeometryEditor$CoordinateOperation
        public Coordinate[] Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Coordinate[] arr_coordinate, Geometry geometry0) {
        }
    }

    private PrecisionModel iKI;
    private boolean iKJ;
    private boolean iKK;

    public SimpleGeometryPrecisionReducer(PrecisionModel precisionModel0) {
        this.iKJ = true;
        this.iKK = false;
        this.iKI = precisionModel0;
    }

    public Geometry Kkkkkkkkkkk(Geometry geometry0) {
    }

    static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleGeometryPrecisionReducer simpleGeometryPrecisionReducer0) {
    }

    static PrecisionModel Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SimpleGeometryPrecisionReducer simpleGeometryPrecisionReducer0) {
        return simpleGeometryPrecisionReducer0.iKI;
    }

    public void pc(boolean z) {
        this.iKJ = z;
    }

    public void pd(boolean z) {
    }
}

