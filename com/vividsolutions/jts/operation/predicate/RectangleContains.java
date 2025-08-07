package com.vividsolutions.jts.operation.predicate;

import com.vividsolutions.jts.geom.Coordinate;
import com.vividsolutions.jts.geom.CoordinateSequence;
import com.vividsolutions.jts.geom.Envelope;
import com.vividsolutions.jts.geom.Geometry;
import com.vividsolutions.jts.geom.LineString;
import com.vividsolutions.jts.geom.Point;
import com.vividsolutions.jts.geom.Polygon;

public class RectangleContains {
    private Envelope iJs;
    private Polygon iJv;

    public RectangleContains(Polygon polygon0) {
    }

    private boolean Kkkkkkkkkkkkkkkk(Geometry geometry0) {
    }

    private boolean Wwwwwww(Coordinate coordinate0) {
    }

    private boolean Wwwwwwwwwwwwwwwwwww(Coordinate coordinate0, Coordinate coordinate1) {
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwww(LineString lineString0) {
        CoordinateSequence coordinateSequence0 = lineString0.getCoordinateSequence();
        Coordinate coordinate0 = new Coordinate();
        Coordinate coordinate1 = new Coordinate();
        int v = 0;
        while(v < coordinateSequence0.size() - 1) {
            coordinateSequence0.getCoordinate(v, coordinate0);
            ++v;
            coordinateSequence0.getCoordinate(v, coordinate1);
            if(this.Wwwwwwwwwwwwwwwwwww(coordinate0, coordinate1)) {
                continue;
            }
            return false;
        }
        return true;
    }

    private boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Point point0) {
    }

    public static boolean Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Polygon polygon0, Geometry geometry0) {
    }

    public boolean contains(Geometry geometry0) {
    }
}

